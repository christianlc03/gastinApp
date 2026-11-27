package com.lopaya.gasto.domain;

import java.util.List;

public interface GastoService {
    List<Gasto> listarTodos();
    List<Gasto> listarGastosPorCategoria(Integer categoriaId);
    Gasto buscarPorId(Integer id);
    Gasto guardar(Gasto gasto);
}
