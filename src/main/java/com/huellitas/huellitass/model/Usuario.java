package com.huellitas.huellitass.model;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // username es único, eso está muy bien
    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(name = "nombre_completo", nullable = false)
    private String nombreCompleto;

    // AJUSTE: He quitado el nullable = false temporalmente 
    // mientras terminamos las pruebas, o asegúrate de que al hacer .setRol() 
    // nunca llegue nulo. Lo dejaremos como está pero asegúrate 
    // siempre de asignarlo en el Controller.
    @Column(nullable = false)
    private String rol;

    public Usuario() {
    }

    // --- GETTERS Y SETTERS ---
    // (Tu código actual es correcto, solo asegúrate de tenerlos todos)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}