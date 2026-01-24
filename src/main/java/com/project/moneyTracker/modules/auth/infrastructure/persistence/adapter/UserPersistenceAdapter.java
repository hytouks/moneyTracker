package com.project.moneyTracker.modules.auth.infrastructure.persistence.adapter;

import com.project.moneyTracker.modules.auth.domain.model.User;
import com.project.moneyTracker.modules.auth.domain.repository.UserRepository;
import com.project.moneyTracker.modules.auth.infrastructure.persistence.entity.UserEntity;
import com.project.moneyTracker.modules.auth.infrastructure.persistence.repository.SpringDataUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor // Inyección por constructor (sustituye al @Autowired manual)
public class UserPersistenceAdapter implements UserRepository {

    private final SpringDataUserRepository springDataRepository;

    @Override
    public User save(User user) {
        UserEntity entity = new UserEntity();
        entity.setFullName(user.getFullName());
        entity.setEmail(user.getEmail());
        entity.setPassword(user.getPassword());
        entity.setMainCurrency(user.getMainCurrency());

        UserEntity savedEntity = springDataRepository.save(entity);

        return User.builder()
                .id(savedEntity.getId())
                .fullName(savedEntity.getFullName())
                .email(savedEntity.getEmail())
                .password(savedEntity.getPassword())
                .mainCurrency(savedEntity.getMainCurrency())
                .build();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return springDataRepository.findByEmail(email)
                .map(entity -> User.builder()
                        .id(entity.getId())
                        .email(entity.getEmail())
                        .password(entity.getPassword())
                        .build());
    }

    @Override
    public boolean existsByEmail(String email) {
        return springDataRepository.existsByEmail(email);
    }
}
