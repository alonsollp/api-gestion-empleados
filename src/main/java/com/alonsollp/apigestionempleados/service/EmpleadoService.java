package com.alonsollp.apigestionempleados.service;

import com.alonsollp.apigestionempleados.entity.Empleado;
import com.alonsollp.apigestionempleados.repository.EmpleadoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public List<Empleado> listarTodos(){
        return empleadoRepository.findAll();
    }

    public Empleado guardarEmpleado(Empleado empleado){
        return empleadoRepository.save(empleado);
    }

    public Optional<Empleado> obtenerPorID(Long id){
        return empleadoRepository.findById(id);
    }

    public List<Empleado> buscarPorNombre(String nombre){
        return empleadoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public void eliminarEmpleado(Long id){
        empleadoRepository.deleteById(id);
    }
}
