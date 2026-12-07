package com.packt.Cardatabase;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;

import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.TestConfiguration;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.packt.Cardatabase.domain.Owner;
import com.packt.Cardatabase.domain.OwnerRepository;

@DataJpaTest
class OwnerRepositoryTest {

    @Autowired
    private OwnerRepository repository;

    // Provides PasswordEncoder for the JPA test context
    @TestConfiguration
    static class TestSecurityConfiguration {

        @Bean
        PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }
    }

    // Test 1: Save an owner
    @Test
    void saveOwner() {

        repository.save(new Owner("Lucy", "Smith"));

        assertThat(
                repository.findByFirstname("Lucy").isPresent()
        ).isTrue();
    }

    // Test 2: Delete all owners
    @Test
    void deleteOwners() {

        repository.save(new Owner("Lisa", "Morrison"));

        repository.deleteAll();

        assertThat(repository.count()).isEqualTo(0);
    }
}