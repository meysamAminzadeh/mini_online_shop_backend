
package de.minishop.shop.product.api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void setUp() {

        jdbcTemplate.update("DELETE FROM products");
    }

    @Test
    void shouldReturnEmptyListWhenNoProductsExist() throws Exception {

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void shouldReturnProductsWhenProductsExist() throws Exception {

        jdbcTemplate.update("""
                INSERT INTO products
                (name, description, price, category, image_url, active)
                VALUES (?, ?, ?, ?, ?, ?)
                """,
                "Wireless Headphones",
                "Premium wireless headphones",
                89.99,
                "TECHNOLOGY",
                "/images/headphones.jpg",
                true
        );

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name")
                        .value("Wireless Headphones"))
                .andExpect(jsonPath("$[0].description")
                        .value("Premium wireless headphones"))
                .andExpect(jsonPath("$[0].price")
                        .value(89.99))
                .andExpect(jsonPath("$[0].category")
                        .value("TECHNOLOGY"))
                .andExpect(jsonPath("$[0].imageUrl")
                        .value("/images/headphones.jpg"))
                .andExpect(jsonPath("$[0].active")
                        .value(true));
    }
    
    @Test
    void shouldReturnProductWhenProductExists() throws Exception {

        jdbcTemplate.update("""
                INSERT INTO products
                (name, description, price, category, image_url, active)
                VALUES (?, ?, ?, ?, ?, ?)
                """,
                "Wireless Headphones",
                "Premium wireless headphones",
                89.99,
                "TECHNOLOGY",
                "/images/headphones.jpg",
                true
        );
        
        Long productId = jdbcTemplate.queryForObject(
                "SELECT id FROM products WHERE name = ?",
                Long.class,
                "Wireless Headphones"
        );

        mockMvc.perform(get("/api/products/{id}", productId))
        		.andExpect(status().isOk())
        		.andExpect(jsonPath("$.id").value(productId))
                .andExpect(jsonPath("$.name")
                        .value("Wireless Headphones"))
                .andExpect(jsonPath("$.description")
                        .value("Premium wireless headphones"))
                .andExpect(jsonPath("$.price").value(89.99))
                .andExpect(jsonPath("$.category").value("TECHNOLOGY"))
                .andExpect(jsonPath("$.imageUrl")
                        .value("/images/headphones.jpg"))
                .andExpect(jsonPath("$.active").value(true));
    }
    
    @Test
    void shouldReturnNotFoundWhenProductDoesNotExist() throws Exception {

        mockMvc.perform(get("/api/products/999"))
                .andExpect(status().isNotFound());
    }
    
    @Test
    void shouldReturnNotFoundWhenProductIsInactive() throws Exception {

        jdbcTemplate.update("""
                INSERT INTO products
                (name, description, price, category, image_url, active)
                VALUES (?, ?, ?, ?, ?, ?)
                """,
                "Old Headphones",
                "Discontinued headphones",
                49.99,
                "TECHNOLOGY",
                "/images/old-headphones.jpg",
                false
        );

        Long productId = jdbcTemplate.queryForObject(
                "SELECT id FROM products WHERE name = ?",
                Long.class,
                "Old Headphones"
        );

        mockMvc.perform(get("/api/products/{id}", productId))
                .andExpect(status().isNotFound());
    }
    
    @Test
    void shouldReturnOnlyActiveProducts() throws Exception {

        jdbcTemplate.update("""
                INSERT INTO products
                (name, description, price, category, image_url, active)
                VALUES (?, ?, ?, ?, ?, ?)
                """,
                "Active Headphones",
                "Available headphones",
                89.99,
                "TECHNOLOGY",
                "/images/headphones.jpg",
                true
        );

        jdbcTemplate.update("""
                INSERT INTO products
                (name, description, price, category, image_url, active)
                VALUES (?, ?, ?, ?, ?, ?)
                """,
                "Inactive Headphones",
                "Discontinued headphones",
                49.99,
                "TECHNOLOGY",
                "/images/old-headphones.jpg",
                false
        );

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name")
                        .value("Active Headphones"));
    }
}
