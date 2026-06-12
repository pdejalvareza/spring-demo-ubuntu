package com.porfirio.demo.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.porfirio.demo.model.Producto;

@RestController
public class HolaController {

    @GetMapping("/")
    public String hola() {
        return "Hola Ubuntu";
    }

    @GetMapping("/productos")
    public List<Producto> productos() {
        return Arrays.asList(
            new Producto("Ratón", 65000.0),
            new Producto("Teclado", 83000.0)
        );
    }
}
