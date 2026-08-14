package br.com.empresa.processos_juridicos_api.controller;

import br.com.empresa.processos_juridicos_api.model.Processo;
import br.com.empresa.processos_juridicos_api.service.ProcessoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProcessoController {

    @Autowired
    ProcessoService processoService;

    @GetMapping("/buscar-processo")
    public List<Processo> buscarProcesso(@RequestParam String numeroProcesso){
        return processoService.buscarProcesso(numeroProcesso);
    }

    @PostMapping("/cadastrar")
    public Processo cadastrar(@RequestBody Processo processo){
        return processoService.cadastrarProcesso(processo);
    }

    @PutMapping("/atualizar/{id}")
    public Processo atualizar(@PathVariable Integer id, @RequestBody Processo processo){
        return processoService.atualizarProcesso(id, processo);
    }

    @DeleteMapping("/deletar")
    public String deletar(@RequestParam Integer id){
        return processoService.deletarProcesso(id);
    }


}
