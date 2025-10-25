package com.mx.ApiRestComedor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComedor.dao.MesasDao;
import com.mx.ApiRestComedor.dao.MeserosDao;
import com.mx.ApiRestComedor.model.Mesas;
import com.mx.ApiRestComedor.model.Meseros;

@Service
public class MesasServ {

	@Autowired
	MesasDao dao;

	@Autowired
	MeserosDao daoMeseros;

	// Mostrar
	@Transactional(readOnly = true)
	public List<Mesas> mostrar() {
		return dao.findAll();
	}

	// Guardar
	@Transactional
	public String guardar(Mesas mesa) {

		String respuesta = "Guardado";
		boolean banderaMesa = false;
		boolean banderaMesero = false;

		for (Meseros dm : daoMeseros.findAll()) {

			if (dm.getId().equals(mesa.getMesero().getId())) {

				for (Mesas m : dao.findAll()) {

					if (m.getId().equals(mesa.getId())) {

						respuesta = "mesaId";
						banderaMesa = true;
						break;

					} else if (m.getNumMesa().equals(mesa.getNumMesa())) {

						respuesta = "mesaNum";
						banderaMesa = true;
						break;

					}

				}

			} else {

				respuesta = "meseroId";
				banderaMesa = true;
				break;

			}

		}
		if (!banderaMesero && !banderaMesa) {
			dao.save(mesa);
		}
		return respuesta;
	}

	// Buscar
	@Transactional(readOnly = true)
	public Mesas buscar(Integer id) {
		return dao.findById(id).orElse(null);

	}

	// Editar
	@Transactional
	public String editar(Mesas mesa) {
		boolean bandera = false;
		String respuesta = "Editar";
		Mesas mesaEnc = buscar(mesa.getId());
		
		for (Meseros dm : daoMeseros.findAll()) {

			if (dm.getId().equals(mesa.getMesero().getId())) {

				if (mesaEnc != null) {
					dao.save(mesa);
					return "Editado";
				} else {
					return "ErrorMesa";
				}
			} else {
				bandera = true;
				return "ErrorMesero";
			}
		}
		if(!bandera) {
			dao.save(mesa);
		}
		return respuesta;
	}

	// Eliminar
	@Transactional
	public String eliminar(Mesas mesa) {

		Mesas mesaEnc = buscar(mesa.getId());

		if (mesaEnc != null) {
			dao.delete(mesaEnc);
			return "Eliminado";
		} else {
			return "Error";
		}

	}

}
