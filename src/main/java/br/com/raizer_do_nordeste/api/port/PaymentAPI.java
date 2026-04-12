package br.com.raizer_do_nordeste.api.port;

import br.com.raizer_do_nordeste.application.dto.payment.PaymentMethodRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Tag(name = "Pagementos", description = "Endpoints de Pagementos")
@RequestMapping("/pagamentos")
public interface PaymentAPI {

    @PostMapping("/{orderId}")
    @Operation(summary = "Iniciar pagamento do pedido informando a forma de pagamento")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pagamento iniciado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Forma de pagamento inválida"),
            @ApiResponse(responseCode = "404", description = "Pedido não encontrado",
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
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE', 'ROLE_CLIENTE', 'ROLE_ATENDENTE')")
    ResponseEntity<String> pay(@PathVariable Long orderId, @RequestBody PaymentMethodRequest method);


    @PostMapping("/{orderId}/confirm")
    @Operation(summary = "Confirmar pagamento e atualizar status do pedido")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pagamento confirmado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Pagamento não pode ser confirmado"),
            @ApiResponse(responseCode = "404", description = "Pedido não encontrado",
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
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE', 'ROLE_CLIENTE', 'ROLE_ATENDENTE')")
    ResponseEntity<String> confirm(@PathVariable Long orderId);
}
