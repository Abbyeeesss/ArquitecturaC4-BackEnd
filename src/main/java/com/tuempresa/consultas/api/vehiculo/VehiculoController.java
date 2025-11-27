
package com.tuempresa.consultas.api.vehiculo;

import com.tuempresa.consultas.dto.VehiculoDTO;
import com.tuempresa.consultas.orchestrators.VehiculoOrchestratorService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/api/vehiculo")
@CrossOrigin
public class VehiculoController {

    private final VehiculoOrchestratorService orchestratorService;

    public VehiculoController(VehiculoOrchestratorService orchestratorService) {
        this.orchestratorService = orchestratorService;
    }

    @PostMapping("/consulta")
    public ResponseEntity<VehiculoDTO> consultar(@RequestParam @NotBlank String placa) {
        VehiculoDTO vehiculo = orchestratorService.consultarVehiculo(placa);
        return ResponseEntity.ok(vehiculo);
    }
}
