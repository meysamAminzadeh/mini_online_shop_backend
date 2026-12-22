
package de.minishop.shop.cart.domain;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class CartItem {

    private final UUID id;
    private final Long productId;
    private final String productName;
    private final BigDecimal unitPrice;
    private int quantity;


public CartItem(
        Long productId,
        String productName,
        BigDecimal unitPrice,
        int quantity) {

    this(
            UUID.randomUUID(),
            productId,
            productName,
            unitPrice,
            quantity
    );
}

public CartItem(
        UUID id,
        Long productId,
        String productName,
        BigDecimal unitPrice,
        int quantity) {

    if (productId == null || productId <= 0) {
        throw new IllegalArgumentException(
                "Product ID must be positive."
        );
    }

    if (productName == null || productName.isBlank()) {
        throw new IllegalArgumentException(
                "Product name must not be empty."
        );
    }

    Objects.requireNonNull(
            unitPrice, "Unit price must not be null."
    );

    if (unitPrice.compareTo(BigDecimal.ZERO) < 0
            || unitPrice.stripTrailingZeros().scale() > 2) {
        throw new IllegalArgumentException(
                "Invalid unit price."
        );
    }

    if (quantity < 1) {
        throw new IllegalArgumentException(
                "Quantity must be at least 1."
        );
    }

    this.id = Objects.requireNonNull(id);
    this.productId = productId;
    this.productName = productName.trim();
    this.unitPrice = unitPrice;
    this.quantity = quantity;
}

    public UUID getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    void updateQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException(
                    "Quantity must be at least 1."
            );
        }

        this.quantity = quantity;
    }
}
