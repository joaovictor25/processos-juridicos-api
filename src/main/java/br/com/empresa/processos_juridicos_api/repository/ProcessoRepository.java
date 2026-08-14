package br.com.empresa.processos_juridicos_api.repository;

import br.com.empresa.processos_juridicos_api.model.Processo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessoRepository extends JpaRepository<Processo, Integer> {

}
