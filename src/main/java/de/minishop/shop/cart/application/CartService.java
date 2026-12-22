
package de.minishop.shop.cart.application;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import de.minishop.shop.cart.domain.Cart;
import de.minishop.shop.cart.domain.CartItem;
import de.minishop.shop.cart.infrastructure.CartEntity;
import de.minishop.shop.cart.infrastructure.CartItemEntity;
import de.minishop.shop.cart.infrastructure.CartItemRepository;
import de.minishop.shop.cart.infrastructure.CartMapper;
import de.minishop.shop.cart.infrastructure.CartRepository;
import de.minishop.shop.product.application.ProductService;
import de.minishop.shop.product.domain.Product;

@Service
@Transactional
public class CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final CartMapper cartMapper;
    private final ProductService productService;

    public CartService(
            CartRepository cartRepository,
            CartItemRepository cartItemRepository,
            CartMapper cartMapper,
            ProductService productService) {

        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.cartMapper = cartMapper;
        this.productService = productService;
    }

    public Cart createCart() {
        Cart cart = new Cart();

        CartEntity entity = cartRepository.save(
                cartMapper.toEntity(cart)
        );

        return cart;
    }

    @Transactional(readOnly = true)
    public Cart getCart(UUID cartId) {
        return loadCart(cartId);
    }

    public Cart addItem(
            UUID cartId,
            Long productId,
            int quantity) {

        Cart cart = loadCart(cartId);

        Product product = productService
                .getActiveProductById(productId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Active product not found."
                ));

        cart.addItem(
                product.getId(),
                product.getName(),
                product.getPrice(),
                quantity
        );

        return saveCart(cart);
    }

    public Cart updateItemQuantity(
            UUID cartId,
            UUID itemId,
            int quantity) {

        Cart cart = loadCart(cartId);
        cart.updateItemQuantity(itemId, quantity);

        return saveCart(cart);
    }

    public Cart removeItem(UUID cartId, UUID itemId) {
        Cart cart = loadCart(cartId);
        cart.removeItem(itemId);

        return saveCart(cart);
    }

    public Cart checkout(UUID cartId) {
        Cart cart = loadCart(cartId);
        cart.checkout();

        return saveCart(cart);
    }

    private Cart loadCart(UUID cartId) {
        CartEntity entity = cartRepository.findById(cartId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Cart not found."
                ));

        List<CartItemEntity> items =
                cartItemRepository.findByCart_Id(cartId);

        return cartMapper.toDomain(entity, items);
    }

    private Cart saveCart(Cart cart) {

        CartEntity cartEntity = cartRepository.save(
                cartMapper.toEntity(cart)
        );

        List<CartItemEntity> existingItems =
                cartItemRepository.findByCart_Id(cart.getId());

        cartItemRepository.deleteAll(existingItems);

        // مهم: حذف‌ها را قبل از درج مجدد در دیتابیس اجرا می‌کنیم.
        cartItemRepository.flush();

        List<CartItemEntity> itemEntities =
                cartMapper.toItemEntities(cart, cartEntity);

        cartItemRepository.saveAll(itemEntities);

        return cart;
    }
}
