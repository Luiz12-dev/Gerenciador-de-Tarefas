package br.com.atividade.atividadesspring.repository;

import br.com.atividade.atividadesspring.models.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface  TaskRepository extends JpaRepository<Task, UUID> {

}
