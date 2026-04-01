package com.example.demo.service;

import com.example.demo.model.Producto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {

    private List<Producto> listaProductos = new ArrayList<>(List.of(
            new Producto(1L, "Monitor", 150.0),
            new Producto(2L, "Teclado", 60.0),
            new Producto(3L, "Mouse", 25.0)
    ));

    public List<Producto> listarTodos() {
        return listaProductos;
    }


    public Producto buscarPorId(Long id) {
        return listaProductos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}