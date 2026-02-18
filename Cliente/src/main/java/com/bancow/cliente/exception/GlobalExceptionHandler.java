package com.bancow.cliente.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    
    
 // Manejo para Reglas de Negocio (422)
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Object> handleBusinessRule(BusinessException ex) {
    

           Map<String, Object> response = new HashMap<>();

           
        // RECUPERACIÓN DESDE EL CONTEXTO
           String idTx = org.slf4j.MDC.get("idTx");
           
           response.put("idTx", idTx != null ? idTx : "");
           response.put("error",ex.getMessage());
           return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Object> handleValidationExceptions(MethodArgumentNotValidException ex) {

        Map<String, String> errores = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errores.put(error.getField(), error.getDefaultMessage());
        });


        Map<String, Object> response = new HashMap<>();

        
     // RECUPERACIÓN DESDE EL CONTEXTO
        String idTx = org.slf4j.MDC.get("idTx");
        
        response.put("idTx", idTx != null ? idTx : "");
        response.put("error",errores);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}
