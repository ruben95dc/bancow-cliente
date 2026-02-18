package com.bancow.cliente.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bancow.cliente.dto.ClienteDTO;
import com.bancow.cliente.dto.ClienteResponse;
import com.bancow.cliente.exception.BusinessException;
import com.bancow.cliente.model.Cliente;
import com.bancow.cliente.repository.ClienteRepository;
import com.bancow.cliente.service.IClienteService;

import java.util.Optional;
import java.util.UUID;
import org.slf4j.MDC;
@Service
public class ClienteServiceImpl implements IClienteService {

    private static final Logger logger = LoggerFactory.getLogger(ClienteServiceImpl.class);
    private final ClienteRepository clienteRepository;
    private static final String ID_TX_KEY = "idTx";
    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public ClienteResponse guardarCliente(ClienteDTO dto) {
        // 1. Log del Request enviado (Requerimiento técnico)
        logger.info("LOG [Request Recibido]: Datos de registro para {} {}", dto.primerNombre(), dto.primerApellido());

        
        
     // Buscamos si ya existe un cliente con el mismo tipo y número de documento
        Optional<Cliente> clienteExistente = clienteRepository.findByTipoDocumentoAndNumeroDocumento(
                dto.tipoDocumento(), dto.numeroDocumento());
        if (clienteExistente.isPresent()) {
            logger.error("LOG [Validación Fallida]: El cliente ya existe con ID Interno: {}", 
                         clienteExistente.get().getIdTx());
            
            MDC.put(ID_TX_KEY,clienteExistente.get().getIdTx());

            // Lanzamos la excepción de negocio que detiene el flujo
            throw new BusinessException("El cliente con tipo " + dto.tipoDocumento() + 
                                      " y número " + dto.numeroDocumento() + " ya está registrado.");
        }
        // Mapeo de DTO a Entidad
        Cliente cliente = new Cliente();
        cliente.setIdTx(UUID.randomUUID().toString()); // Generación de UUID aleatorio para la transacción
        cliente.setTipoDocumento(dto.tipoDocumento());
        cliente.setNumeroDocumento(dto.numeroDocumento());
        cliente.setPrimerNombre(dto.primerNombre());
        cliente.setSegundoNombre(dto.segundoNombre());
        cliente.setPrimerApellido(dto.primerApellido());
        cliente.setSegundoApellido(dto.segundoApellido());
        cliente.setTelefono(dto.telefono());
        cliente.setCorreElectronico(dto.correElectronico());

        
     // Lo guardamos en el contexto de Log (MDC)
        MDC.put(ID_TX_KEY, cliente.getIdTx());
        // 2. Persistencia y Log de respuesta de base de datos
        Cliente clienteGuardado = clienteRepository.save(cliente);
        logger.info("LOG [Respuesta BD]: Registro exitoso en H2. idTx generado: {}", clienteGuardado.getIdTx());

        // 3. Mapeo a Response y Log de salida
        ClienteResponse response = mapearAResponse(clienteGuardado);
        logger.info("LOG [Response Enviado]: {}", response);

        return response;
    }

    @Override
    public ClienteResponse consultarCliente(String tipoDoc, String numDoc) {
        // 1. Log del Request de consulta
        logger.info("LOG [Request Consulta]: Buscando cliente por documento {}-{}", tipoDoc, numDoc);

        Cliente cliente = clienteRepository.findByTipoDocumentoAndNumeroDocumento(tipoDoc, numDoc)
        	    .orElseThrow(() -> {
        	        logger.error("Error: Cliente no encontrado para tipo: {} y número: {}", tipoDoc, numDoc);
        	        return new BusinessException("Cliente not found *******");
        	    });
        
        // Lo guardamos en el contexto de Log (MDC)
        MDC.put(ID_TX_KEY, cliente.getIdTx());

        // 3. Log de Response de consulta
        ClienteResponse response = mapearAResponse(cliente);
        logger.info("LOG [Response Consulta]: {}", response);

        return response;
    }

    // Método privado para evitar duplicar código de mapeo
    private ClienteResponse mapearAResponse(Cliente cliente) {
        return new ClienteResponse(
                cliente.getIdTx(),
                cliente.getTipoDocumento(),
                cliente.getNumeroDocumento(),
                cliente.getPrimerNombre(),
                cliente.getSegundoNombre(),
                cliente.getPrimerApellido(),
                cliente.getSegundoApellido(),
                cliente.getTelefono(),
                cliente.getCorreElectronico()
        );
    }

	@Override
	public ClienteResponse actualizarCliente(String tipoDoc, String numDoc, ClienteDTO dto) {
	    // 1. El idTx ya debería estar en el MDC gracias al Interceptor
	    logger.info("LOG [Request Update]: Iniciando actualización para {} {}", tipoDoc, numDoc);

	    // 2. Buscar si existe el cliente
	    Cliente clienteExistente = clienteRepository.findByTipoDocumentoAndNumeroDocumento(tipoDoc, numDoc)
	        .orElseThrow(() -> {
	            logger.error("LOG [Update Fallido]: Cliente no encontrado para {} {}", tipoDoc, numDoc);
	            return new BusinessException("No se puede actualizar: Cliente no existe.");
	        });

	    // 3. Actualizar solo los campos necesarios (No se suele cambiar el ID ni el documento)
	    clienteExistente.setPrimerNombre(dto.primerNombre());
	    clienteExistente.setSegundoNombre(dto.segundoNombre());
	    clienteExistente.setPrimerApellido(dto.primerApellido());
	    clienteExistente.setSegundoApellido(dto.segundoApellido());
	    clienteExistente.setTelefono(dto.telefono());
	    clienteExistente.setCorreElectronico(dto.correElectronico());

	    // 4. Guardar y loguear éxito
	    Cliente actualizado = clienteRepository.save(clienteExistente);
	    logger.info("LOG [Update Exitoso]: Datos actualizados en BD para idTx: {}", MDC.get("idTx"));

	    return mapearAResponse(actualizado);
	}

}
