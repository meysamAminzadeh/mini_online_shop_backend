
package de.minishop.shop.cart.api;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import de.minishop.shop.cart.domain.Cart;

public record CartResponse(
        UUID id,
        String status,
        List<CartItemResponse> items,
        BigDecimal totalPrice,
        Instant createdAt,
        Instant updatedAt
) {

    public static CartResponse from(Cart cart) {
        return new CartResponse(
                cart.getId(),
                cart.getStatus().name(),
                cart.getItems().stream()
                        .map(CartItemResponse::from)
                        .toList(),
                cart.getTotalPrice(),
                cart.getCreatedAt(),
                cart.getUpdatedAt()
        );
    }
}
