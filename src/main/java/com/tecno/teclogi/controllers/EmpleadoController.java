package com.tecno.teclogi.controllers;

import com.tecno.teclogi.models.Empleado;
import com.tecno.teclogi.models.Contrato;
import com.tecno.teclogi.services.EmpleadoService;
import com.tecno.teclogi.services.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/empleados")
public class EmpleadoController {
    
    @Autowired
    private EmpleadoService empleadoService;
    
    @Autowired
    private ProyectoService proyectoService;
    
    @GetMapping
    public String listarEmpleados(Model model) {
        model.addAttribute("empleados", empleadoService.findAll());
        return "empleados/list";
    }
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        Empleado empleado = new Empleado();
        empleado.setContrato(new Contrato());
        model.addAttribute("empleado", empleado);
        return "empleados/form";
    }
    
    @PostMapping("/guardar")
    public String guardarEmpleado(@ModelAttribute Empleado empleado, 
                                   BindingResult result, 
                                   RedirectAttributes redirectAttributes,
                                   Model model) {
        // Si es edición, preservar fechas existentes si no se enviaron
        if (empleado.getId() != null) {
            Optional<Empleado> empleadoExistente = empleadoService.findById(empleado.getId());
            if (empleadoExistente.isPresent()) {
                Empleado existente = empleadoExistente.get();
                empleado.setProyectos(existente.getProyectos());
                
                // Preservar fecha de ingreso si no se modificó
                if (empleado.getFechaIngreso() == null) {
                    empleado.setFechaIngreso(existente.getFechaIngreso());
                }
                
                // Preservar fechas del contrato si no se modificaron
                if (empleado.getContrato() != null) {
                    Contrato contratoExistente = existente.getContrato();
                    if (contratoExistente != null) {
                        if (empleado.getContrato().getFechaInicio() == null) {
                            empleado.getContrato().setFechaInicio(contratoExistente.getFechaInicio());
                        }
                        if (empleado.getContrato().getFechaFin() == null) {
                            empleado.getContrato().setFechaFin(contratoExistente.getFechaFin());
                        }
                    }
                }
            }
        }
        
        if (empleado.getContrato() != null && empleado.getContrato().getTipoContrato() != null) {
            empleado.getContrato().setEmpleado(empleado);
        }
        
        empleadoService.save(empleado);
        redirectAttributes.addFlashAttribute("mensaje", "Empleado guardado exitosamente");
        return "redirect:/empleados";
    }
    
    @GetMapping("/{id}")
    public String verDetalle(@PathVariable Long id, Model model) {
        Optional<Empleado> empleadoOpt = empleadoService.findById(id);
        if (empleadoOpt.isPresent()) {
            Empleado empleado = empleadoOpt.get();
            model.addAttribute("empleado", empleado);
            model.addAttribute("proyectos", proyectoService.findByEmpleadoId(id));
            return "empleados/detalle";
        }
        return "redirect:/empleados";
    }
    
    @GetMapping("/{id}/editar")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Optional<Empleado> empleadoOpt = empleadoService.findById(id);
        if (empleadoOpt.isPresent()) {
            Empleado empleado = empleadoOpt.get();
            if (empleado.getContrato() == null) {
                empleado.setContrato(new Contrato());
            }
            model.addAttribute("empleado", empleado);
            return "empleados/form";
        }
        return "redirect:/empleados";
    }
    
    @PostMapping("/{id}/eliminar")
    public String eliminarEmpleado(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (empleadoService.existsById(id)) {
            empleadoService.deleteById(id);
            redirectAttributes.addFlashAttribute("mensaje", "Empleado eliminado exitosamente");
        }
        return "redirect:/empleados";
    }
}

