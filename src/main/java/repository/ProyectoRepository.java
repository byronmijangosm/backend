package com.solvetask.backend.repository;

import com.solvetask.backend.entity.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {

    List<Proyecto> findByUsuarioId(Long usuarioId);

    List<Proyecto> findByEstado(String estado);

    List<Proyecto> findByUsuarioIdAndEstado(Long usuarioId, String estado);

}