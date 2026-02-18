package com.bancow.cliente.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ClienteDTO(
    @NotBlank(message = "Campos tipoDocumento , numeroDocumento. Son obligatorios.")
    String tipoDocumento,
    
    @NotBlank(message = "Campos tipoDocumento , numeroDocumento. Son obligatorios.")
    String numeroDocumento,
    
    @NotBlank(message = "El primer nombre es obligatorio")
    String primerNombre,
    
    String segundoNombre,
    
    @NotBlank(message = "El primer apellido es obligatorio")
    String primerApellido,
    
    String segundoApellido,
    
    @NotNull(message = "El teléfono es obligatorio")
    Integer telefono,
    
    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "Campo correoElectronico, no cumple con la estructura de un correo electrónico valido.")
    String correElectronico // Mantengo el nombre exacto de tu tabla
) {}