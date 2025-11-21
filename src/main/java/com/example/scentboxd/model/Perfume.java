package com.example.scentboxd.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Perfume extends ScentItem {

    private List<String> notes;
    private int releaseYear;
    private ScentFamily family;

    // Vollständiger Konstruktor
    public Perfume(int id, String name, String brand, List<String> notes, int releaseYear, ScentFamily family) {
        super(id, name, brand);
        this.notes = (notes != null) ? new ArrayList<>(notes) : new ArrayList<>();
        this.releaseYear = releaseYear;
        this.family = family;
    }

    // Einfacher Konstruktor (nur Pflichtfelder)
    public Perfume(int id, String name) {
        super(id, name);
        this.notes = new ArrayList<>();
        this.releaseYear = -1;
        this.family = null;
    }

    // Konstruktor mit Name + Brand + Notes
    public Perfume(int id, String name, String brand, List<String> notes) {
        this(id, name, brand, notes, -1, null);
    }

    public List<String> getNotes() {
        return Collections.unmodifiableList(notes);
    }

    public void addNote(String note) {
        if (note == null || note.isBlank()) {
            throw new IllegalArgumentException("Note darf nicht leer sein.");
        }
        notes.add(note.trim());
    }
    public void setNotes(List<String> notes) {
        // Erstellt eine neue ArrayList als Kopie (Defensive Copy),
        // damit externe Änderungen an der Liste 'notes' das Objekt nicht beeinflussen.
        this.notes = (notes != null) ? new ArrayList<>(notes) : new ArrayList<>();
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        if(releaseYear < 0) {
            throw new IllegalArgumentException("Release year darf nicht negativ sein.");
        }
        this.releaseYear = releaseYear;
    }

    public ScentFamily getFamily() {
        return family;
    }

    public void setFamily(ScentFamily family) {
        this.family = family;
    }

    @Override
    public String getDisplayName() {
        return getBrand() + " – " + getName() +
                (family != null ? " (" + family.name().toLowerCase() + ")" : "");
    }
}
