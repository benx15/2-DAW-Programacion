package apirest.pedidos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest.pedidos.modelo.entities.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}
