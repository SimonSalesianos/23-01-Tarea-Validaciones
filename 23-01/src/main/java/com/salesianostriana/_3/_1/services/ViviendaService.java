package com.salesianostriana._3._1.services;

import com.usuari.salenostria.dtos.ViviendaResponse;
import com.usuari.salenostria.models.EstadoVivienda;
import com.usuari.salenostria.models.TipoVivienda;
import com.usuari.salenostria.models.Vivienda;
import com.usuari.salenostria.repository.ViviendaRepository;
import com.usuari.salenostria.specifications.ViviendaSpecificationBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class ViviendaService {

    @Autowired
    private ViviendaRepository repository;

    public Page<ViviendaResponse> findAll(
            String ciudad, String provincia, Integer precioMin, Integer precioMax,
            Integer metrosMin, Integer metrosMax, Integer habitacionesMin, Integer banosMin,
            String tipo, String estado, Boolean ascensor, Boolean terraza, Boolean garaje,
            Boolean soloDisponibles, Pageable pageable) {

        validateRanges(precioMin, precioMax, "precio");
        validateRanges(metrosMin, metrosMax, "metrosCuadrados");

        Specification<Vivienda> spec = ViviendaSpecificationBuilder.build(
                ciudad, provincia, precioMin, precioMax, metrosMin, metrosMax,
                habitacionesMin, banosMin, tipo, estado, ascensor, terraza,
                garaje, soloDisponibles);

        Page<Vivienda> page = repository.findAll(spec, pageable);
        return page.map(this::toResponse);
    }

    private void validateRanges(Integer min, Integer max, String field) {
        if (min != null && max != null && min > max) {
            throw new IllegalArgumentException(field + "Min > " + field + "Max");
        }
    }

    private ViviendaResponse toResponse(Vivienda v) {
        return new ViviendaResponse(
                v.getId(), v.getTitulo(), v.getCiudad(), v.getProvincia(),
                v.getPrecio(), v.getMetrosCuadrados(), v.getHabitaciones(),
                v.getBanos(), v.getTipo(), v.getEstado(), v.getDisponible(),
                v.getFechaPublicacion()
        );
    }
}