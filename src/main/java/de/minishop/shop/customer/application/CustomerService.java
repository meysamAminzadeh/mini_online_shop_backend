
package de.minishop.shop.customer.application;

import de.minishop.shop.customer.domain.Customer;
import de.minishop.shop.customer.infrastructure.CustomerEntity;
import de.minishop.shop.customer.infrastructure.CustomerMapper;
import de.minishop.shop.customer.infrastructure.CustomerRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final BCryptPasswordEncoder passwordEncoder;

    public CustomerService(
            CustomerRepository customerRepository,
            CustomerMapper customerMapper
    ) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public Customer register(
            String firstName,
            String lastName,
            String email,
            String rawPassword
    ) {
        String normalizedEmail = email == null
                ? ""
                : email.trim().toLowerCase();

        if (customerRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException(
                    "An account with this email already exists."
            );
        }

        if (rawPassword == null || rawPassword.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters."
            );
        }

        String passwordHash = passwordEncoder.encode(rawPassword);

        Customer customer = new Customer(
                null,
                firstName,
                lastName,
                normalizedEmail,
                passwordHash,
                Instant.now()
        );

        CustomerEntity savedEntity = customerRepository.save(
                customerMapper.toEntity(customer)
        );

        return customerMapper.toDomain(savedEntity);
    }
}
