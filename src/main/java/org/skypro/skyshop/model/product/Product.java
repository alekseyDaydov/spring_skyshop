package org.skypro.skyshop.model.product;

import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    protected final String TERM_PRODUCT = "PRODUCT";
    private final String name;
    private final UUID id;

    public Product(String name, UUID id) {
        if (("null" == name) || name.isBlank()) {
            throw new IllegalArgumentException("Поле Имя не может быть пустым");
        }
        this.name = name;
        this.id = id;
    }

    public abstract boolean isSpecial();

    public abstract int getPrice();

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String searchTerm() {
        return getName();
    }

    @Override
    public String getContent() {
        return TERM_PRODUCT;
    }

    @Override
    public String toString() {
        return "<" + name + ">:";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null) return false;
        Searchable product = (Searchable) other;
        return Objects.equals(name, product.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    @Override
    public UUID getId() {
        return id;
    }
}
