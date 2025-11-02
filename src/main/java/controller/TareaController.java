package com.solvetask.backend.controller;

import com.solvetask.backend.entity.Tarea;
import com.solvetask.backend.service.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
@CrossOrigin(origins = "*")
public class TareaController {

    @Autowired
    private TareaService tareaService;

    // GET: Obtener todas las tareas
    @GetMapping
    public ResponseEntity<List<Tarea>> obtenerTodas() {
        List<Tarea> tareas = tareaService.obtenerTodas();
        return ResponseEntity.ok(tareas);
    }

    // GET: Obtener tarea por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarea> obtenerPorId(@PathVariable Long id) {
        return tareaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET: Obtener tareas por proyecto
    @GetMapping("/proyecto/{proyectoId}")
    public ResponseEntity<List<Tarea>> obtenerPorProyecto(@PathVariable Long proyectoId) {
        List<Tarea> tareas = tareaService.obtenerPorProyecto(proyectoId);
        return ResponseEntity.ok(tareas);
    }

    // GET: Obtener tareas por estado
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Tarea>> obtenerPorEstado(@PathVariable String estado) {
        List<Tarea> tareas = tareaService.obtenerPorEstado(estado);
        return ResponseEntity.ok(tareas);
    }

    // GET: Obtener tareas asignadas a un usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Tarea>> obtenerPorUsuario(@PathVariable Long usuarioId) {
        List<Tarea> tareas = tareaService.obtenerPorUsuarioAsignado(usuarioId);
        return ResponseEntity.ok(tareas);
    }

    // POST: Crear nueva tarea
    @PostMapping
    public ResponseEntity<Tarea> crear(@RequestBody Tarea tarea) {
        try {
            Tarea nuevaTarea = tareaService.crear(tarea);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevaTarea);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // PUT: Actualizar tarea
    @PutMapping("/{id}")
    public ResponseEntity<Tarea> actualizar(@PathVariable Long id, @RequestBody Tarea tarea) {
        try {
            Tarea tareaActualizada = tareaService.actualizar(id, tarea);
            return ResponseEntity.ok(tareaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH: Cambiar estado de tarea
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Tarea> cambiarEstado(
            @PathVariable Long id,
            @RequestParam String estado) {
        try {
            Tarea tareaActualizada = tareaService.cambiarEstado(id, estado);
            return ResponseEntity.ok(tareaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE: Eliminar tarea
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            tareaService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}