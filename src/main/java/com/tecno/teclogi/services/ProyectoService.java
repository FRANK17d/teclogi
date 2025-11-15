package com.tecno.teclogi.services;

import com.tecno.teclogi.JPArepository.ProyectoRepository;
import com.tecno.teclogi.models.Proyecto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProyectoService {
    
    @Autowired
    private ProyectoRepository proyectoRepository;
    
    public List<Proyecto> findAll() {
        return proyectoRepository.findAll();
    }
    
    public Optional<Proyecto> findById(Long id) {
        return proyectoRepository.findById(id);
    }
    
    public Proyecto save(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }
    
    public void deleteById(Long id) {
        proyectoRepository.deleteById(id);
    }
    
    public List<Proyecto> findByEmpleadoId(Long empleadoId) {
        return proyectoRepository.findByEmpleadoId(empleadoId);
    }
}

