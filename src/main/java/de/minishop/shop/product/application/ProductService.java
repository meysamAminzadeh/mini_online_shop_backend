
package de.minishop.shop.product.application;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import de.minishop.shop.product.domain.Product;
import de.minishop.shop.product.infrastructure.ProductEntity;
import de.minishop.shop.product.infrastructure.ProductRepository;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getActiveProducts() {

        return productRepository.findByActiveTrue()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    public Optional<Product> getActiveProductById(Long id) {

        return productRepository.findById(id)
                .filter(ProductEntity::isActive)
                .map(this::toDomain);
    }
    
    private Product toDomain(ProductEntity entity) {

        return new Product(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getPrice(),
                entity.getCategory(),
                entity.getImageUrl(),
                entity.isActive()
        );
    }
}
