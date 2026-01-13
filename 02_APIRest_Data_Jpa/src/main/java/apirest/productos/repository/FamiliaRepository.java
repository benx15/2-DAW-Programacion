package apirest.productos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import apirest.productos.modelo.entities.Familia;

public interface FamiliaRepository extends JpaRepository<Familia, Integer> {
	
	@Query("from Familia f where f.idFamilia > ?1 ")
	public List<Familia> buscarPorIdMayor(int idFamilia);
	
	public List<Familia> findByIdFamiliaGreaterThan(int idFamilia);

}
