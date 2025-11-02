package com.solvetask.backend.service;

import com.solvetask.backend.entity.Proyecto;
import com.solvetask.backend.repository.ProyectoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProyectoService {

    @Autowired
    private ProyectoRepository proyectoRepository;

    // Obtener todos los proyectos
    public List<Proyecto> obtenerTodos() {
        return proyectoRepository.findAll();
    }

    // Obtener proyecto por ID
    public Optional<Proyecto> obtenerPorId(Long id) {
        return proyectoRepository.findById(id);
    }

    // Obtener proyectos por usuario
    public List<Proyecto> obtenerPorUsuario(Long usuarioId) {
        return proyectoRepository.findByUsuarioId(usuarioId);
    }

    // Obtener proyectos por estado
    public List<Proyecto> obtenerPorEstado(String estado) {
        return proyectoRepository.findByEstado(estado);
    }

    // Obtener proyectos por usuario y estado
    public List<Proyecto> obtenerPorUsuarioYEstado(Long usuarioId, String estado) {
        return proyectoRepository.findByUsuarioIdAndEstado(usuarioId, estado);
    }

    // Crear proyecto
    public Proyecto crear(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    // Actualizar proyecto
    public Proyecto actualizar(Long id, Proyecto proyectoActualizado) {
        return proyectoRepository.findById(id)
                .map(proyecto -> {
                    proyecto.setNombre(proyectoActualizado.getNombre());
                    proyecto.setDescripcion(proyectoActualizado.getDescripcion());
                    proyecto.setEstado(proyectoActualizado.getEstado());
                    proyecto.setProgreso(proyectoActualizado.getProgreso());
                    proyecto.setFechaInicio(proyectoActualizado.getFechaInicio());
                    proyecto.setFechaFin(proyectoActualizado.getFechaFin());
                    proyecto.setPrioridad(proyectoActualizado.getPrioridad());
                    proyecto.setColor(proyectoActualizado.getColor());
                    proyecto.setTecnologias(proyectoActualizado.getTecnologias());
                    return proyectoRepository.save(proyecto);
                })
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado con id: " + id));
    }

    // Actualizar progreso
    public Proyecto actualizarProgreso(Long id, Integer progreso) {
        return proyectoRepository.findById(id)
                .map(proyecto -> {
                    proyecto.setProgreso(progreso);
                    return proyectoRepository.save(proyecto);
                })
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado con id: " + id));
    }

    // Eliminar proyecto
    public void eliminar(Long id) {
        proyectoRepository.deleteById(id);
    }
}