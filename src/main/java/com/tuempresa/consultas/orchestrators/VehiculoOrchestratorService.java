
package com.tuempresa.consultas.orchestrators;

import com.tuempresa.consultas.dto.VehiculoDTO;
import com.tuempresa.consultas.integration.sri.SRIIntegrationService;
import org.springframework.stereotype.Service;

@Service
public class VehiculoOrchestratorService {

    private final SRIIntegrationService sriIntegrationService;

    public VehiculoOrchestratorService(SRIIntegrationService sriIntegrationService) {
        this.sriIntegrationService = sriIntegrationService;
    }

    public VehiculoDTO consultarVehiculo(String placa) {
        return sriIntegrationService.obtenerVehiculo(placa);
    }
}
