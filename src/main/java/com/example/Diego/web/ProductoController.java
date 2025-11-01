/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Diego.web;

/**
 *
 * @author diego
 */

import com.example.Diego.domain.Producto;
import com.example.Diego.service.ProductoService;
import com.example.Diego.web.dto.ProductoRequest;
import com.example.Diego.web.dto.ProductoResponse;

import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin // permite usar la UI de Swagger y otros frontends
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }


@GetMapping
public com.example.Diego.web.dto.PageResponse<ProductoResponse> listar(
        @RequestParam(required = false) String q,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id,asc") String sort) {

    String[] s = sort.split(",");
    Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(s[1]), s[0]));

    var pageResult = service.listar(q, pageable).map(this::toResponse);

    return new com.example.Diego.web.dto.PageResponse<>(
            pageResult.getContent(),
            pageResult.getNumber(),
            pageResult.getSize(),
            pageResult.getTotalElements(),
            pageResult.getTotalPages(),
            pageResult.isFirst(),
            pageResult.isLast()
    );
}

    @GetMapping("/{id}")
    public ProductoResponse obtener(@PathVariable Long id) {
        return toResponse(service.obtener(id));
    }

    @PostMapping
    public ResponseEntity<ProductoResponse> crear(@Valid @RequestBody ProductoRequest req) {
        Producto creado = service.crear(req);
        return ResponseEntity
                .created(URI.create("/api/productos/" + creado.getId()))
                .body(toResponse(creado));
    }

    @PutMapping("/{id}")
    public ProductoResponse actualizar(@PathVariable Long id, @Valid @RequestBody ProductoRequest req) {
        return toResponse(service.actualizar(id, req));
    }

    // PATCH parcial (nombre/precio/stock/activo)
    @PatchMapping("/{id}")
    public ProductoResponse patch(@PathVariable Long id, @RequestBody Map<String, Object> cambios) {
        return toResponse(service.patch(id, cambios));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    private ProductoResponse toResponse(Producto p) {
        ProductoResponse r = new ProductoResponse();
        BeanUtils.copyProperties(p, r);
        return r;
    }
}