package com.alonsollp.apigestionempleados.controller;

import com.alonsollp.apigestionempleados.dto.EmpleadoDTO;
import com.alonsollp.apigestionempleados.entity.Empleado;
import com.alonsollp.apigestionempleados.service.EmpleadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/empleados")
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @GetMapping
    public List<Empleado> findAll(){
        return empleadoService.listarTodos();
    }

    @PostMapping("/guardar")
    public ResponseEntity<Empleado> save(@Valid @RequestBody EmpleadoDTO empleadoDTO){

        Empleado nuevoEmpleado = new  Empleado();
        nuevoEmpleado.setNombre(empleadoDTO.getNombre());
        nuevoEmpleado.setApellido(empleadoDTO.getApellido());
        nuevoEmpleado.setEmail(empleadoDTO.getEmail());
        nuevoEmpleado.setPuesto(empleadoDTO.getPuesto());
        nuevoEmpleado.setSalario(empleadoDTO.getSalario());
        nuevoEmpleado.setFechaIngreso(empleadoDTO.getFechaIngreso());

        Empleado empleadoGuardado = empleadoService.guardarEmpleado(nuevoEmpleado);
        return ResponseEntity.status(201).body(empleadoGuardado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerPorId(@PathVariable Long id){
        return empleadoService.obtenerPorID(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nombre")
    public ResponseEntity<List<Empleado>> obtenerPorNombre(@RequestParam String id){
        List<Empleado> resultados = empleadoService.buscarPorNombre(id);
        return ResponseEntity.ok(resultados);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        empleadoService.eliminarEmpleado(id);
        return ResponseEntity.noContent().build();

    }
}
