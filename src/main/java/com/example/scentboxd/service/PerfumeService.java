package com.example.scentboxd.service;

import com.example.scentboxd.model.Perfume;
import com.example.scentboxd.model.ScentFamily;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class PerfumeService {

    private final List<Perfume> perfumes = new ArrayList<>();

    public PerfumeService() {
        // Dummy-Daten (3–10 Parfums)
        perfumes.add(new Perfume(
                1,
                "Sauvage",
                "Dior",
                List.of("Bergamot", "Pepper", "Ambroxan"),
                2015,
                ScentFamily.FRESH
        ));

        perfumes.add(new Perfume(
                2,
                "Bleu de Chanel",
                "Chanel",
                List.of("Citrus", "Woody", "Incense"),
                2010,
                ScentFamily.WOODY
        ));

        perfumes.add(new Perfume(
                3,
                "Aventus",
                "Creed",
                List.of("Pineapple", "Birch", "Musk"),
                2010,
                ScentFamily.WOODY
        ));

        perfumes.add(new Perfume(
                4,
                "Acqua di Gio",
                "Giorgio Armani",
                List.of("Marine", "Citrus", "Jasmine"),
                1996,
                ScentFamily.FRESH
        ));

        perfumes.add(new Perfume(
                5,
                "La Nuit de l'Homme",
                "Yves Saint Laurent",
                List.of("Cardamom", "Lavender", "Cedar"),
                2009,
                ScentFamily.ORIENTAL
        ));
    }

    /**
     * Gibt eine unveränderbare Liste aller bekannten Parfums zurück.
     */
    public List<Perfume> getAllPerfumes() {
        return Collections.unmodifiableList(perfumes);
    }

    /**
     * Einfache Volltextsuche in Name, Brand und Notes (case-insensitive).
     */
    public List<Perfume> search(String query) {
        if (query == null || query.isBlank()) {
            return getAllPerfumes();
        }

        String q = query.toLowerCase(Locale.ROOT);

        return perfumes.stream()
                .filter(p ->
                        p.getName().toLowerCase(Locale.ROOT).contains(q) ||
                                p.getBrand().toLowerCase(Locale.ROOT).contains(q) ||
                                p.getNotes().stream()
                                        .anyMatch(n -> n.toLowerCase(Locale.ROOT).contains(q))
                )
                .collect(Collectors.toList());
    }

    /**
     * Filtert alle Parfums nach Duftfamilie.
     */
    public List<Perfume> filterByFamily(ScentFamily family) {
        if (family == null) {
            return getAllPerfumes();
        }

        return perfumes.stream()
                .filter(p -> family.equals(p.getFamily()))
                .collect(Collectors.toList());
    }
}
