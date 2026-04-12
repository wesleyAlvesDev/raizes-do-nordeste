package br.com.raizer_do_nordeste.infrastructure.config;

import br.com.raizer_do_nordeste.domain.model.Role;
import br.com.raizer_do_nordeste.domain.model.User;
import br.com.raizer_do_nordeste.domain.repository.RoleRepository;
import br.com.raizer_do_nordeste.domain.repository.UserRepository;
import br.com.raizer_do_nordeste.infrastructure.persistence.entity.RoleEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataInitializerConfig {

    @Value("${app.bootstrap.admin.email}")
    private String email;

    @Value("${app.bootstrap.admin.password}")
    private String password;

    @Value("${app.bootstrap.admin.role}")
    private String roleName;

    @Value("${app.bootstrap.roles}")
    private String rolesConfig;

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            createRoles();
            createAdminUser();
        };
    }

    @Transactional
    protected void createRoles() {

        if (rolesConfig == null || rolesConfig.isBlank()) return;

        List<String> roles = Arrays.stream(rolesConfig.split(","))
                .map(String::trim)
                .filter(r -> !r.isEmpty())
                .toList();

        for (String roleName : roles) {

            if (roleRepository.findByName(roleName).isPresent()) continue;

            try {
                RoleEntity role = new RoleEntity();
                role.setName(roleName);
                roleRepository.save(role);

            } catch (DataIntegrityViolationException ignored) {

            }
        }
    }


    @Transactional
    protected void createAdminUser() {

        if (email == null || password == null) {
            return;
        }

        if (userRepository.findByEmail(email).isPresent()) {
            return;
        }

        User user = new User();
        user.setName("Admin");
        user.setEmail(email);
        user.setCpf("00000000000");
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setActive(true);

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("Role ADMIN não encontrada"));

        user.setRoles(Set.of(role));

        userRepository.save(user);
    };

}
