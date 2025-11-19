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
        if (note != null && !note.isBlank()) {
            notes.add(note);
        }
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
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
