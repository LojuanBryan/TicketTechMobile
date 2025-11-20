package com.example.tickettechandroid.model;

public class Chamado {
    private int id;
    private String titulo;
    private String descricao;
    private int usuarioId;
    private String nomeUsuario;
    private String status; // "Em Andamento" ou "Resolvido"
    private String prioridade; // "Baixa", "Média", "Alta"
    private String dataCriacao;
    private String dataResolucao;

    // Construtores
    public Chamado() {}

    public Chamado(String titulo, String descricao, int usuarioId, String status, String prioridade) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.usuarioId = usuarioId;
        this.status = status;
        this.prioridade = prioridade;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getNomeUsuario() {
        return nomeUsuario;
    }

    public void setNomeUsuario(String nomeUsuario) {
        this.nomeUsuario = nomeUsuario;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public String getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(String dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getDataResolucao() {
        return dataResolucao;
    }

    public void setDataResolucao(String dataResolucao) {
        this.dataResolucao = dataResolucao;
    }

    public boolean isResolvido() {
        return "Resolvido".equals(status);
    }

    public boolean isEmAndamento() {
        return "Em Andamento".equals(status);
    }
}