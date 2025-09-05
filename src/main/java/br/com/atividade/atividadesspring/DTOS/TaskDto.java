package br.com.atividade.atividadesspring.DTOS;

import jakarta.validation.constraints.NotBlank;

public class TaskDto {

    @NotBlank(message = "The descrption Cannot be empty")
    private String descricao;

    public TaskDto() {}

    public TaskDto(String descricao) {
        this.descricao = descricao;
    }
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
