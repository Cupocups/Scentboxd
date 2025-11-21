package com.example.scentboxd.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScentItemTest {

    // Wir erstellen eine kleine Test-Subklasse, weil ScentItem abstract ist
    static class TestScentItem extends ScentItem {
        public TestScentItem(int id, String name, String brand) {
            super(id, name, brand);
        }

        public TestScentItem(int id, String name) {
            super(id, name);
        }
    }

    // ---------- Konstruktoren ----------

    @Test
    void constructor_setsAllFieldsCorrectly() {
        ScentItem item = new TestScentItem(1, "Dior Homme", "Dior");
        assertEquals(1, item.getId());
        assertEquals("Dior Homme", item.getName());
        assertEquals("Dior", item.getBrand());
    }

    @Test
    void secondConstructor_setsBrandToUnknown() {
        ScentItem item = new TestScentItem(1, "Acqua di Gio");
        assertEquals(1, item.getId());
        assertEquals("Acqua di Gio", item.getName());
        assertEquals("Unknown", item.getBrand());
    }

    // ---------- setId ----------

    @Test
    void setId_acceptsPositiveValues() {
        ScentItem item = new TestScentItem(1, "Test", "Brand");
        item.setId(999);
        assertEquals(999, item.getId());
    }

    @Test
    void setId_throwsWhenNegative() {
        ScentItem item = new TestScentItem(1, "Test", "Brand");
        assertThrows(IllegalArgumentException.class, () -> item.setId(-5));
    }

    // ---------- setName ----------

    @Test
    void setName_trimsWhitespace() {
        ScentItem item = new TestScentItem(1, "Test", "Brand");
        item.setName("  Bleu de Chanel   ");
        assertEquals("Bleu de Chanel", item.getName());
    }

    @Test
    void setName_throwsWhenNullOrBlank() {
        ScentItem item = new TestScentItem(1, "Test", "Brand");

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> item.setName(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> item.setName("  "))
        );
    }

    // ---------- setBrand ----------

    @Test
    void setBrand_trimsWhitespace() {
        ScentItem item = new TestScentItem(1, "Test", "Brand");
        item.setBrand("   Chanel   ");
        assertEquals("Chanel", item.getBrand());
    }

    @Test
    void setBrand_throwsWhenNullOrBlank() {
        ScentItem item = new TestScentItem(1, "Test", "Brand");

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> item.setBrand(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> item.setBrand("   "))
        );
    }

    // ---------- getDisplayName ----------

    @Test
    void getDisplayName_returnsExpectedFormat() {
        ScentItem item = new TestScentItem(1, "Le Male", "Jean Paul Gaultier");

        assertEquals("Jean Paul Gaultier – Le Male", item.getDisplayName());
    }
}
