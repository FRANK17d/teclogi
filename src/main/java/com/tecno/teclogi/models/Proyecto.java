package com.tecno.teclogi.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "proyectos")
public class Proyecto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "El nombre del proyecto es obligatorio")
    @Column(nullable = false)
    private String nombreProyecto;
    
    @NotBlank(message = "El cliente es obligatorio")
    @Column(nullable = false)
    private String cliente;
    
    @NotNull(message = "La fecha de asignación es obligatoria")
    @Column(nullable = false)
    private LocalDate fechaAsignacion;
    
    @ManyToOne
    @JoinColumn(name = "empleado_id", nullable = false)
    @NotNull(message = "El empleado es obligatorio")
    private Empleado empleado;
    
    public Proyecto() {
    }
    
    public Proyecto(String nombreProyecto, String cliente, LocalDate fechaAsignacion, Empleado empleado) {
        this.nombreProyecto = nombreProyecto;
        this.cliente = cliente;
        this.fechaAsignacion = fechaAsignacion;
        this.empleado = empleado;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNombreProyecto() {
        return nombreProyecto;
    }
    
    public void setNombreProyecto(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }
    
    public String getCliente() {
        return cliente;
    }
    
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
    
    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }
    
    public void setFechaAsignacion(LocalDate fechaAsignacion) {
        this.fechaAsignacion = fechaAsignacion;
    }
    
    public Empleado getEmpleado() {
        return empleado;
    }
    
    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
}
