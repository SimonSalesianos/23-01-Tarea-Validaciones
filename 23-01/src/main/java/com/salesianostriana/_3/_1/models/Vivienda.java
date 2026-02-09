package com.salesianostriana._3._1.models;

package com.usuari.salenostria.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "viviendas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vivienda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 120)
    private String titulo;

    @Size(max = 2000)
    private String descripcion;

    @NotBlank
    @Size(max = 80)
    private String ciudad;

    @NotBlank
    @Size(max = 80)
    private String provincia;

    @Min(0)
    private Integer precio;

    @Min(1)
    private Integer metrosCuadrados;

    @Min(0)
    private Integer habitaciones;

    @Min(0)
    private Integer banos;

    @Enumerated(EnumType.STRING)
    private TipoVivienda tipo;

    @Enumerated(EnumType.STRING)
    private EstadoVivienda estado;

    private Boolean ascensor;
    private Boolean terraza;
    private Boolean garaje;
    private Boolean disponible;

    private LocalDate fechaPublicacion;
}
