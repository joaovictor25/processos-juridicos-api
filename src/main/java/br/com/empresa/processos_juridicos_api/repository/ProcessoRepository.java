package br.com.empresa.processos_juridicos_api.repository;

import br.com.empresa.processos_juridicos_api.model.Processo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProcessoRepository extends JpaRepository<Processo, Integer> {

    List<Processo> findByNumeroProcesso(String numeroProcesso);

}
