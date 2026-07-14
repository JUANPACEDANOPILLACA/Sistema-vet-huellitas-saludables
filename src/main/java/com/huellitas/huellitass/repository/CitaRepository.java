package com.huellitas.huellitass.repository;

import com.huellitas.huellitass.model.Cita;
import com.huellitas.huellitass.dto.CitaResumenDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer> {
    
    // Método para filtrar citas por el email del cliente (Funcionalidad de "Mis Citas")
    List<Cita> findByClienteEmail(String email);
    
    // Método exacto para filtrar por fecha (utilizado en el Dashboard)
    // Asegúrate de que la fecha en BD sea formato "yyyy-MM-dd"
    List<Cita> findByFecha(String fecha);
    
    // Método para estadísticas
    long countByEstado(String estado);

    // Consulta para gráficos de servicios
    @Query("SELECT c.servicio.nombre, COUNT(c) FROM Cita c GROUP BY c.servicio.nombre")
    List<Object[]> obtenerServiciosPopulares();

    // Consulta para obtener el resumen de citas en las vistas (DTO)
    @Query("SELECT new com.huellitas.huellitass.dto.CitaResumenDTO(" +
           "c.idCita, c.fecha, c.horaInicio, c.estado, cl.nombreCompleto, m.nombre, v.nombre, s.nombre) " +
           "FROM Cita c " +
           "JOIN c.cliente cl " +
           "JOIN c.mascota m " +
           "JOIN c.veterinario v " +
           "JOIN c.servicio s")
    List<CitaResumenDTO> obtenerCitasResumenDTO();
}