package br.com.raizer_do_nordeste.api.resources;

import br.com.raizer_do_nordeste.api.port.AuthAPI;
import br.com.raizer_do_nordeste.application.dto.auth.AuthOutput;
import br.com.raizer_do_nordeste.application.dto.auth.LoginInput;
import br.com.raizer_do_nordeste.application.usecase.AuthenticateUserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController implements AuthAPI {

    private final AuthenticateUserUseCase authUseCase;

    @Override
    public ResponseEntity<AuthOutput> login(@RequestBody LoginInput input) {
        return ResponseEntity.ok(authUseCase.execute(input));
    }
}
