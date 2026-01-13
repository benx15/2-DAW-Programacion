package apirest.pedidos.modelo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apirest.pedidos.modelo.entities.Categoria;
import apirest.pedidos.repository.CategoriaRepository;
@Service
public class CategoriaServiceImplJpaMy8  implements CategoriaService{
	@Autowired
	private CategoriaRepository crepo;
	
	@Override
	public Categoria buscarUna(long idCategoria) {
		// TODO Auto-generated method stub
		return crepo.findById(idCategoria).orElse(null);
	}

	@Override
	public List<Categoria> todas() {
		// TODO Auto-generated method stub
		return crepo.findAll();
	}

	@Override
	public Categoria insertOne(Categoria categoria) {
		if (buscarUna(categoria.getIdCategoria()) == null) {
			try {
				return crepo.save(categoria);
			}catch(Exception e) {
				return null; 
			}
		}else {
			return null;
		}
	}

	@Override
	public Categoria modificarUno(Categoria categoria) {
		if (buscarUna(categoria.getIdCategoria()) != null) {
			try {
				return crepo.save(categoria);
			}catch(Exception e) {
				return null; 
			}
		}else {
			return null;
		}
	}

	@Override
	public int eliminarUna(long idCategoria) {
		if (buscarUna(idCategoria) != null) {
			try {
				 crepo.deleteById(idCategoria);
				return 1;
			}catch(Exception e) {
				return -1; 
			}
		}else {
			return 0;
		}
	}

}
