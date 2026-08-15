package br.com.empresa.processos_juridicos_api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Table(name="processo")
@Entity
public class Processo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name="numero_processo", nullable = false, unique = true, length = 50)
    private String numeroProcesso;

    @Column(name="cliente_vinculado", nullable = false)
    private String clienteVinculado;

    @Column(name="posicao_cliente_processo", nullable = false)
    private String posicaoClienteProcesso;

    @Column(name="tribunal", nullable = false)
    private String tribunal;

    @Column(name="vara", nullable = false)
    private String vara;

    @Column(name="comarca", nullable = false)
    private String comarca;

    @Column(name="uf", nullable = false)
    private String uf;

    @Column(name="clase_processual", nullable = false)
    private String classeProcessual;

    @Column(name="assunto", nullable = false)
    private String assunto;

    @Column(name="area_atuacao", nullable = false)
    private String areaAtuacao;

    @Column(name="status", nullable = false)
    private String status;

    @Column(name="valor_causa")
    private BigDecimal valorCausa;

    @Column(name="nome_magistrado")
    private String nomeMagistradoResponsavel;

    @Column(name="data_ajuizamento", nullable = false)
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
        this.comarca = comarca;
    }
    public String getComarca(){
        return comarca;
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

    public void setStatus(String status){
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