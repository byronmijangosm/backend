package com.solvetask.backend.controller;

import com.solvetask.backend.entity.Proyecto;
import com.solvetask.backend.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@CrossOrigin(origins = "*")
public class ProyectoController {

    @Autowired
    private ProyectoService proyectoService;

    // GET: Obtener todos los proyectos
    @GetMapping
    public ResponseEntity<List<Proyecto>> obtenerTodos() {
        List<Proyecto> proyectos = proyectoService.obtenerTodos();
        return ResponseEntity.ok(proyectos);
    }

    // GET: Obtener proyecto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Proyecto> obtenerPorId(@PathVariable Long id) {
        return proyectoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET: Obtener proyectos por usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Proyecto>> obtenerPorUsuario(@PathVariable Long usuarioId) {
        List<Proyecto> proyectos = proyectoService.obtenerPorUsuario(usuarioId);
        return ResponseEntity.ok(proyectos);
    }

    // GET: Obtener proyectos por estado
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Proyecto>> obtenerPorEstado(@PathVariable String estado) {
        List<Proyecto> proyectos = proyectoService.obtenerPorEstado(estado);
        return ResponseEntity.ok(proyectos);
    }

    // GET: Obtener proyectos por usuario y estado
    @GetMapping("/usuario/{usuarioId}/estado/{estado}")
    public ResponseEntity<List<Proyecto>> obtenerPorUsuarioYEstado(
            @PathVariable Long usuarioId,
            @PathVariable String estado) {
        List<Proyecto> proyectos = proyectoService.obtenerPorUsuarioYEstado(usuarioId, estado);
        return ResponseEntity.ok(proyectos);
    }

    // POST: Crear nuevo proyecto
    @PostMapping
    public ResponseEntity<Proyecto> crear(@RequestBody Proyecto proyecto) {
        try {
            Proyecto nuevoProyecto = proyectoService.crear(proyecto);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoProyecto);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // PUT: Actualizar proyecto
    @PutMapping("/{id}")
    public ResponseEntity<Proyecto> actualizar(@PathVariable Long id, @RequestBody Proyecto proyecto) {
        try {
            Proyecto proyectoActualizado = proyectoService.actualizar(id, proyecto);
            return ResponseEntity.ok(proyectoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH: Actualizar progreso del proyecto
    @PatchMapping("/{id}/progreso")
    public ResponseEntity<Proyecto> actualizarProgreso(
            @PathVariable Long id,
            @RequestParam Integer progreso) {
        try {
            Proyecto proyectoActualizado = proyectoService.actualizarProgreso(id, progreso);
            return ResponseEntity.ok(proyectoActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE: Eliminar proyecto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            proyectoService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}