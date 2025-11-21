package com.example.scentboxd.model;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class PerfumeTest {

    // ---------- Konstruktoren ----------

    @Test
    void fullConstructor_setsAllFieldsCorrectly() {
        Perfume p = new Perfume(
                1,
                "Dior Homme",
                "Dior",
                List.of("iris", "cacao"),
                2011,
                ScentFamily.WOODY
        );

        assertEquals(1, p.getId());
        assertEquals("Dior Homme", p.getName());
        assertEquals("Dior", p.getBrand());
        assertEquals(List.of("iris", "cacao"), p.getNotes());
        assertEquals(2011, p.getReleaseYear());
        assertEquals(ScentFamily.WOODY, p.getFamily());
    }

    @Test
    void constructor_withNullNotes_createsEmptyList() {
        Perfume p = new Perfume(1, "Aventus", "Creed", null, 2010, ScentFamily.FRESH);
        assertNotNull(p.getNotes());
        assertTrue(p.getNotes().isEmpty());
    }

    @Test
    void constructor_defensivelyCopiesNotes() {
        List<String> original = new ArrayList<>(List.of("bergamot", "musk"));
        Perfume p = new Perfume(1, "Test", "Brand", original, 2020, null);

        // mutate original list
        original.add("newNote");

        // perfume notes should not change
        assertEquals(List.of("bergamot", "musk"), p.getNotes(),
                "notes should be defensively copied");
    }

    // ---------- Notes ----------

    @Test
    void setNotes_replacesWithDefensiveCopy_ifSetterExists() {
        Perfume p = new Perfume(1, "Test", "Brand", List.of("a"), 2020, null);

        List<String> notes = new ArrayList<>(List.of("vanilla", "amber"));
        p.setNotes(notes);

        notes.add("citrus"); // mutate external list

        assertEquals(List.of("vanilla", "amber"), p.getNotes(),
                "setNotes should defensively copy");
    }

    @Test
    void addNote_addsTrimmedNote_ifMethodExists() {
        Perfume p = new Perfume(1, "Test", "Brand", null, 2020, null);

        p.addNote("  sandalwood  ");
        assertEquals(List.of("sandalwood"), p.getNotes());
    }

    @Test
    void addNote_throwsOnBlank_ifMethodExists() {
        Perfume p = new Perfume(1, "Test", "Brand", null, 2020, null);

        assertThrows(IllegalArgumentException.class, () -> p.addNote("   "));
    }

    // ---------- Release Year ----------

    @Test
    void setReleaseYear_acceptsValidYear() {
        Perfume p = new Perfume(1, "Test", "Brand", null, 2020, null);

        p.setReleaseYear(1999);
        assertEquals(1999, p.getReleaseYear());
    }

    @Test
    void setReleaseYear_throwsOnNegative_ifYouValidate() {
        Perfume p = new Perfume(1, "Test", "Brand", null, 2020, null);

        assertThrows(IllegalArgumentException.class, () -> p.setReleaseYear(-1));
    }

    // ---------- Family ----------

    @Test
    void setFamily_setsFamilyCorrectly() {
        Perfume p = new Perfume(1, "Test", "Brand", null, 2020, null);

        p.setFamily(ScentFamily.ORIENTAL);
        assertEquals(ScentFamily.ORIENTAL, p.getFamily());
    }

    // ---------- getDisplayName Override ----------

    @Test
    void getDisplayName_withoutFamily_matchesScentItemFormat() {
        Perfume p = new Perfume(1, "Le Male", "JPG", null, 1995, null);

        assertEquals("JPG – Le Male", p.getDisplayName());
    }

    @Test
    void getDisplayName_withFamily_appendsLowercaseFamily() {
        Perfume p = new Perfume(1, "Le Male", "JPG", null, 1995, ScentFamily.FRESH);

        assertEquals("JPG – Le Male (fresh)", p.getDisplayName());
    }
}
