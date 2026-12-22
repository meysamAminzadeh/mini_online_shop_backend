
package de.minishop.shop.cart.infrastructure;

import java.util.List;

import org.springframework.stereotype.Component;

import de.minishop.shop.cart.domain.Cart;
import de.minishop.shop.cart.domain.CartItem;

@Component
public class CartMapper {

    public Cart toDomain(
            CartEntity cartEntity,
            List<CartItemEntity> itemEntities) {

        List<CartItem> items = itemEntities.stream()
                .map(item -> new CartItem(
                        item.getItemId(),
                        item.getProductId(),
                        item.getProductName(),
                        item.getUnitPrice(),
                        item.getQuantity()
                ))
                .toList();

        return Cart.reconstitute(
                cartEntity.getId(),
                cartEntity.getStatus(),
                items,
                cartEntity.getCreatedAt(),
                cartEntity.getUpdatedAt()
        );
    }

    public CartEntity toEntity(Cart cart) {
        return new CartEntity(
                cart.getId(),
                cart.getStatus(),
                cart.getCreatedAt(),
                cart.getUpdatedAt()
        );
    }

    public List<CartItemEntity> toItemEntities(
            Cart cart,
            CartEntity cartEntity) {

        return cart.getItems().stream()
                .map(item -> new CartItemEntity(
                        item.getId(),
                        cartEntity,
                        item.getProductId(),
                        item.getProductName(),
                        item.getUnitPrice(),
                        item.getQuantity()
                ))
                .toList();
    }
}
