package com.lopaya.gasto.application;

import com.lopaya.gasto.domain.Gasto;
import com.lopaya.gasto.domain.GastoRepository;
import com.lopaya.gasto.domain.GastoService;
import com.lopaya.gasto.domain.exception.GastoNoEncontradoException;
import com.lopaya.gasto.infraestructure.persistence.GastoMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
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
       return gastoRepository.findById(id).orElseThrow(() -> new GastoNoEncontradoException(id));
    }

    @Override
    public Gasto guardar(Gasto gasto) {
       return gastoRepository.save(gasto);
    }
}
