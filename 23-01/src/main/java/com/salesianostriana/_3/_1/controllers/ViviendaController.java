package com.salesianostriana._3._1.controllers;

import com.usuari.salenostria.dtos.ViviendaResponse;
import com.usuari.salenostria.services.ViviendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ViviendaController {

    @Autowired
    private ViviendaService viviendaService;

    @GetMapping("/viviendas")
    public ResponseEntity<Page<ViviendaResponse>> getViviendas(
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) String provincia,
            @RequestParam(required = false) Integer precioMin,
            @RequestParam(required = false) Integer precioMax,
            @RequestParam(required = false) Integer metrosMin,
            @RequestParam(required = false) Integer metrosMax,
            @RequestParam(required = false) Integer habitacionesMin,
            @RequestParam(required = false) Integer banosMin,
            @RequestParam(required = false) String tipo,  // "PISO", etc.
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) Boolean ascensor,
            @RequestParam(required = false) Boolean terraza,
            @RequestParam(required = false) Boolean garaje,
            @RequestParam(required = false) Boolean soloDisponibles,

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @SortDefault(sort = "fechaPublicacion", direction = Sort.Direction.DESC) Sort sort) {

        if (size > 50) size = 50;

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<ViviendaResponse> result = viviendaService.findAll(
                ciudad, provincia, precioMin, precioMax, metrosMin, metrosMax,
                habitacionesMin, banosMin, tipo, estado, ascensor, terraza,
                garaje, soloDisponibles, pageable);

        return ResponseEntity.ok(result);
    }
}