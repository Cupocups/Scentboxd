package com.example.scentboxd.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Review {

    private final User user;
    private final Perfume perfume;
    private int rating;              // 1–5
    private String text;
    private final LocalDateTime timestamp;

    /**
     * Komfort-Konstruktor: Timestamp = jetzt.
     */
    public Review(User user, Perfume perfume, int rating, String text) {
        this(user, perfume, rating, text, LocalDateTime.now());
    }

    /**
     * Vollständiger Konstruktor (z.B. beim Laden aus Datei/Server).
     */
    public Review(User user,
                  Perfume perfume,
                  int rating,
                  String text,
                  LocalDateTime timestamp) {

        this.user = Objects.requireNonNull(user, "user darf nicht null sein");
        this.perfume = Objects.requireNonNull(perfume, "perfume darf nicht null sein");
        this.timestamp = Objects.requireNonNull(timestamp, "timestamp darf nicht null sein");

        setRating(rating); // benutzt die Validierung
        this.text = text != null ? text : "";
    }

    private void validateRating(int rating) {
        if (rating < 1 || rating > 5) {
            // In Phase 2 kannst du hier statt IllegalArgumentException
            // deine InvalidRatingException verwenden.
            throw new IllegalArgumentException("Rating muss zwischen 1 und 5 liegen (1–5).");
        }
    }

    // --- Getter / Setter ---

    public User getUser() {
        return user;
    }

    public Perfume getPerfume() {
        return perfume;
    }

    public int getRating() {
        return rating;
    }

    /**
     * Setzt das Rating mit Validierung (1–5).
     */
    public void setRating(int rating) {
        validateRating(rating);
        this.rating = rating;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text != null ? text : "";
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // Optional, aber oft praktisch
    @Override
    public String toString() {
        return "Review{" +
                "user=" + user.getUsername() +
                ", perfume=" + perfume.getDisplayName() +
                ", rating=" + rating +
                ", text='" + text + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}