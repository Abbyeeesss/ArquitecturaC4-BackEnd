
package com.tuempresa.consultas.integration.ant;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ANTHttpClient {

    private static final String BASE_URL =
            "https://consultaweb.ant.gob.ec/PortalWEB/paginas/clientes/clp_grid_citaciones.jsp";

    private final RestTemplate restTemplate;

    public ANTHttpClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String obtenerHtmlLicencia(String cedula) {
        String url = BASE_URL +
                "?ps_tipo_identificacion=CED&ps_identificacion=" + cedula;
        return restTemplate.getForObject(url, String.class);
    }
}
