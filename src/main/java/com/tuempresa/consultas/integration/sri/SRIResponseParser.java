package com.tuempresa.consultas.integration.sri;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tuempresa.consultas.dto.PersonaDTO;
import com.tuempresa.consultas.dto.VehiculoDTO;
import org.springframework.stereotype.Component;

@Component
public class SRIResponseParser {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public PersonaDTO parsePersona(String json) {
        try {
            JsonNode array = objectMapper.readTree(json);

            if (!array.isArray() || array.isEmpty()) {
                throw new RuntimeException("Respuesta de persona vacía o inválida");
            }

            JsonNode root = array.get(0);

            return PersonaDTO.builder()
                    .ruc(root.path("numeroRuc").asText(null))
                    .nombreCompleto(root.path("razonSocial").asText(null))
                    .tipoContribuyente(root.path("tipoContribuyente").asText(null))
                    .estadoContribuyente(root.path("estadoContribuyenteRuc").asText(null))
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Error parseando respuesta de persona SRI", e);
        }
    }

    public VehiculoDTO parseVehiculo(String json) {
        try {
            JsonNode root = objectMapper.readTree(json);

            return VehiculoDTO.builder()
                    .placa(root.path("numeroPlaca").asText(null))
                    .marca(root.path("descripcionMarca").asText(null))
                    .modelo(root.path("descripcionModelo").asText(null))
                    .anioModelo(root.path("anioAuto").asText(null))
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Error parseando respuesta de vehículo SRI", e);
        }
    }
}
