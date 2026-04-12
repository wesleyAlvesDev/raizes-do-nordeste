package br.com.raizer_do_nordeste.api.port;

import br.com.raizer_do_nordeste.application.dto.auth.AuthOutput;
import br.com.raizer_do_nordeste.application.dto.auth.LoginInput;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Tag(name = "Autenticação", description = "Endpoints de autenticação")
@RequestMapping("/auth")
public interface AuthAPI {

    @Operation(summary = "Autenticar usuário e gerar token JWT")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Autenticação realizada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados de login inválidos",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Erro",
                                    value = """
                                {
                                    "message": "Credenciais inválidas",
                                    "status": 400,
                                    "path": "/auth/login",
                                    "timestamp": "2026-04-12T15:57:02.712059Z"
                                }
                                """
                            )
                    )),
    })
    @PostMapping("/login")
    ResponseEntity<AuthOutput> login(@RequestBody LoginInput input);
}

