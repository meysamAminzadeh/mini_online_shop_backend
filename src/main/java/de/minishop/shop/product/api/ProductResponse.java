
package de.minishop.shop.product.api;

import java.math.BigDecimal;

import de.minishop.shop.product.domain.Product;
import de.minishop.shop.product.domain.ProductCategory;

public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        ProductCategory category,
        String imageUrl,
        boolean active
) {

    public static ProductResponse from(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory(),
                product.getImageUrl(),
                product.isActive()
        );
    }
}
