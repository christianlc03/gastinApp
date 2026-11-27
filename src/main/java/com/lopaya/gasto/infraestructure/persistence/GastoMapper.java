package com.lopaya.gasto.infraestructure.persistence;

import com.lopaya.gasto.domain.Gasto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GastoMapper {

    @Mapping(source = "gastoEntityId", target="gastoId")
    @Mapping(source = "categoriaEntity.categoriaEntityId", target = "categoriaId")
    Gasto toDomain(GastoEntity gastoEntity);

    @Mapping(source = "gastoId", target = "gastoEntityId")
    @Mapping(source = "categoriaId", target = "categoriaEntity.categoriaEntityId")
    GastoEntity toEntity(Gasto gasto);

}
