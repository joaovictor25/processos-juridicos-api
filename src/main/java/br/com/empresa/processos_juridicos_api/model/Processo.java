package br.com.empresa.processos_juridicos_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Table(name="processo")
@Entity
public class Processo {
    private Integer id;
    private String numeroProcesso;
    private String clienteVinculado;
    private String posicaoClienteProcesso;
    private String tribunal;
    private String vara;
    private String comarcar;
    private String uf;
    private String classeProcessual;
    private String assunto;
    private String areaAtuacao;
    private String status;
    private BigDecimal valorCausa;
    private String nomeMagistradoResponsavel;
    private LocalDate dataAjuizamento;

    public void setNumeroProcesso(String numeroProcesso){
        this.numeroProcesso = numeroProcesso;
    }
    public String getNumeroProcesso(){
        return numeroProcesso;
    }

    public void setClienteVinculado(String clienteVinculado){
        this.clienteVinculado = clienteVinculado;
    }
    public String getClienteVinculado(){
        return clienteVinculado;
    }

    public void setPosicaoClienteProcesso(String posicaoClienteProcesso) {
        this.posicaoClienteProcesso = posicaoClienteProcesso;
    }
    public String getPosicaoClienteProcesso(){
        return posicaoClienteProcesso;
    }

    public void setTribunal(String tribunal){
        this.tribunal = tribunal;
    }
    public String getTribunal(){
        return tribunal;
    }

    public void setVara(String vara){
        this.vara = vara;
    }
    public String getVara(){
        return vara;
    }

    public void setComarca(String comarca){
        this.comarcar = comarca;
    }
    public String getComarcar(){
        return comarcar;
    }

    public void setUf(String uf){
        this.uf = uf;
    }
    public String getUf(){
        return uf;
    }

    public void setClasseProcessual(String classeProcessual){
        this.classeProcessual = classeProcessual;
    }
    public String getClasseProcessual(){
        return classeProcessual;
    }

    public void setAssunto(String assunto){
        this.assunto = assunto;
    }
    public String getAssunto(){
        return assunto;
    }

    public void setAreaAtuacao(String areaAtuacao){
        this.areaAtuacao = areaAtuacao;
    }
    public String getAreaAtuacao() {
        return areaAtuacao;
    }

    public void setStatus(){
        this.status = status;
    }
    public String getStatus(){
        return status;
    }

    public void setValorCausa(BigDecimal valorCausa){
        this.valorCausa = valorCausa;
    }
    public BigDecimal getValorCausa(){
        return valorCausa;
    }

    public void setNomeMagistradoResponsavel(String nomeMagistradoResponsavel){
        this.nomeMagistradoResponsavel = nomeMagistradoResponsavel;
    }
    public String getNomeMagistradoResponsavel(){
        return nomeMagistradoResponsavel;
    }

    public void setDataAjuizamento(LocalDate dataAjuizamento){
        this.dataAjuizamento = dataAjuizamento;
    }
    public LocalDate getDataAjuizamento(){
        return dataAjuizamento;
    }
}