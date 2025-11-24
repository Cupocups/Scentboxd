package com.example.scentboxd.service;

import com.example.scentboxd.model.Perfume;
import com.example.scentboxd.model.ScentFamily;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PerfumeServiceTest {

    private PerfumeService perfumeService;

    @BeforeEach
    void setUp() {
        perfumeService = new PerfumeService();
    }

    @Test
    void getAllPerfumes_returnsAllDummyPerfumes() {
        List<Perfume> all = perfumeService.getAllPerfumes();

        assertEquals(5, all.size(), "Es sollten 5 Dummy-Parfums geladen werden.");
    }

    @Test
    void getAllPerfumes_returnsUnmodifiableList() {
        List<Perfume> all = perfumeService.getAllPerfumes();

        assertThrows(UnsupportedOperationException.class, () -> {
            all.add(null);
        }, "Die zurückgegebene Liste sollte unveränderbar sein.");
    }

    @Test
    void search_nullOrBlank_returnsAllPerfumes() {
        List<Perfume> resultNull = perfumeService.search(null);
        List<Perfume> resultEmpty = perfumeService.search("");
        List<Perfume> resultSpaces = perfumeService.search("   ");

        assertEquals(5, resultNull.size(), "Bei null-Query sollten alle Parfums zurückkommen.");
        assertEquals(5, resultEmpty.size(), "Bei leerer Query sollten alle Parfums zurückkommen.");
        assertEquals(5, resultSpaces.size(), "Bei Blank-Query sollten alle Parfums zurückkommen.");
    }

    @Test
    void search_byName_findsMatchingPerfume() {
        List<Perfume> result = perfumeService.search("Sauvage");

        assertEquals(1, result.size());
        assertEquals("Sauvage", result.getFirst().getName());
    }

    @Test
    void search_byBrand_findsMatchingPerfumes() {
        List<Perfume> result = perfumeService.search("Dior");

        assertEquals(1, result.size());
        assertEquals("Dior", result.getFirst().getBrand());
    }

    @Test
    void search_byNote_findsMatchingPerfumes() {
        List<Perfume> result = perfumeService.search("Citrus");

        // In deinen Dummy-Daten:
        // - Bleu de Chanel: "Citrus"
        // - Acqua di Gio: "Citrus"
        assertTrue(result.size() >= 2, "Mindestens zwei Parfums sollten Citrus enthalten.");

        List<String> names = result.stream()
                .map(Perfume::getName)
                .toList();

        assertTrue(names.contains("Bleu de Chanel"));
        assertTrue(names.contains("Acqua di Gio"));
    }

    @Test
    void search_caseInsensitive() {
        List<Perfume> lower = perfumeService.search("sauvage");
        List<Perfume> upper = perfumeService.search("SAUVAGE");

        assertEquals(1, lower.size());
        assertEquals(1, upper.size());
        assertEquals("Sauvage", lower.getFirst().getName());
        assertEquals("Sauvage", upper.getFirst().getName());
    }

    @Test
    void search_unknownQuery_returnsEmptyList() {
        List<Perfume> result = perfumeService.search("irgendwaswasesnichtgibt");

        assertTrue(result.isEmpty(), "Bei unbekannter Query sollte die Liste leer sein.");
    }

    @Test
    void filterByFamily_null_returnsAllPerfumes() {
        List<Perfume> result = perfumeService.filterByFamily(null);

        assertEquals(5, result.size(), "Bei null-Family sollten alle Parfums zurückgegeben werden.");
    }

    @Test
    void filterByFamily_FRESH_returnsOnlyFreshPerfumes() {
        List<Perfume> result = perfumeService.filterByFamily(ScentFamily.FRESH);

        assertFalse(result.isEmpty(), "Es sollte mindestens ein FRESH-Parfum geben.");

        // In deinen Dummy-Daten:
        // 1: Sauvage (FRESH)
        // 4: Acqua di Gio (FRESH)
        List<String> names = result.stream()
                .map(Perfume::getName)
                .toList();

        assertTrue(names.contains("Sauvage"));
        assertTrue(names.contains("Acqua di Gio"));
        assertEquals(2, result.size(), "Genau zwei Parfums sollten FRESH sein.");
    }

    @Test
    void filterByFamily_WOODY_returnsOnlyWoodyPerfumes() {
        List<Perfume> result = perfumeService.filterByFamily(ScentFamily.WOODY);

        // In deinen Dummy-Daten:
        // 2: Bleu de Chanel (WOODY)
        // 3: Aventus (WOODY)
        List<String> names = result.stream()
                .map(Perfume::getName)
                .toList();

        assertTrue(names.contains("Bleu de Chanel"));
        assertTrue(names.contains("Aventus"));
        assertEquals(2, result.size(), "Genau zwei Parfums sollten WOODY sein.");
    }

    @Test
    void filterByFamily_ORIENTAL_returnsOnlyOrientalPerfumes() {
        List<Perfume> result = perfumeService.filterByFamily(ScentFamily.ORIENTAL);

        assertEquals(1, result.size(), "Genau ein Parfum sollte ORIENTAL sein.");
        assertEquals("La Nuit de l'Homme", result.getFirst().getName());
    }
}