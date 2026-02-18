package com.bancow.cliente.controller;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.bancow.cliente.dto.ClienteDTO;
import com.bancow.cliente.dto.ClienteResponse;
import com.bancow.cliente.service.IClienteService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {
    private static final Logger log = LoggerFactory.getLogger(ClienteController.class);
    
    private final IClienteService clienteService;

    @GetMapping("/conexion")
    public String rol() {


        return "Hola, Spring Boot está funcionando en "+System.getProperty("spring.profiles.active");
    }
    
    
    /**
     * Endpoint para registrar cliente
     */
    @PostMapping
    public ResponseEntity<ClienteResponse> guardarCliente(@Valid @RequestBody ClienteDTO dto) {

        log.info("Request HTTP recibido para registrar cliente");

        ClienteResponse response = clienteService.guardarCliente(dto);

        return ResponseEntity.ok(response);
    }

    /**
     * Endpoint para consultar cliente por documento
     */
    @GetMapping
    public ResponseEntity<ClienteResponse> consultarCliente(
            @RequestParam String tipoDocumento,
            @RequestParam String numeroDocumento) {

        log.info("Request HTTP recibido para consultar cliente");

        ClienteResponse response = clienteService.consultarCliente(tipoDocumento, numeroDocumento);

        return ResponseEntity.ok(response);
    }
    @PutMapping("/{tipoDoc}/{numDoc}")
    public ResponseEntity<ClienteResponse> actualizarCliente(
            @PathVariable String tipoDoc,
            @PathVariable String numDoc,
            @RequestBody @Valid ClienteDTO dto) {
        
        // El servicio procesa la actualización y devuelve el objeto con idTx
        ClienteResponse response = clienteService.actualizarCliente(tipoDoc, numDoc, dto);
        
        // Retornamos 200 OK
        return ResponseEntity.ok(response);
    }
    
}
