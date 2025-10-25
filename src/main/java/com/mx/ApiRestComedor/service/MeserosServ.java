package com.mx.ApiRestComedor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComedor.dao.MeserosDao;
import com.mx.ApiRestComedor.model.Meseros;

@Service
public class MeserosServ {

	@Autowired
	MeserosDao dao;

	// Mostrar
	@Transactional(readOnly = true)
	public List<Meseros> mostrar() {
		List<Meseros> lista = dao.findAll();
		return lista;
	}

	// Guardar
	@Transactional
	public String guardar(Meseros mesero) {

		boolean banderaId = false;
		boolean banderaNombre = false;
		String respuesta = "Guardado";

		for (Meseros m : dao.findAll()) {
			// Condicion Id
			if (m.getId().equals(mesero.getId())) {
				banderaId = true;
				respuesta = "id";
				break;
			}

			// Condicion nombre, apellido paterno y materno
			if (m.getNombre().equalsIgnoreCase(mesero.getNombre()) && m.getApp().equalsIgnoreCase(mesero.getApp())
					&& m.getApm().equalsIgnoreCase(mesero.getApm())) {
				banderaNombre = true;
				respuesta = "nombreRepetido";
				break;
			}
		}
		if (!banderaId && !banderaNombre) {
			
			dao.save(mesero);
		}

		return respuesta;

	}
	
	//Buscar
	@Transactional(readOnly = true)
	public Meseros buscar (Integer id) {
		return dao.findById(id).orElse(null);
	}
	
	//Editar
	@Transactional
	public String editar (Meseros mesero) {

		Meseros meseroEnc = buscar(mesero.getId());
		
		if(meseroEnc != null) {
			dao.save(mesero);
			return "Editado";
			
		} else {
			return "error";
		}
		
	}
	
	//Eliminar
	@Transactional
	public String eliminar(Meseros mesero) {
		Meseros meseroEnc = buscar(mesero.getId());
		if(meseroEnc != null) {
			dao.delete(meseroEnc);
			return "eliminado";
			
		} else {
			
			return "error";
		}
		
	}
}
