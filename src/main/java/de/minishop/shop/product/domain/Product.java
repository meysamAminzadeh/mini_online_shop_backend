
package de.minishop.shop.product.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class Product {

    private final Long id;
    private final String name;
    private final String description;
    private final BigDecimal price;
    private final ProductCategory category;
    private final String imageUrl;
    private final boolean active;

    public Product(
            Long id,
            String name,
            String description,
            BigDecimal price,
            ProductCategory category,
            String imageUrl,
            boolean active) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Product name must not be empty."
            );
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Product price must not be negative or null."
            );
        }

        if (price.scale() > 2
                && price.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException(
                    "Product price must not have more than two decimal places."
            );
        }

        this.id = id;
        this.name = name.trim();
        this.description = description;
        this.price = price;
        this.category = Objects.requireNonNull(
                category, "Product category must not be null."
        );
        this.imageUrl = imageUrl;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public boolean isActive() {
        return active;
    }
}
