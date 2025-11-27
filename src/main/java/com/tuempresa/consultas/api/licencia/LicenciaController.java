
package com.tuempresa.consultas.api.licencia;

import com.tuempresa.consultas.dto.LicenciaDTO;
import com.tuempresa.consultas.orchestrators.LicenciaOrchestratorService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/api/licencia")
@CrossOrigin
public class LicenciaController {

    private final LicenciaOrchestratorService orchestratorService;

    public LicenciaController(LicenciaOrchestratorService orchestratorService) {
        this.orchestratorService = orchestratorService;
    }

    @PostMapping("/consulta")
    public ResponseEntity<LicenciaDTO> consultar(@RequestParam @NotBlank String cedula) {
        LicenciaDTO licencia = orchestratorService.consultarLicencia(cedula);
        return ResponseEntity.ok(licencia);
    }
}
