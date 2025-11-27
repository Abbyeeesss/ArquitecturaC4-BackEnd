
package com.tuempresa.consultas.integration.ant;

import com.tuempresa.consultas.dto.LicenciaDTO;
import com.tuempresa.consultas.exceptions.NotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ANTIntegrationService {

    private final ANTHttpClient httpClient;
    private final HTMLParser htmlParser;

    public ANTIntegrationService(ANTHttpClient httpClient, HTMLParser htmlParser) {
        this.httpClient = httpClient;
        this.htmlParser = htmlParser;
    }

    public LicenciaDTO obtenerLicencia(String cedula) {
        String html = httpClient.obtenerHtmlLicencia(cedula);

        if (html == null || html.isBlank()) {
            throw new NotFoundException("No se obtuvo respuesta de la ANT para la cédula indicada.");
        }

        return htmlParser.parseLicencia(cedula, html);
    }
}
