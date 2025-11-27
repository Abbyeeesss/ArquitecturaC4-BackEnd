
package com.tuempresa.consultas.orchestrators;

import com.tuempresa.consultas.cache.LicenciaCacheManager;
import com.tuempresa.consultas.dto.LicenciaDTO;
import com.tuempresa.consultas.exceptions.NotFoundException;
import com.tuempresa.consultas.integration.ant.ANTIntegrationService;
import com.tuempresa.consultas.integration.ant.ResiliencyManager;
import org.springframework.stereotype.Service;

@Service
public class LicenciaOrchestratorService {

    private final LicenciaCacheManager cacheManager;
    private final ANTIntegrationService antIntegrationService;
    private final ResiliencyManager resiliencyManager;

    public LicenciaOrchestratorService(LicenciaCacheManager cacheManager,
                                       ANTIntegrationService antIntegrationService,
                                       ResiliencyManager resiliencyManager) {
        this.cacheManager = cacheManager;
        this.antIntegrationService = antIntegrationService;
        this.resiliencyManager = resiliencyManager;
    }

    public LicenciaDTO consultarLicencia(String cedula) {
        //  Intentar desde caché
        return cacheManager.getLicencia(cedula)
                .orElseGet(() -> consultarANTyCachear(cedula));
    }

    private LicenciaDTO consultarANTyCachear(String cedula) {
        try {
            LicenciaDTO licencia = resiliencyManager.ejecutar(() -> antIntegrationService.obtenerLicencia(cedula));
            cacheManager.putLicencia(cedula, licencia);
            return licencia;
        } catch (Exception e) {

            return cacheManager.getLicencia(cedula)
                    .orElseThrow(() -> new NotFoundException("No fue posible obtener información de licencia desde la ANT ni desde caché."));
        }
    }
}
