package com.lopaya.gasto.domain;

import com.lopaya.gasto.infraestructure.persistence.GastoEntity;

import java.util.List;
import java.util.Optional;

public interface GastoRepository{

    List<Gasto> all();
    
    List<Gasto> findByCategoriaEntity(Integer categoriaId);

    Optional<Gasto> findById(Integer gastoId);

    Gasto save(Gasto gasto);

    Gasto deleteById(GastoEntity gastoEntity);
}
