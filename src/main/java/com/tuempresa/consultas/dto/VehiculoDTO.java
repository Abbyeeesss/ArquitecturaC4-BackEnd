
package com.tuempresa.consultas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehiculoDTO {

    private String placa;
    private String marca;
    private String modelo;
    private String anioModelo;
}
