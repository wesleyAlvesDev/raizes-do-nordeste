package br.com.raizer_do_nordeste.api.port;

import br.com.raizer_do_nordeste.application.dto.order.CreateOrderRequest;
import br.com.raizer_do_nordeste.application.dto.order.OrderResponse;
import br.com.raizer_do_nordeste.domain.enums.RequestChannel;
import br.com.raizer_do_nordeste.domain.enums.OrderStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Pedidos", description = "Endpoints de Pedidos")
@RequestMapping("/pedidos")
public interface OrderAPI {

    @PostMapping
    @Operation(summary = "Criar pedido")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Sucesso"),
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
    ResponseEntity<OrderResponse> create(@RequestBody @Valid CreateOrderRequest request);

    @GetMapping
    @Operation(summary = "Listar pedidos (filtro por canal)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sucesso"),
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
    ResponseEntity<List<OrderResponse>> findAll(@RequestParam(required = false) RequestChannel requestChannel);

    @GetMapping("/{id}")
    @Operation(summary = "Buscar pedido por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sucesso"),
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
    ResponseEntity<OrderResponse> findById(@PathVariable Long id);

    @PatchMapping("/{id}/status")
    @Operation(summary = "Atualizar status do pedido")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Sucesso"),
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
    ResponseEntity<Void> updateStatus(@PathVariable Long id, @RequestParam OrderStatus status);
}
