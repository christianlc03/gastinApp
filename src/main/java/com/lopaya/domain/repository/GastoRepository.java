package com.lopaya.domain.repository;

import com.lopaya.domain.Gasto;
import com.lopaya.jpa.entity.CategoriaEntity;
import com.lopaya.jpa.entity.GastoEntity;
import org.springframework.data.repository.Repository;

import java.util.List;

public interface GastoRepository{

    List<Gasto> all();
    
    List<Gasto> findByCategoriaEntity(Integer categoriaId);

    Gasto findById(Integer gastoId);

    Gasto save(Gasto gasto);

    Gasto deleteById(GastoEntity gastoEntity);
}
