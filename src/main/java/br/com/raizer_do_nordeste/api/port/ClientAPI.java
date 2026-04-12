package br.com.raizer_do_nordeste.api.port;

import br.com.raizer_do_nordeste.application.dto.client.ClientView;
import br.com.raizer_do_nordeste.application.dto.client.RegisterClientInput;
import br.com.raizer_do_nordeste.application.dto.client.UpdateClientInput;
import br.com.raizer_do_nordeste.application.dto.client.ClientOutput;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Clientes", description = "Endpoints de Clientes")
@RequestMapping("/clientes")
public interface ClientAPI {

    @Operation(summary = "Listar clientes com paginação")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de clientes retornada com sucesso"),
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
    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE')")
    ResponseEntity<Page<ClientOutput>> findAll(Pageable pageable);


    @Operation(summary = "Buscar cliente por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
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
                    )),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE', 'ROLE_CLIENTE')")
    ResponseEntity<ClientOutput> findById(@PathVariable(value = "id") Long id);


    @Operation(summary = "Cadastrar novo cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Cliente criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "409", description = "Cliente já cadastrado (ex.: email duplicado)")
    })
    @PostMapping
    ResponseEntity<ClientOutput> create(@RequestBody @Valid RegisterClientInput input);


    @Operation(summary = "Atualizar dados do cliente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cliente atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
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
                    )),
            @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE', 'ROLE_CLIENTE')")
    ResponseEntity<ClientOutput> update(@PathVariable(value = "id") Long id, @RequestBody @Valid UpdateClientInput input);


    @Operation(summary = "Remover cliente (exclusão lógica ou física)")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Cliente removido com sucesso"),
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
                    )),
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
                    ))
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE')")
    ResponseEntity<Void> delete(@PathVariable(value = "id") Long id);
}
