package com.solvetask.backend.service;

import com.solvetask.backend.entity.Tarea;
import com.solvetask.backend.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TareaService {

    @Autowired
    private TareaRepository tareaRepository;

    // Obtener todas las tareas
    public List<Tarea> obtenerTodas() {
        return tareaRepository.findAll();
    }

    // Obtener tarea por ID
    public Optional<Tarea> obtenerPorId(Long id) {
        return tareaRepository.findById(id);
    }

    // Obtener tareas por proyecto
    public List<Tarea> obtenerPorProyecto(Long proyectoId) {
        return tareaRepository.findByProyectoId(proyectoId);
    }

    // Obtener tareas por estado
    public List<Tarea> obtenerPorEstado(String estado) {
        return tareaRepository.findByEstado(estado);
    }

    // Obtener tareas asignadas a un usuario
    public List<Tarea> obtenerPorUsuarioAsignado(Long usuarioId) {
        return tareaRepository.findByAsignadoAId(usuarioId);
    }

    // Crear tarea
    public Tarea crear(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    // Actualizar tarea
    public Tarea actualizar(Long id, Tarea tareaActualizada) {
        return tareaRepository.findById(id)
                .map(tarea -> {
                    tarea.setTitulo(tareaActualizada.getTitulo());
                    tarea.setDescripcion(tareaActualizada.getDescripcion());
                    tarea.setEstado(tareaActualizada.getEstado());
                    tarea.setPrioridad(tareaActualizada.getPrioridad());
                    tarea.setFechaVencimiento(tareaActualizada.getFechaVencimiento());
                    tarea.setAsignadoA(tareaActualizada.getAsignadoA());
                    return tareaRepository.save(tarea);
                })
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con id: " + id));
    }

    // Cambiar estado de tarea
    public Tarea cambiarEstado(Long id, String estado) {
        return tareaRepository.findById(id)
                .map(tarea -> {
                    tarea.setEstado(estado);
                    return tareaRepository.save(tarea);
                })
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con id: " + id));
    }

    // Eliminar tarea
    public void eliminar(Long id) {
        tareaRepository.deleteById(id);
    }
}