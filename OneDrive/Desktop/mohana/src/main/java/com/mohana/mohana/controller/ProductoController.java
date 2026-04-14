package com.mohana.mohana.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Arrays;
import java.util.List;

@RestController
public class ProductoController {

    @GetMapping("/productos/test")
    public String test() {
        return "API funcionando correctamente";
    }

    @GetMapping("/productos")
    public List<String> listarProductos() {
        return Arrays.asList("Cafe", "Capuccino", "Latte");
    }
}