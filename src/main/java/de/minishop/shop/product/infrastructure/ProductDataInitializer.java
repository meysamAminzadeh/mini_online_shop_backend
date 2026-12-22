
package de.minishop.shop.product.infrastructure;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import de.minishop.shop.product.domain.ProductCategory;

@Component
public class ProductDataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    public ProductDataInitializer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {

        if (productRepository.count() > 0) {
            return;
        }

        List<ProductEntity> products = List.of(

                new ProductEntity(
                        "Wireless Headphones",
                        "Premium wireless headphones with noise cancellation",
                        new BigDecimal("89.99"),
                        ProductCategory.TECHNOLOGY,
                        "/images/headphones.jpg",
                        true
                ),

                new ProductEntity(
                        "Mechanical Keyboard",
                        "Mechanical keyboard with tactile switches",
                        new BigDecimal("119.90"),
                        ProductCategory.TECHNOLOGY,
                        "/images/keyboard.jpg",
                        true
                ),

                new ProductEntity(
                        "Modern Desk Chair",
                        "Ergonomic office chair for everyday work",
                        new BigDecimal("249.00"),
                        ProductCategory.HOME,
                        "/images/chair.jpg",
                        true
                ),

                new ProductEntity(
                        "Leather Wallet",
                        "Minimalist leather wallet",
                        new BigDecimal("39.90"),
                        ProductCategory.ACCESSORIES,
                        "/images/wallet.jpg",
                        true
                )
        );

        productRepository.saveAll(products);
    }
}
