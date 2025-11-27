
package com.tuempresa.consultas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LicenciaDTO {

    private String cedula;
    private Integer puntos;
    private String estado;
    private LocalDateTime fechaConsulta;
}
