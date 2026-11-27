package com.lopaya.categoria.infraestructure.persistence;

import com.lopaya.categoria.domain.Categoria;
import com.lopaya.gasto.domain.Gasto;
import com.lopaya.gasto.infraestructure.persistence.GastoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    @Mapping(source = "categoriaEntityId", target="categoriaId")
    Categoria toDomain(CategoriaEntity categoriaEntity);

    @Mapping(source = "categoriaId", target = "categoriaEntityId")
    CategoriaEntity toEntity(Categoria categoria);
}
