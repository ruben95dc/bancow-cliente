package com.bancow.cliente.dto;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder                            // Habilita .builder()
@NoArgsConstructor                  // new RespuestaServicio<>()
@AllArgsConstructor                 // new RespuestaServicio<>(codigo, mensaje, datos)
public class RespuestaServicio {
 
 private    String idTx;
 
 private String  error ;







}
