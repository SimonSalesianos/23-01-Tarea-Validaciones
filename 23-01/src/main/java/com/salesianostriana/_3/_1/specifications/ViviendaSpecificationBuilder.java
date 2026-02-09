package com.salesianostriana._3._1.specifications;

import com.usuari.salenostria.models.EstadoVivienda;
import com.usuari.salenostria.models.TipoVivienda;
import com.usuari.salenostria.models.Vivienda;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class ViviendaSpecificationBuilder {

    public static Specification<Vivienda> build(
            String ciudad, String provincia, Integer precioMin, Integer precioMax,
            Integer metrosMin, Integer metrosMax, Integer habitacionesMin, Integer banosMin,
            String tipo, String estado, Boolean ascensor, Boolean terraza, Boolean garaje,
            Boolean soloDisponibles) {

        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (ciudad != null && !ciudad.isBlank()) {
                predicates.add(criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("ciudad")),
                        "%" + ciudad.toLowerCase() + "%"));
            }

            if (provincia != null && !provincia.isBlank()) {
                predicates.add(criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("provincia")),
                        provincia.toLowerCase()));
            }

            if (precioMin != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("precio"), precioMin));
            }
            if (precioMax != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("precio"), precioMax));
            }

            if (metrosMin != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("metrosCuadrados"), metrosMin));
            }
            if (metrosMax != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(
                        root.get("metrosCuadrados"), metrosMax));
            }

            if (habitacionesMin != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("habitaciones"), habitacionesMin));
            }
            if (banosMin != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(
                        root.get("banos"), banosMin));
            }

            if (tipo != null && !tipo.isBlank()) {
                predicates.add(criteriaBuilder.equal(root.get("tipo"),
                        TipoVivienda.valueOf(tipo.toUpperCase())));
            }

            if (estado != null && !estado.isBlank()) {
                predicates.add(criteriaBuilder.equal(root.get("estado"),
                        EstadoVivienda.valueOf(estado.toUpperCase())));
            }

            if (ascensor != null) {
                predicates.add(criteriaBuilder.equal(root.get("ascensor"), ascensor));
            }
            if (terraza != null) {
                predicates.add(criteriaBuilder.equal(root.get("terraza"), terraza));
            }
            if (garaje != null) {
                predicates.add(criteriaBuilder.equal(root.get("garaje"), garaje));
            }

            if (Boolean.TRUE.equals(soloDisponibles)) {
                predicates.add(criteriaBuilder.isTrue(root.get("disponible")));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
