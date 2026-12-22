
package de.minishop.shop.cart.api;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import de.minishop.shop.cart.application.CartService;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CartResponse createCart() {
        return CartResponse.from(cartService.createCart());
    }

    @GetMapping("/{cartId}")
    public CartResponse getCart(@PathVariable UUID cartId) {
        return CartResponse.from(cartService.getCart(cartId));
    }

    @PostMapping("/{cartId}/items")
    public CartResponse addItem(
            @PathVariable UUID cartId,
            @Valid @RequestBody AddCartItemRequest request) {

        return CartResponse.from(
                cartService.addItem(
                        cartId,
                        request.productId(),
                        request.quantity()
                )
        );
    }

    @PatchMapping("/{cartId}/items/{itemId}")
    public CartResponse updateItemQuantity(
            @PathVariable UUID cartId,
            @PathVariable UUID itemId,
            @Valid @RequestBody UpdateCartItemRequest request) {

        return CartResponse.from(
                cartService.updateItemQuantity(
                        cartId,
                        itemId,
                        request.quantity()
                )
        );
    }

    @DeleteMapping("/{cartId}/items/{itemId}")
    public CartResponse removeItem(
            @PathVariable UUID cartId,
            @PathVariable UUID itemId) {

        return CartResponse.from(
                cartService.removeItem(cartId, itemId)
        );
    }
}
