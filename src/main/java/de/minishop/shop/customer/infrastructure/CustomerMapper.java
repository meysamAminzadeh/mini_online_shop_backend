
package de.minishop.shop.customer.infrastructure;

import de.minishop.shop.customer.domain.Customer;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class CustomerMapper {

    public Customer toDomain(CustomerEntity entity) {
        return new Customer(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getPasswordHash(),
                entity.getCreatedAt()
        );
    }

    public CustomerEntity toEntity(Customer customer) {
        Instant createdAt = customer.getCreatedAt();

        return new CustomerEntity(
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPasswordHash(),
                createdAt
        );
    }
}
