package mongodb.modelo.service;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mongodb.modelo.collection.Empleado;
import mongodb.repository.EmpleadoRepository;

@Service
public class EmpleadoServiceImplMongo implements EmpleadoService {
	
	@Autowired
	private EmpleadoRepository erepo;

	@Override
	public Empleado buscarUno(ObjectId id) {
		// TODO Auto-generated method stub
		return erepo.findById(id).orElse(null);
	}

	@Override
	public List<Empleado> buscarTodos() {
		return erepo.findAll();
	}

	@Override
	public Empleado insertOne(Empleado empleado) {
		if(empleado.getId() == null || !erepo.existsById(empleado.getId())) {
			return erepo.save(empleado);
		}
		return null;
	}

	@Override
	public Empleado updateOne(Empleado empleado) {
		if(erepo.existsById(empleado.getId())) {
			return erepo.save(empleado);
		}
		return null;
	}

	@Override
	public int deleteOne(ObjectId id) {
		if(erepo.existsById(id)) {
			erepo.deleteById(id);
			return 1;
		}
		return 0;
		
	}

	@Override
	public List<Empleado> buscarPorSalarioMayor(double salario) {
		return erepo.findByTrabajoSalarioGreaterThan(salario);
	}

}
