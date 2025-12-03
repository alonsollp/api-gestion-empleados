package com.alonsollp.apigestionempleados.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EmpleadoDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El formato del email es invalido")
    private String email;

    private String puesto;

    @NotNull(message = "El salario no puede ser nulo")
    @Min(value = 0, message = "El salario no puede ser negativo")
    private double salario;

    @NotNull(message = "la fecha de ingreso es obligatoria")
    private LocalDate fechaIngreso;
}
