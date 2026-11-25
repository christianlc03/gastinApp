package com.lopaya.app;

import com.lopaya.domain.Gasto;
import com.lopaya.domain.repository.GastoRepository;
import com.lopaya.domain.service.GastoService;
import com.lopaya.jpa.mapper.GastoMapper;
import com.lopaya.jpa.repository.GastoRepositoryImp;

import java.util.List;

public class GastoServiceImp implements GastoService {

   private final GastoRepository gastoRepository;
   private final GastoMapper gastoMapper;

   public GastoServiceImp(GastoRepository gastoRepository, GastoMapper gastoMapper){
       this.gastoRepository = gastoRepository;
       this.gastoMapper = gastoMapper;
   }

    @Override
    public List<Gasto> listarTodos() {
        return gastoRepository.all();
    }

    @Override
    public List<Gasto> listarGastosPorCategoria(Integer categoriaId) {
       return gastoRepository.findByCategoriaEntity(categoriaId);
    }

    @Override
    public Gasto buscarPorId(Integer id) {
       return gastoRepository.findById(id);
    }

    @Override
    public Gasto guardar(Gasto gasto) {
       return gastoRepository.save(gasto);
    }
}
