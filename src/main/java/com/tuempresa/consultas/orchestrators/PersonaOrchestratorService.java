package com.tuempresa.consultas.orchestrators;

import com.tuempresa.consultas.dto.PersonaDTO;
import com.tuempresa.consultas.integration.sri.SRIIntegrationService;
import org.springframework.stereotype.Service;

@Service
public class PersonaOrchestratorService {

    private final SRIIntegrationService sriIntegrationService;

    public PersonaOrchestratorService(SRIIntegrationService sriIntegrationService) {
        this.sriIntegrationService = sriIntegrationService;
    }

    public PersonaDTO consultarPersonaNatural(String identificacion) {
        return sriIntegrationService.obtenerPersonaNatural(identificacion);
    }
}
