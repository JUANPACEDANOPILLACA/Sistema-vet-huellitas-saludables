package com.huellitas.huellitass.dto;

public class CitaResumenDTO {
    private int idCita;
    private String fecha;
    private String horaInicio;
    private String estado;
    private String nombreCliente;
    private String nombreMascota;
    private String nombreVeterinario; // 🌟 Agregado
    private String nombreServicio;

    // 🌟 Constructor completo actualizado (Mantiene el mismo orden exacto del SELECT)
    public CitaResumenDTO(int idCita, String fecha, String horaInicio, String estado, 
                          String nombreCliente, String nombreMascota, String nombreVeterinario, String nombreServicio) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.estado = estado;
        this.nombreCliente = nombreCliente;
        this.nombreMascota = nombreMascota;
        this.nombreVeterinario = nombreVeterinario;
        this.nombreServicio = nombreServicio;
    }

    // Getters y Setters
    public int getIdCita() { return idCita; }
    public void setIdCita(int idCita) { this.idCita = idCita; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getHoraInicio() { return horaInicio; }
    public void setHoraInicio(String horaInicio) { this.horaInicio = horaInicio; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
    public String getNombreMascota() { return nombreMascota; }
    public void setNombreMascota(String nombreMascota) { this.nombreMascota = nombreMascota; }
    public String getNombreVeterinario() { return nombreVeterinario; } // 🌟
    public void setNombreVeterinario(String nombreVeterinario) { this.nombreVeterinario = nombreVeterinario; } // 🌟
    public String getNombreServicio() { return nombreServicio; }
    public void setNombreServicio(String nombreServicio) { this.nombreServicio = nombreServicio; }
}