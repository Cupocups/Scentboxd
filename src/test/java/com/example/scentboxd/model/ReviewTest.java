package com.example.scentboxd.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReviewTest {

    private User testUser;
    private Perfume testPerfume;

    @BeforeEach
    void setUp() {
        // User hat Konstruktor: User(String, String, String)
        // Reihenfolge bitte ggf. an deine Klasse anpassen (z.B. username, passwordHash, email)
        testUser = new User(
                "alice",
                "hashedPw123",
                "alice@example.com"
        );

        // Perfume hat Konstruktor: Perfume(int, String, String, List<String>, int, ScentFamily)
        List<String> notes = Arrays.asList("fresh", "citrus");

        testPerfume = new Perfume(
                1,
                "Aqua di Code",
                "ChatGPT Fragrances",
                notes,
                2024,
                ScentFamily.FRESH
        );
    }

    @Test
    void constructor_setsFieldsCorrectly_andUsesNowAsTimestamp() {
        int rating = 4;
        String text = "Sehr angenehmer Duft.";

        Review review = new Review(testUser, testPerfume, rating, text);

        assertEquals(testUser, review.getUser());
        assertEquals(testPerfume, review.getPerfume());
        assertEquals(rating, review.getRating());
        assertEquals(text, review.getText());
        assertNotNull(review.getTimestamp());
    }

    @Test
    void fullConstructor_usesProvidedTimestamp() {
        int rating = 5;
        String text = "Mein Lieblingsduft!";
        LocalDateTime ts = LocalDateTime.of(2024, 5, 1, 12, 0);

        Review review = new Review(testUser, testPerfume, rating, text, ts);

        assertEquals(ts, review.getTimestamp());
    }

    @Test
    void ratingBelowOne_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
                new Review(testUser, testPerfume, 0, "zu niedrig")
        );
    }

    @Test
    void ratingAboveFive_throwsException() {
        assertThrows(IllegalArgumentException.class, () ->
                new Review(testUser, testPerfume, 6, "zu hoch")
        );
    }

    @Test
    void setRating_withValidValue_updatesRating() {
        Review review = new Review(testUser, testPerfume, 3, "okay");

        review.setRating(5);

        assertEquals(5, review.getRating());
    }

    @Test
    void setRating_invalidValue_throwsException_andDoesNotChangeOldRating() {
        Review review = new Review(testUser, testPerfume, 3, "okay");

        assertThrows(IllegalArgumentException.class, () -> review.setRating(0));
        assertEquals(3, review.getRating());
    }

    @Test
    void nullText_inConstructor_isReplacedWithEmptyString() {
        Review review = new Review(testUser, testPerfume, 4, null);

        assertEquals("", review.getText());
    }

    @Test
    void nullText_inSetter_isReplacedWithEmptyString() {
        Review review = new Review(testUser, testPerfume, 4, "text");

        review.setText(null);

        assertEquals("", review.getText());
    }

    @Test
    void nullUser_throwsException() {
        assertThrows(NullPointerException.class, () ->
                new Review(null, testPerfume, 4, "test")
        );
    }

    @Test
    void nullPerfume_throwsException() {
        assertThrows(NullPointerException.class, () ->
                new Review(testUser, null, 4, "test")
        );
    }

    @Test
    void nullTimestamp_inFullConstructor_throwsException() {
        assertThrows(NullPointerException.class, () ->
                new Review(testUser, testPerfume, 4, "test", null)
        );
    }
}