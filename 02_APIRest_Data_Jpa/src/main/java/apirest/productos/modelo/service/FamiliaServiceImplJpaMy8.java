package apirest.productos.modelo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import apirest.productos.modelo.entities.Familia;
import apirest.productos.repository.FamiliaRepository;

@Service
public class FamiliaServiceImplJpaMy8 implements FamiliaService{
	@Autowired
	private FamiliaRepository frepo;
	
	@Override
	public Familia buscarUna(int idFamilia) {
		return frepo.findById(idFamilia).orElse(null);
	}

	@Override
	public List<Familia> todas() {
		return frepo.findAll();
	}

	@Override
	public Familia insertOne(Familia familia) {
		if (buscarUna(familia.getIdFamilia()) == null) {
			try {
				return frepo.save(familia);
			}catch(Exception e) {
				return null; 
			}
		}else {
			return null;
		}
		
	}

	@Override
	public Familia modificarUno(Familia familia) {
		if (buscarUna(familia.getIdFamilia()) != null) {
			try {
				return frepo.save(familia);
			}catch(Exception e) {
				return null; 
			}
		}else {
			return null;
		}
		
	}

	@Override
	public int eliminarFamilia(int idFamilia) {
		if (buscarUna(idFamilia) != null) {
			try {
				 frepo.deleteById(idFamilia);
				return 1;
			}catch(Exception e) {
				return -1; 
			}
		}else {
			return 0;
		}
		
	}

	@Override
	public List<Familia> porIdMayor(int idFamilia) {
		//return frepo.buscarPorIdMayor(idFamilia);
		//return todas().stream().filter( f -> f.getIdFamilia() > idFamilia).toList();
		return frepo.findByIdFamiliaGreaterThan(idFamilia);
	
	}

}
