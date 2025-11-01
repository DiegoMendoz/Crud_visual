/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Diego.service;

/**
 *
 * @author diego
 */
import com.example.Diego.domain.Producto;
import com.example.Diego.repository.ProductoRepository;
import com.example.Diego.web.dto.ProductoRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.*;

import java.util.Map;

@Service
@Transactional
public class ProductoService {

    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    public Page<Producto> listar(String q, Pageable pageable) {
        if (q != null && !q.isBlank()) {
            return repo.findByNombreContainingIgnoreCase(q.trim(), pageable);
        }
        return repo.findAll(pageable);
    }

    public Producto obtener(Long id) {
        return repo.findById(id).orElseThrow(() -> new jakarta.persistence.EntityNotFoundException("Producto no encontrado"));
    }

    public Producto crear(ProductoRequest req) {
        Producto p = new Producto();
        aplicar(p, req);
        return repo.save(p);
    }

    public Producto actualizar(Long id, ProductoRequest req) {
        Producto p = obtener(id);
        aplicar(p, req);
        return repo.save(p);
    }

    public Producto patch(Long id, Map<String, Object> cambios) {
        Producto p = obtener(id);
        if (cambios.containsKey("nombre"))   p.setNombre((String) cambios.get("nombre"));
        if (cambios.containsKey("precio"))   p.setPrecio(new java.math.BigDecimal(cambios.get("precio").toString()));
        if (cambios.containsKey("stock"))    p.setStock(Integer.valueOf(cambios.get("stock").toString()));
        if (cambios.containsKey("activo"))   p.setActivo(Boolean.valueOf(cambios.get("activo").toString()));
        return repo.save(p);
    }

    public void eliminar(Long id) {
        repo.delete(obtener(id));
    }

    private void aplicar(Producto p, ProductoRequest req) {
        p.setNombre(req.getNombre());
        p.setPrecio(req.getPrecio());
        p.setStock(req.getStock());
        p.setActivo(req.getActivo());
    }
}
