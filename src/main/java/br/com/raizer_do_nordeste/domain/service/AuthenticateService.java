package br.com.raizer_do_nordeste.domain.service;

import br.com.raizer_do_nordeste.application.dto.auth.AuthOutput;
import br.com.raizer_do_nordeste.application.dto.auth.LoginInput;
import br.com.raizer_do_nordeste.application.dto.auth.TokenResult;
import br.com.raizer_do_nordeste.application.usecase.AuthenticateUserUseCase;
import br.com.raizer_do_nordeste.domain.exception.UserNotFoundException;
import br.com.raizer_do_nordeste.domain.model.User;
import br.com.raizer_do_nordeste.domain.repository.UserRepository;
import br.com.raizer_do_nordeste.infrastructure.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticateService implements AuthenticateUserUseCase {
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthOutput execute(LoginInput input) {

        User user = userRepository.findByEmail(input.email())
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado"));

        if (!encoder.matches(input.password(), user.getPasswordHash())) {
            throw new RuntimeException("Credenciais inválidas");
        }

        TokenResult token = jwtService.generateToken(user);

        return new AuthOutput(token.token(), token.expiresIn(), "bearer");
    }
}
