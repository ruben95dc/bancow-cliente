package com.bancow.cliente.service;

import com.bancow.cliente.dto.ClienteDTO;
import com.bancow.cliente.dto.ClienteResponse;

public interface IClienteService {
	ClienteResponse guardarCliente(ClienteDTO dto);
    ClienteResponse consultarCliente(String tipoDoc, String numDoc);
 // Actualizar un cliente existente
    ClienteResponse actualizarCliente(String tipoDoc, String numDoc, ClienteDTO dto);

}
