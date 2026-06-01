package br.com.nogueiranogueira.validatorservice.controller;

import br.com.nogueiranogueira.validatorcore.dto.ValidacaoRequest;
import br.com.nogueiranogueira.validatorcore.dto.ValidacaoResponse;
import br.com.nogueiranogueira.validatorcore.service.ValidadorDocumentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/validacao")
@Tag(name = "Validação de Documentos", description = "Endpoints para validação de documentos")
public class ValidacaoDocumentoController {

    private final ValidadorDocumentoService validadorDocumentoService;

    public ValidacaoDocumentoController(ValidadorDocumentoService validadorDocumentoService) {
        this.validadorDocumentoService = validadorDocumentoService;
    }

    /**
     * Valida um documento.
     * 
     * @param request Requisição contendo tipo e número do documento
     * @return Resposta com resultado da validação
     */
    @PostMapping("/documento")
    @Operation(
        summary = "Validar Documento",
        description = "Valida um documento de acordo com o tipo especificado (CPF, CNPJ, SSN)"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Validação realizada com sucesso",
            content = @Content(schema = @Schema(implementation = ValidacaoResponse.class))
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Requisição inválida (tipo não suportado ou campos faltando)"
        )
    })
    public ResponseEntity<ValidacaoResponse> validarDocumento(
            @RequestBody ValidacaoRequest request) {
        try {
            ValidacaoResponse response = validadorDocumentoService.validar(request);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Valida um documento usando parâmetros query.
     * Alternativa para casos que não suportam body em requests.
     * 
     * @param tipo Tipo de documento (CPF, CNPJ, SSN)
     * @param numero Número do documento
     * @return Resposta com resultado da validação
     */
    @GetMapping("/documento")
    @Operation(
        summary = "Validar Documento (Query Params)",
        description = "Valida um documento usando parâmetros na URL"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Validação realizada com sucesso"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Parâmetros inválidos"
        )
    })
    public ResponseEntity<ValidacaoResponse> validarDocumentoQuery(
            @RequestParam String tipo,
            @RequestParam String numero) {
        try {
            ValidacaoRequest request = new ValidacaoRequest(tipo, numero);
            ValidacaoResponse response = validadorDocumentoService.validar(request);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Retorna informações sobre o serviço.
     * 
     * @return Informações de status do serviço
     */
    @GetMapping("/status")
    @Operation(summary = "Status do Serviço")
    public ResponseEntity<ServiceInfo> obterStatus() {
        return ResponseEntity.ok(new ServiceInfo(
            "Validator Service",
            "1.0.0",
            "Serviço de Validação de Documentos - SOA",
            new String[]{"CPF", "CNPJ", "SSN"}
        ));
    }

    public record ServiceInfo(
        String nome,
        String versao,
        String descricao,
        String[] tiposDocumentoSuportados
    ) {}

}
