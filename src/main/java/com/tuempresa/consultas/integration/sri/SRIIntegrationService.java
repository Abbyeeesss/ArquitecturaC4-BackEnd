
package com.tuempresa.consultas.integration.sri;

import com.tuempresa.consultas.dto.PersonaDTO;
import com.tuempresa.consultas.dto.VehiculoDTO;
import com.tuempresa.consultas.exceptions.BusinessException;
import com.tuempresa.consultas.exceptions.NotFoundException;
import org.springframework.stereotype.Service;

@Service
public class SRIIntegrationService {

    private final SRIHttpClient httpClient;
    private final SRIResponseParser responseParser;

    public SRIIntegrationService(SRIHttpClient httpClient, SRIResponseParser responseParser) {
        this.httpClient = httpClient;
        this.responseParser = responseParser;
    }

    public PersonaDTO obtenerPersonaNatural(String ruc) {
        String exists = httpClient.existeContribuyente(ruc);
        if (exists == null || !"true".equalsIgnoreCase(exists.trim())) {
            throw new NotFoundException("El RUC ingresado no es un contribuyente válido en el SRI.");
        }

        String personaJson = httpClient.obtenerPersona(ruc);
        PersonaDTO persona = responseParser.parsePersona(personaJson);

        if (persona.getTipoContribuyente() == null || !persona.getTipoContribuyente().toLowerCase().contains("persona natural")) {
            throw new BusinessException("El contribuyente no es una persona natural.");
        }

        return persona;
    }

    public VehiculoDTO obtenerVehiculo(String placa) {
        String vehiculoJson = httpClient.obtenerVehiculo(placa);
        VehiculoDTO vehiculo = responseParser.parseVehiculo(vehiculoJson);

        if (vehiculo.getPlaca() == null) {
            throw new NotFoundException("No se encontró información del vehículo para la placa indicada.");
        }

        return vehiculo;
    }
}
