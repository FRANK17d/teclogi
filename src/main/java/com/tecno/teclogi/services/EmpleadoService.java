package com.tecno.teclogi.services;

import com.tecno.teclogi.JPArepository.EmpleadoRepository;
import com.tecno.teclogi.models.Empleado;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmpleadoService {
    
    @Autowired
    private EmpleadoRepository empleadoRepository;
    
    public List<Empleado> findAll() {
        return empleadoRepository.findAll();
    }
    
    public Optional<Empleado> findById(Long id) {
        return empleadoRepository.findById(id);
    }
    
    public Empleado save(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }
    
    public void deleteById(Long id) {
        empleadoRepository.deleteById(id);
    }
    
    public boolean existsById(Long id) {
        return empleadoRepository.existsById(id);
    }
}

