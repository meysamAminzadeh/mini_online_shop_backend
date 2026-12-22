
package de.minishop.shop.product.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class ProductTest {

    @Test
    void shouldCreateProductWithValidData() {

        Product product = new Product(
                1L,
                "Wireless Headphones",
                "Premium wireless headphones",
                new BigDecimal("89.99"),
                ProductCategory.TECHNOLOGY,
                "/images/headphones.jpg",
                true
        );

        assertEquals(1L, product.getId());
        assertEquals("Wireless Headphones", product.getName());
        assertEquals(
                0,
                new BigDecimal("89.99").compareTo(product.getPrice())
        );
        assertEquals(ProductCategory.TECHNOLOGY, product.getCategory());
        assertTrue(product.isActive());
    }

    @Test
    void shouldRejectEmptyProductName() {

        assertThrows(IllegalArgumentException.class, () ->
                new Product(
                        1L,
                        "",
                        "Description",
                        new BigDecimal("89.99"),
                        ProductCategory.TECHNOLOGY,
                        "/images/headphones.jpg",
                        true
                )
        );
    }

    @Test
    void shouldRejectNegativePrice() {

        assertThrows(IllegalArgumentException.class, () ->
                new Product(
                        1L,
                        "Headphones",
                        "Description",
                        new BigDecimal("-10.00"),
                        ProductCategory.TECHNOLOGY,
                        "/images/headphones.jpg",
                        true
                )
        );
    }

    @Test
    void shouldTrimProductName() {

        Product product = new Product(
                1L,
                "  Headphones  ",
                "Description",
                new BigDecimal("89.99"),
                ProductCategory.TECHNOLOGY,
                "/images/headphones.jpg",
                true
        );

        assertEquals("Headphones", product.getName());
    }
    
    @Test
    void shouldRejectNullPrice() {

        assertThrows(IllegalArgumentException.class, () ->
                new Product(
                        1L,
                        "Headphones",
                        "Description",
                        null,
                        ProductCategory.TECHNOLOGY,
                        "/images/headphones.jpg",
                        true
                )
        );
    }
    
    @Test
    void shouldRejectPriceWithMoreThanTwoDecimalPlaces() {

        assertThrows(IllegalArgumentException.class, () ->
                new Product(
                        1L,
                        "Headphones",
                        "Description",
                        new BigDecimal("89.999"),
                        ProductCategory.TECHNOLOGY,
                        "/images/headphones.jpg",
                        true
                )
        );
    }
    
    @Test
    void shouldAcceptPriceWithTrailingZeros() {

        Product product = new Product(
                1L,
                "Headphones",
                "Description",
                new BigDecimal("89.990"),
                ProductCategory.TECHNOLOGY,
                "/images/headphones.jpg",
                true
        );

        assertEquals(
                0,
                new BigDecimal("89.99").compareTo(product.getPrice())
        );
    }
    
    @Test
    void shouldRejectNullProductName() {

        assertThrows(IllegalArgumentException.class, () ->
                new Product(
                        1L,
                        null,
                        "Description",
                        new BigDecimal("89.99"),
                        ProductCategory.TECHNOLOGY,
                        "/images/headphones.jpg",
                        true
                )
        );
    }
    
    @Test
    void shouldRejectBlankProductName() {

        assertThrows(IllegalArgumentException.class, () ->
                new Product(
                        1L,
                        "   ",
                        "Description",
                        new BigDecimal("89.99"),
                        ProductCategory.TECHNOLOGY,
                        "/images/headphones.jpg",
                        true
                )
        );
    }
}
