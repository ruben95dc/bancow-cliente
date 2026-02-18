package com.bancow.cliente.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bancow.cliente.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, String> {
	
	Optional<Cliente> findByTipoDocumentoAndNumeroDocumento(String tipoDocumento, String numeroDocumento);
}
