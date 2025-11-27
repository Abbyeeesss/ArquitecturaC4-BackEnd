
package com.tuempresa.consultas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonaDTO {

    private String ruc;
    private String nombreCompleto;
    private String tipoContribuyente;
    private String estadoContribuyente;
}
