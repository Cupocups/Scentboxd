package com.example.scentboxd.model;

public abstract class ScentItem {

    private int id;
    private String name;
    private String brand;

    protected ScentItem(int id, String name, String brand) {
        setId(id);
        setName(name);
        setBrand(brand);
    }

    protected ScentItem(int id, String name) {
        this(id, name, "Unknown");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < -1) {
            throw new IllegalArgumentException("ID darf nicht negativ sein.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name darf nicht leer sein.");
        }
        this.name = name.trim();
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand darf nicht leer sein.");
        }
        this.brand = brand.trim();
    }

    // Abstrakte oder Default-Methode (du wolltest beides möglich machen)
    public String getDisplayName() {
        return brand + " – " + name;
    }
}
