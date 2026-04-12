package br.com.raizer_do_nordeste.infrastructure.persistence.repository.impl;

import br.com.raizer_do_nordeste.domain.model.User;
import br.com.raizer_do_nordeste.domain.repository.UserRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.UserEntity;
import br.com.raizer_do_nordeste.infrastructure.persistence.mapper.UserEntityMapper;
import br.com.raizer_do_nordeste.infrastructure.persistence.repository.jpa.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserEntityMapper userEntityMapper;
    private final UserJpaRepository userJpaRepository;

    @Override
    public Page<User> findAll(Pageable pageable) {
        return userJpaRepository.findAll(pageable).map(userEntityMapper::toDomain);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userJpaRepository.findById(id).map(userEntityMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email).map(userEntityMapper::toDomain);
    }

    @Override
    public boolean existsById(Long id) {
        return userJpaRepository.existsById(id);
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = userJpaRepository.save(userEntityMapper.toEntity(user));
        return userEntityMapper.toDomain(userEntity);
    }

    @Override
    public void deleteById(Long id) {
        userJpaRepository.deleteById(id);
    }
}
