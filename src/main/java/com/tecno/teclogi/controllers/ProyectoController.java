package com.tecno.teclogi.controllers;

import com.tecno.teclogi.models.Proyecto;
import com.tecno.teclogi.models.Empleado;
import com.tecno.teclogi.services.ProyectoService;
import com.tecno.teclogi.services.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/proyectos")
public class ProyectoController {
    
    @Autowired
    private ProyectoService proyectoService;
    
    @Autowired
    private EmpleadoService empleadoService;
    
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(@RequestParam(required = false) Long empleadoId, Model model) {
        Proyecto proyecto = new Proyecto();
        if (empleadoId != null) {
            Optional<Empleado> empleadoOpt = empleadoService.findById(empleadoId);
            if (empleadoOpt.isPresent()) {
                proyecto.setEmpleado(empleadoOpt.get());
            }
        }
        model.addAttribute("proyecto", proyecto);
        model.addAttribute("empleados", empleadoService.findAll());
        return "proyectos/form";
    }
    
    @PostMapping("/guardar")
    public String guardarProyecto(@ModelAttribute Proyecto proyecto, 
                                   BindingResult result,
                                   Model model,
                                   RedirectAttributes redirectAttributes) {
        // Si es edición, preservar fecha de asignación si no se modificó
        if (proyecto.getId() != null) {
            Optional<Proyecto> proyectoExistente = proyectoService.findById(proyecto.getId());
            if (proyectoExistente.isPresent()) {
                Proyecto existente = proyectoExistente.get();
                if (proyecto.getFechaAsignacion() == null) {
                    proyecto.setFechaAsignacion(existente.getFechaAsignacion());
                }
            }
        }
        
        proyectoService.save(proyecto);
        redirectAttributes.addFlashAttribute("mensaje", "Proyecto guardado exitosamente");
        return "redirect:/empleados/" + proyecto.getEmpleado().getId();
    }
    
    @GetMapping("/{id}/editar")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Optional<Proyecto> proyectoOpt = proyectoService.findById(id);
        if (proyectoOpt.isPresent()) {
            model.addAttribute("proyecto", proyectoOpt.get());
            model.addAttribute("empleados", empleadoService.findAll());
            return "proyectos/form";
        }
        return "redirect:/empleados";
    }
    
    @PostMapping("/{id}/eliminar")
    public String eliminarProyecto(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Optional<Proyecto> proyectoOpt = proyectoService.findById(id);
        if (proyectoOpt.isPresent()) {
            Long empleadoId = proyectoOpt.get().getEmpleado().getId();
            proyectoService.deleteById(id);
            redirectAttributes.addFlashAttribute("mensaje", "Proyecto eliminado exitosamente");
            return "redirect:/empleados/" + empleadoId;
        }
        return "redirect:/empleados";
    }
}

