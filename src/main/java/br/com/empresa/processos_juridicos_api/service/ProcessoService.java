package br.com.empresa.processos_juridicos_api.service;

import br.com.empresa.processos_juridicos_api.model.Processo;
import br.com.empresa.processos_juridicos_api.repository.ProcessoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProcessoService {

    @Autowired
    ProcessoRepository repository;

    public List<Processo> buscarProcesso(String numeroProcesso){
        return repository.findByNumeroProcesso(numeroProcesso);
    }


    public Processo cadastrarProcesso(Processo processo){
        return repository.saveAndFlush(processo);
    }

    public Processo atualizarProcesso(Integer id, Processo processo){
        Processo localProcesso = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Processo não encontrado"));

        localProcesso.setNumeroProcesso(processo.getNumeroProcesso());
        localProcesso.setClienteVinculado(processo.getClienteVinculado());
        localProcesso.setPosicaoClienteProcesso(processo.getPosicaoClienteProcesso());
        localProcesso.setTribunal(processo.getTribunal());
        localProcesso.setVara(processo.getVara());
        localProcesso.setComarca(processo.getComarca());
        localProcesso.setUf(processo.getUf());
        localProcesso.setClasseProcessual(processo.getClasseProcessual());
        localProcesso.setAssunto(processo.getAssunto());
        localProcesso.setAreaAtuacao(processo.getAreaAtuacao());
        localProcesso.setStatus(processo.getStatus());
        localProcesso.setValorCausa(processo.getValorCausa());
        localProcesso.setNomeMagistradoResponsavel(processo.getNomeMagistradoResponsavel());
        localProcesso.setDataAjuizamento(processo.getDataAjuizamento());

        return repository.saveAndFlush(localProcesso);
    }


    public String deletarProcesso(Integer id){
        repository.deleteById(id);
        return "Foi deletado";
    }
}
