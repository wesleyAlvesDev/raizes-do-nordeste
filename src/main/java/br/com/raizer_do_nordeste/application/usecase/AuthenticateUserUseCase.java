package br.com.raizer_do_nordeste.application.usecase;

import br.com.raizer_do_nordeste.application.dto.auth.AuthOutput;
import br.com.raizer_do_nordeste.application.dto.auth.LoginInput;

public interface AuthenticateUserUseCase {

    AuthOutput execute(LoginInput input);
}
