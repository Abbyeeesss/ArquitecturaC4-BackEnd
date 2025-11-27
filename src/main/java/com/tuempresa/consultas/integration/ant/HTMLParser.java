
package com.tuempresa.consultas.integration.ant;

import com.tuempresa.consultas.dto.LicenciaDTO;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class HTMLParser {

    public LicenciaDTO parseLicencia(String cedula, String html) {
        try {
            Document doc = Jsoup.parse(html);


            Element puntosElement = doc.selectFirst("table tr td.puntos"); // selector ficticio

            if (puntosElement == null) {
                throw new RuntimeException("No se pudo encontrar la información de puntos en el HTML de la ANT.");
            }

            int puntos = Integer.parseInt(puntosElement.text().trim());

            return LicenciaDTO.builder()
                    .cedula(cedula)
                    .puntos(puntos)
                    .estado("OK")
                    .fechaConsulta(LocalDateTime.now())
                    .build();
        } catch (Exception e) {
            throw new RuntimeException("Error parseando HTML de la ANT", e);
        }
    }
}
