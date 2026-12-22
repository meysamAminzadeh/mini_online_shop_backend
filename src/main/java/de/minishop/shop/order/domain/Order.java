
package de.minishop.shop.order.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Order {

    private final Long id;
    private final UUID cartId;
    private final Long customerId;

    private final String customerFirstName;
    private final String customerLastName;
    private final String customerEmail;

    private final List<OrderItem> items;

    private OrderStatus status;
    private final Instant createdAt;

    public Order(
            Long id,
            UUID cartId,
            Long customerId,
            String customerFirstName,
            String customerLastName,
            String customerEmail,
            List<OrderItem> items,
            OrderStatus status,
            Instant createdAt
    ) {
        this.id = id;
        this.cartId = Objects.requireNonNull(cartId);
        this.customerId = customerId;

        if (customerFirstName == null || customerFirstName.isBlank()) {
            throw new IllegalArgumentException("First name is required.");
        }

        if (customerLastName == null || customerLastName.isBlank()) {
            throw new IllegalArgumentException("Last name is required.");
        }

        if (customerEmail == null || customerEmail.isBlank()) {
            throw new IllegalArgumentException("Email is required.");
        }

        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain items.");
        }

        this.customerFirstName = customerFirstName.trim();
        this.customerLastName = customerLastName.trim();
        this.customerEmail = customerEmail.trim().toLowerCase();
        this.items = new ArrayList<>(items);
        this.status = Objects.requireNonNull(status);
        this.createdAt = Objects.requireNonNull(createdAt);
    }

    public BigDecimal getTotalPrice() {
        return items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void cancel() {
        if (status != OrderStatus.PLACED) {
            throw new IllegalStateException(
                    "Only placed orders can be cancelled."
            );
        }

        status = OrderStatus.CANCELLED;
    }

    public Long getId() {
        return id;
    }

    public UUID getCartId() {
        return cartId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getCustomerFirstName() {
        return customerFirstName;
    }

    public String getCustomerLastName() {
        return customerLastName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}