
package de.minishop.shop.order.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class OrderItem {

    private final Long id;
    private final Long productId;
    private final String productName;
    private final BigDecimal unitPrice;
    private final int quantity;

    public OrderItem(
            Long id,
            Long productId,
            String productName,
            BigDecimal unitPrice,
            int quantity
    ) {
        if (productId == null || productId <= 0) {
            throw new IllegalArgumentException("Invalid product ID.");
        }

        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name is required.");
        }

        Objects.requireNonNull(unitPrice, "Unit price is required.");

        if (unitPrice.compareTo(BigDecimal.ZERO) < 0
                || unitPrice.stripTrailingZeros().scale() > 2) {
            throw new IllegalArgumentException("Invalid unit price.");
        }

        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }

        this.id = id;
        this.productId = productId;
        this.productName = productName.trim();
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public Long getId() {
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
}
