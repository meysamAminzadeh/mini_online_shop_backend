
package de.minishop.shop.order.infrastructure;

import de.minishop.shop.order.domain.Order;
import de.minishop.shop.order.domain.OrderItem;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public OrderEntity toEntity(Order order) {
        return new OrderEntity(
                order.getCartId(),
                order.getCustomerId(),
                order.getCustomerFirstName(),
                order.getCustomerLastName(),
                order.getCustomerEmail(),
                order.getStatus(),
                order.getCreatedAt()
        );
    }

    public List<OrderItemEntity> toItemEntities(
            Order order,
            OrderEntity orderEntity
    ) {
        return order.getItems().stream()
                .map(item -> new OrderItemEntity(
                        orderEntity,
                        item.getProductId(),
                        item.getProductName(),
                        item.getUnitPrice(),
                        item.getQuantity()
                ))
                .toList();
    }

    public Order toDomain(
            OrderEntity entity,
            List<OrderItemEntity> itemEntities
    ) {
        List<OrderItem> items = itemEntities.stream()
                .map(item -> new OrderItem(
                        item.getId(),
                        item.getProductId(),
                        item.getProductName(),
                        item.getUnitPrice(),
                        item.getQuantity()
                ))
                .toList();

        return new Order(
                entity.getId(),
                entity.getCartId(),
                entity.getCustomerId(),
                entity.getCustomerFirstName(),
                entity.getCustomerLastName(),
                entity.getCustomerEmail(),
                items,
                entity.getStatus(),
                entity.getCreatedAt()
        );
    }
}
