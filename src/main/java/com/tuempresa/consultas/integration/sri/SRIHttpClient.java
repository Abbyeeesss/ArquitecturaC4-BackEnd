
package com.tuempresa.consultas.integration.sri;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class SRIHttpClient {

    private static final String BASE_URL = "https://srienlinea.sri.gob.ec/sri-catastro-sujeto-servicio-internet/rest";
    private static final String VEHICULO_URL = "https://srienlinea.sri.gob.ec/sri-matriculacion-vehicular-recaudacion-servicio-internet/rest";

    private final RestTemplate restTemplate;

    public SRIHttpClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String existeContribuyente(String ruc) {
        String url = BASE_URL + "/ConsolidadoContribuyente/existePorNumeroRuc?numeroRuc=" + ruc;
        return restTemplate.getForObject(url, String.class);
    }

    public String obtenerPersona(String ruc) {
        String url = BASE_URL + "/ConsolidadoContribuyente/obtenerPorNumerosRuc?ruc=" + ruc;
        return restTemplate.getForObject(url, String.class);
    }

    public String obtenerVehiculo(String placa) {
        String url = VEHICULO_URL + "/BaseVehiculo/obtenerPorNumeroPlacaOPorNumeroCampvOPorNumeroCpn?numeroPlacaCampvCpn=" + placa;
        return restTemplate.getForObject(url, String.class);
    }
}
