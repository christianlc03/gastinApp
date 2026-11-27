package com.lopaya.gasto.infraestructure.web;

import com.lopaya.gasto.domain.Gasto;
import com.lopaya.gasto.domain.GastoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gastos")
public class GastoAPI {

    private final GastoService gastoService;

    public GastoAPI(GastoService gastoService){
        this.gastoService = gastoService;
    }

    @GetMapping
    public List<Gasto> listarTodos(){
        return gastoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Gasto buscarPorId(@PathVariable Integer id){
        return gastoService.buscarPorId(id);
    }

    @GetMapping("/categoria/{categoriaId}")
    public List<Gasto> listarGastosPorCategoria(@PathVariable Integer categoriaId){
        return gastoService.listarGastosPorCategoria(categoriaId);
    }

}
