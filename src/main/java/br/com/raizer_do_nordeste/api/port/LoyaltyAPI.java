package br.com.raizer_do_nordeste.api.port;

import br.com.raizer_do_nordeste.infrastructure.persistence.entity.LoyaltyTransactionEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Fidelidade", description = "Endpoints de Fidelidade")
@RequestMapping("/fidelidade")
public interface LoyaltyAPI {

    @GetMapping("/{clientId}/saldo")
    @Operation(summary = "Consultar saldo de pontos do cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Saldo retornado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado"),
            @ApiResponse(responseCode = "401", description = "Não autenticado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Erro",
                                    value = """
                                {
                                    "message": "Não autenticado",
                                    "status": 401,
                                    "path": "path",
                                    "timestamp": "2026-04-12T15:57:02.712059Z"
                                }
                                """
                            )
                    )),
            @ApiResponse(responseCode = "403", description = "Não autorizado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Erro",
                                    value = """
                                {
                                    "message": "Acesso Negado",
                                    "status": 403,
                                    "path": "path",
                                    "timestamp": "2026-04-12T15:57:02.712059Z"
                                }
                                """
                            )
                    ))
    })
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE', 'ROLE_CLIENTE')")
    ResponseEntity<Integer> saldo(@PathVariable Long clientId);


    @GetMapping("/{clientId}/historico")
    @Operation(summary = "Consultar histórico de transações de pontos do cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Histórico retornado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado"),
            @ApiResponse(responseCode = "401", description = "Não autenticado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Erro",
                                    value = """
                                {
                                    "message": "Não autenticado",
                                    "status": 401,
                                    "path": "path",
                                    "timestamp": "2026-04-12T15:57:02.712059Z"
                                }
                                """
                            )
                    )),
            @ApiResponse(responseCode = "403", description = "Não autorizado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Erro",
                                    value = """
                                {
                                    "message": "Acesso Negado",
                                    "status": 403,
                                    "path": "path",
                                    "timestamp": "2026-04-12T15:57:02.712059Z"
                                }
                                """
                            )
                    ))
    })
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE', 'ROLE_CLIENTE')")
    ResponseEntity<List<LoyaltyTransactionEntity>> historico(@PathVariable Long clientId);


    @PostMapping("/{clientId}/earn")
    @Operation(summary = "Adicionar pontos ao cliente (acúmulo de fidelidade)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pontos adicionados com sucesso"),
            @ApiResponse(responseCode = "400", description = "Quantidade de pontos inválida"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado"),
            @ApiResponse(responseCode = "401", description = "Não autenticado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Erro",
                                    value = """
                                {
                                    "message": "Não autenticado",
                                    "status": 401,
                                    "path": "path",
                                    "timestamp": "2026-04-12T15:57:02.712059Z"
                                }
                                """
                            )
                    )),
            @ApiResponse(responseCode = "403", description = "Não autorizado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Erro",
                                    value = """
                                {
                                    "message": "Acesso Negado",
                                    "status": 403,
                                    "path": "path",
                                    "timestamp": "2026-04-12T15:57:02.712059Z"
                                }
                                """
                            )
                    ))
    })
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE')")
    ResponseEntity<Void> earn(@PathVariable Long clientId, @RequestParam Integer points);


    @PostMapping("/{clientId}/redeem")
    @Operation(summary = "Resgatar pontos do cliente (consumo de fidelidade)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pontos resgatados com sucesso"),
            @ApiResponse(responseCode = "400", description = "Saldo insuficiente"),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Erro",
                                    value = """
                                {
                                    "message": "Mensagem",
                                    "status": 404,
                                    "path": "path",
                                    "timestamp": "2026-04-12T15:57:02.712059Z"
                                }
                                """
                            )
                    )),
            @ApiResponse(responseCode = "401", description = "Não autenticado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Erro",
                                    value = """
                                {
                                    "message": "Não autenticado",
                                    "status": 401,
                                    "path": "path",
                                    "timestamp": "2026-04-12T15:57:02.712059Z"
                                }
                                """
                            )
                    )),
            @ApiResponse(responseCode = "403", description = "Não autorizado",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Erro",
                                    value = """
                                {
                                    "message": "Acesso Negado",
                                    "status": 403,
                                    "path": "path",
                                    "timestamp": "2026-04-12T15:57:02.712059Z"
                                }
                                """
                            )
                    ))
    })
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE', 'ROLE_CLIENTE')")
    ResponseEntity<Void> redeem(@PathVariable Long clientId, @RequestParam Integer points);
}
