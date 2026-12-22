
package de.minishop.shop.cart.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Cart {

	private final UUID id;
	private CartStatus status;
	private final List<CartItem> items;
	private final Instant createdAt;
	private Instant updatedAt;

	public Cart() {
		this(UUID.randomUUID(), CartStatus.ACTIVE, new ArrayList<>(), Instant.now(), Instant.now());
	}

	Cart(UUID id, CartStatus status, List<CartItem> items, Instant createdAt, Instant updatedAt) {

		this.id = id;
		this.status = status;
		this.items = new ArrayList<>(items);
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	public void addItem(Long productId, String productName, BigDecimal unitPrice, int quantity) {

		ensureActive();

		CartItem existingItem = items.stream().filter(item -> item.getProductId().equals(productId)).findFirst()
				.orElse(null);

		if (existingItem != null) {
			existingItem.updateQuantity(existingItem.getQuantity() + quantity);
		} else {
			items.add(new CartItem(productId, productName, unitPrice, quantity));
		}

		touch();
	}

	public void removeItem(UUID itemId) {
		ensureActive();

		boolean removed = items.removeIf(item -> item.getId().equals(itemId));

		if (!removed) {
			throw new IllegalArgumentException("Cart item not found.");
		}

		touch();
	}

	public void updateItemQuantity(UUID itemId, int quantity) {
		ensureActive();

		CartItem item = findItem(itemId);
		item.updateQuantity(quantity);

		touch();
	}

	public static Cart reconstitute(
	        UUID id,
	        CartStatus status,
	        List<CartItem> items,
	        Instant createdAt,
	        Instant updatedAt) {

	    return new Cart(id, status, items, createdAt, updatedAt);
	}
	
	public BigDecimal getTotalPrice() {
		return items.stream().map(CartItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
	}

	public void checkout() {
		ensureActive();

		if (items.isEmpty()) {
			throw new IllegalStateException("Cannot checkout an empty cart.");
		}

		this.status = CartStatus.CHECKED_OUT;
		touch();
	}

	private CartItem findItem(UUID itemId) {
		return items.stream().filter(item -> item.getId().equals(itemId)).findFirst()
				.orElseThrow(() -> new IllegalArgumentException("Cart item not found."));
	}

	private void ensureActive() {
		if (status != CartStatus.ACTIVE) {
			throw new IllegalStateException("Cart is not active.");
		}
	}

	private void touch() {
		this.updatedAt = Instant.now();
	}

	public UUID getId() {
		return id;
	}

	public CartStatus getStatus() {
		return status;
	}

	public List<CartItem> getItems() {
		return List.copyOf(items);
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public Instant getUpdatedAt() {
		return updatedAt;
	}
}
