package br.com.atividade.atividadesspring.DTOS;
import jakarta.validation.constraints.NotBlank;

public class TaskUpdateDto {

    @NotBlank(message = "A descrição não pode ser vazia.")
    private String descricao;


    public TaskUpdateDto() {}

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
