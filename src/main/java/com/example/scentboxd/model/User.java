package com.example.scentboxd.model;

public class User {

    private int id;
    private String username;
    private String passwordHash;
    private String email;

    // Hauptkonstruktor
    public User(int id, String username, String passwordHash, String email) {
        setId(id);
        setUsername(username);
        setPasswordHash(passwordHash);
        setEmail(email);
    }

    // Überladener Konstruktor ohne ID (z. B. vor Speicherung)
    public User(String username, String passwordHash, String email) {
        this(0, username, passwordHash, email);
    }

    // Getter & Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("ID darf nicht negativ sein.");
        }
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username darf nicht leer sein.");
        }
        this.username = username.trim();
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("PasswordHash darf nicht leer sein.");
        }
        this.passwordHash = passwordHash.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Ungültige E-Mail-Adresse.");
        }
        this.email = email.trim();
    }

    public boolean canEditPerfumes() {
        return false; // Standard: darf nicht bearbeiten
    }

    public String getDisplayName() {
        return getUsername();
    }

    @Override
    public String toString() {
        return username + " (" + email + ")";
    }
}
