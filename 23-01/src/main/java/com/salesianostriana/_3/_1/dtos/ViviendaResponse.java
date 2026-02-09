package com.salesianostriana._3._1.dtos;


import com.usuari.salenostria.models.TipoVivienda;
import com.usuari.salenostria.models.EstadoVivienda;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class ViviendaResponse {
    private Long id;
    private String titulo;
    private String ciudad;
    private String provincia;
    private Integer precio;
    private Integer metrosCuadrados;
    private Integer habitaciones;
    private Integer banos;
    private TipoVivienda tipo;
    private EstadoVivienda estado;
    private Boolean disponible;
    private LocalDate fechaPublicacion;
}
