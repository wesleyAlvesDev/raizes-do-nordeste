package br.com.raizer_do_nordeste.api.port;

import br.com.raizer_do_nordeste.application.dto.unit.RegisterUnitInput;
import br.com.raizer_do_nordeste.application.dto.unit.UnitOutput;
import br.com.raizer_do_nordeste.application.dto.unit.UpdateUnitInput;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Unidades", description = "Endpoints de unidades")
@RequestMapping("/unidades")
public interface UnitAPI {

    @Operation(summary = "Listar unidades da rede com paginação")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de unidades retornada com sucesso")
    })
    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE')")
    ResponseEntity<Page<UnitOutput>> findAll(Pageable pageable);


    @Operation(summary = "Buscar unidade por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Unidade encontrada"),
            @ApiResponse(responseCode = "404", description = "Unidade não encontrada",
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
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE')")
    ResponseEntity<UnitOutput> findById(@PathVariable(value = "id") Long id);


    @Operation(summary = "Cadastrar nova unidade da rede")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Unidade criada com sucesso"),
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
                    ))
    })
    @PostMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE')")
    ResponseEntity<UnitOutput> create(@RequestBody RegisterUnitInput input);


    @Operation(summary = "Atualizar dados de uma unidade existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Unidade atualizada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Unidade não encontrada",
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
                    ))
    })
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE')")
    ResponseEntity<UnitOutput> update(@PathVariable(value = "id") Long id, @RequestBody UpdateUnitInput input);


    @Operation(summary = "Remover unidade da rede")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Unidade removida com sucesso"),
            @ApiResponse(responseCode = "404", description = "Unidade não encontrada",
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
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_GERENTE')")
    ResponseEntity<Void> delete(@PathVariable(value = "id") Long id);
}
