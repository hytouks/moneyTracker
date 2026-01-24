package com.project.moneyTracker.auth.persistence;

import com.project.moneyTracker.modules.auth.domain.model.User;
import com.project.moneyTracker.modules.auth.infrastructure.persistence.adapter.UserPersistenceAdapter;
import jakarta.transaction.Transactional;
import liquibase.integration.spring.SpringLiquibase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import javax.sql.DataSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest // Levanta solo lo necesario para JPA
@ActiveProfiles("test") // Usa application-test.properties
@Transactional
class UserPersistenceAdapterTest {

    @Autowired
    private UserPersistenceAdapter userPersistenceAdapter;

    @Test
    void shouldSaveUserSuccessfully() {
        // Given
        User user = User.builder()
                .fullName("Test User")
                .email("test@example.com")
                .password("encoded_pass")
                .mainCurrency("ARS")
                .build();

        // When
        User savedUser = userPersistenceAdapter.save(user);

        // Then
        assertNotNull(savedUser.getId());
        assertEquals("test@example.com", savedUser.getEmail());
    }
}
