
package de.minishop.shop.product.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import de.minishop.shop.product.domain.Product;
import de.minishop.shop.product.domain.ProductCategory;
import de.minishop.shop.product.infrastructure.ProductEntity;
import de.minishop.shop.product.infrastructure.ProductRepository;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(productRepository);
    }

    @Test
    void shouldReturnActiveProducts() {

        ProductEntity headphones = createProductEntity(
                1L,
                "Wireless Headphones",
                "Premium headphones",
                "89.99",
                ProductCategory.TECHNOLOGY
        );

        ProductEntity chair = createProductEntity(
                2L,
                "Modern Desk Chair",
                "Ergonomic chair",
                "249.00",
                ProductCategory.HOME
        );

        when(productRepository.findByActiveTrue())
                .thenReturn(List.of(headphones, chair));

        List<Product> products = productService.getActiveProducts();

        assertEquals(2, products.size());

        assertEquals(1L, products.get(0).getId());
        assertEquals("Wireless Headphones", products.get(0).getName());
        assertEquals(
                0,
                new BigDecimal("89.99")
                        .compareTo(products.get(0).getPrice())
        );
        assertEquals(
                ProductCategory.TECHNOLOGY,
                products.get(0).getCategory()
        );

        assertEquals(2L, products.get(1).getId());
        assertEquals("Modern Desk Chair", products.get(1).getName());

        verify(productRepository).findByActiveTrue();
    }

    @Test
    void shouldReturnEmptyListWhenNoActiveProductsExist() {

        when(productRepository.findByActiveTrue())
                .thenReturn(List.of());

        List<Product> products = productService.getActiveProducts();

        assertTrue(products.isEmpty());

        verify(productRepository).findByActiveTrue();
    }

    private ProductEntity createProductEntity(
            Long id,
            String name,
            String description,
            String price,
            ProductCategory category) {

        ProductEntity entity = mock(ProductEntity.class);

        when(entity.getId()).thenReturn(id);
        when(entity.getName()).thenReturn(name);
        when(entity.getDescription()).thenReturn(description);
        when(entity.getPrice()).thenReturn(new BigDecimal(price));
        when(entity.getCategory()).thenReturn(category);
        when(entity.getImageUrl()).thenReturn("/images/product.jpg");
        when(entity.isActive()).thenReturn(true);

        return entity;
    }
}
