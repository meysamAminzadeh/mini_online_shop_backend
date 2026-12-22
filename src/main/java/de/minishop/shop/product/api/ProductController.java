
package de.minishop.shop.product.api;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;

import de.minishop.shop.product.application.ProductService;

@CrossOrigin(
	    origins = "https://localhost:8080"
	)
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponse> getActiveProducts() {

        return productService.getActiveProducts()
                .stream()
                .map(ProductResponse::from)
                .toList();
    }
    
    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable("id") Long id) {

        return productService.getActiveProductById(id)
                .map(ProductResponse::from)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found with id: " + id
                ));
    }
}
