
package de.minishop.shop.cart.api;

import java.math.BigDecimal;
import java.util.UUID;

import de.minishop.shop.cart.domain.CartItem;

public record CartItemResponse(
        UUID id,
        Long productId,
        String productName,
        BigDecimal unitPrice,
        int quantity,
        BigDecimal subtotal
) {

    public static CartItemResponse from(CartItem item) {
        return new CartItemResponse(
                item.getId(),
                item.getProductId(),
                item.getProductName(),
                item.getUnitPrice(),
                item.getQuantity(),
                item.getSubtotal()
        );
    }
}
