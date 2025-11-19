package com.example.scentboxd.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FavoritesService {

    private static final Logger LOGGER = Logger.getLogger(FavoritesService.class.getName());

    // Basis-Ordner für Favoriten-Dateien (relativ zum Projekt-Root)
    private final Path favoritesDirectory;

    public FavoritesService() {
        this(Path.of("data", "favorites"));
    }

    public FavoritesService(Path favoritesDirectory) {
        this.favoritesDirectory = favoritesDirectory;
        createDirectoryIfNeeded();
    }

    private void createDirectoryIfNeeded() {
        try {
            if (!Files.exists(favoritesDirectory)) {
                Files.createDirectories(favoritesDirectory);
            }
        } catch (IOException e) {
            // Schwerwiegender Fehler, aber wir werfen eine RuntimeException,
            // damit die App beim Start nicht "still" kaputt ist.
            throw new IllegalStateException("Konnte Favoriten-Verzeichnis nicht erstellen: " + favoritesDirectory, e);
        }
    }

    private Path getFavoritesFile(String username) {
        // Username minimal "säubern" für Dateinamen
        String safeUsername = username.replaceAll("[^a-zA-Z0-9._-]", "_");
        String fileName = "favorites_" + safeUsername + ".csv";
        return favoritesDirectory.resolve(fileName);
    }

    /**
     * Lädt die Favoriten-IDs eines Users aus der Datei favorites_<username>.csv.
     * Wenn die Datei nicht existiert, wird ein leeres Set zurückgegeben.
     */
    public Set<Integer> loadFavorites(String username) {
        Set<Integer> favorites = new HashSet<>();

        if (username == null || username.isBlank()) {
            LOGGER.warning("loadFavorites: username ist null oder leer – gebe leeres Set zurück.");
            return favorites;
        }

        Path file = getFavoritesFile(username);

        if (!Files.exists(file)) {
            // Noch keine Favoriten angelegt → leeres Set
            return favorites;
        }

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                try {
                    int id = Integer.parseInt(line);
                    favorites.add(id);
                } catch (NumberFormatException ex) {
                    LOGGER.log(Level.WARNING, "Ungültige ID in Favoriten-Datei " + file + ": " + line, ex);
                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Fehler beim Lesen der Favoriten-Datei: " + file, e);
            // Hier könnte man auch eine eigene Exception werfen; für jetzt geben wir leeres Set zurück
        }

        return favorites;
    }

    /**
     * Speichert die übergebenen Parfum-IDs als Favoriten für den User.
     * Jede ID wird in eine eigene Zeile geschrieben.
     */
    public void saveFavorites(String username, Set<Integer> perfumeIds) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("username darf nicht null oder leer sein.");
        }

        Path file = getFavoritesFile(username);

        if (perfumeIds == null) {
            perfumeIds = Set.of();
        }

        try (BufferedWriter writer = Files.newBufferedWriter(
                file,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
        )) {
            for (Integer id : perfumeIds) {
                if (id != null) {
                    writer.write(id.toString());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Fehler beim Schreiben der Favoriten-Datei: " + file, e);
            // Für GUI später: hier könnte man eine NetworkException oder eigene AppException werfen
            throw new RuntimeException("Favoriten konnten nicht gespeichert werden. Details siehe Log.", e);
        }
    }
}
