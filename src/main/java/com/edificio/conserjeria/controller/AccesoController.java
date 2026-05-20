package com.edificio.conserjeria.controller;

import com.edificio.conserjeria.model.Acceso;
import com.edificio.conserjeria.service.AccesoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accesos")
@RequiredArgsConstructor
public class AccesoController {

    private final AccesoService accesoService;

    //Listar
    @GetMapping
    public ResponseEntity<List<Acceso>> listar() {
        return ResponseEntity.ok(accesoService.listar());
    }

    //Buscar por id
    @GetMapping("/{id}")
    public ResponseEntity<Acceso> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(accesoService.buscarPorId(id));
    }

    //Crear
    @PostMapping
    public ResponseEntity<Acceso> crear(
            @Valid @RequestBody Acceso acceso) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accesoService.crear(acceso));
    }

    //Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        accesoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
