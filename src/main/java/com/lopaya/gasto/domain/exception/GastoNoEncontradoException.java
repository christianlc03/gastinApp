package com.lopaya.gasto.domain.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class GastoNoEncontradoException extends RuntimeException{

    public GastoNoEncontradoException(Integer id){
        super("No existe el gasto con id " + id);
    }
}
