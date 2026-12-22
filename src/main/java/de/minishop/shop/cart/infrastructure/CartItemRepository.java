package de.minishop.shop.cart.infrastructure;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository
        extends JpaRepository<CartItemEntity, Long> {

    List<CartItemEntity> findByCart_Id(UUID cartId);

    Optional<CartItemEntity> findByItemIdAndCart_Id(
            UUID itemId,
            UUID cartId
    );

    void deleteByItemIdAndCart_Id(
            UUID itemId,
            UUID cartId
    );
}
