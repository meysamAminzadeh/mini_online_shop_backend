
package de.minishop.shop.order.application;

import de.minishop.shop.cart.application.CartService;
import de.minishop.shop.cart.domain.Cart;
import de.minishop.shop.cart.domain.CartItem;
import de.minishop.shop.customer.infrastructure.CustomerEntity;
import de.minishop.shop.customer.infrastructure.CustomerRepository;
import de.minishop.shop.order.api.CheckoutRequest;
import de.minishop.shop.order.domain.Order;
import de.minishop.shop.order.domain.OrderItem;
import de.minishop.shop.order.domain.OrderStatus;
import de.minishop.shop.order.infrastructure.OrderEntity;
import de.minishop.shop.order.infrastructure.OrderItemRepository;
import de.minishop.shop.order.infrastructure.OrderMapper;
import de.minishop.shop.order.infrastructure.OrderRepository;
import de.minishop.shop.product.domain.Product;
import de.minishop.shop.product.application.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderService {

    private final CartService cartService;
    private final ProductService productService;
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderMapper orderMapper;

    public OrderService(
            CartService cartService,
            ProductService productService,
            CustomerRepository customerRepository,
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            OrderMapper orderMapper
    ) {
        this.cartService = cartService;
        this.productService = productService;
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.orderMapper = orderMapper;
    }

    public Order placeOrder(CheckoutRequest request) {

        if (orderRepository.findByCartId(request.cartId()).isPresent()) {
            throw new IllegalArgumentException(
                    "An order already exists for this cart."
            );
        }

        Cart cart = cartService.getCart(request.cartId());

        if (cart.getItems().isEmpty()) {
            throw new IllegalArgumentException(
                    "Cannot place an order with an empty cart."
            );
        }

        String firstName;
        String lastName;
        String email;
        Long customerId = request.customerId();

        if (customerId != null) {
            CustomerEntity customer = customerRepository.findById(customerId)
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Customer not found."
                    ));

            firstName = customer.getFirstName();
            lastName = customer.getLastName();
            email = customer.getEmail();

        } else {
            if (request.firstName() == null || request.firstName().isBlank()
                    || request.lastName() == null || request.lastName().isBlank()
                    || request.email() == null || request.email().isBlank()) {
                throw new IllegalArgumentException(
                        "Guest customer details are required."
                );
            }

            firstName = request.firstName().trim();
            lastName = request.lastName().trim();
            email = request.email().trim().toLowerCase();
        }

        List<OrderItem> orderItems = cart.getItems().stream()
                .map(this::createOrderItem)
                .toList();

        Order order = new Order(
                null,
                cart.getId(),
                customerId,
                firstName,
                lastName,
                email,
                orderItems,
                OrderStatus.PLACED,
                Instant.now()
        );

        OrderEntity savedOrder = orderRepository.save(
                orderMapper.toEntity(order)
        );

        orderItemRepository.saveAll(
                orderMapper.toItemEntities(order, savedOrder)
        );

        cartService.checkout(cart.getId());

        List<de.minishop.shop.order.infrastructure.OrderItemEntity> savedItems =
                orderItemRepository.findByOrder_Id(savedOrder.getId());

        return orderMapper.toDomain(savedOrder, savedItems);
    }

    private OrderItem createOrderItem(CartItem cartItem) {
        Optional<Product> product = productService.getActiveProductById(
                cartItem.getProductId()
        );

        return new OrderItem(
                null,
                product.get().getId(),
                product.get().getName(),
                product.get().getPrice(),
                cartItem.getQuantity()
        );
    }
}
