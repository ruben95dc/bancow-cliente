package com.bancow.cliente.dto;

public record ClienteResponse(
	    String idTx,
	    String tipoDocumento,
	    String numeroDocumento,
	    String primerNombre,
	    String segundoNombre,
	    String primerApellido,
	    String segundoApellido,
	    Integer telefono,
	    String correElectronico
	) {
	   
	}
