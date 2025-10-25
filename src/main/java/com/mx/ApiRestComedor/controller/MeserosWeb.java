package com.mx.ApiRestComedor.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestComedor.model.Meseros;
import com.mx.ApiRestComedor.service.MeserosServ;

@RestController
@CrossOrigin
@RequestMapping(path = "MeserosWeb")
public class MeserosWeb {

	@Autowired
	MeserosServ serv;

	// Mostrar
	// http://localhost:9000/MeserosWeb/mostrar
	@GetMapping(path = "mostrar")
	public List<Meseros> mostrar() {
		return serv.mostrar();
	}

	// Guardar
	// http://localhost:9000/MeserosWeb/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Meseros mesero) {
		String respuesta = serv.guardar(mesero);
		if (respuesta.equals("id")) {
			
			return new ResponseEntity<String>("El Id que intentas ingresar ya esta ocupado", HttpStatus.OK);
			
		} else if (respuesta.equals("nombreRepetido")) {
			
			return new ResponseEntity<String>("La persona con ese Nombre Completo (Nombre, Apellido Paterno y Apellido Materno) ya existe", HttpStatus.OK);
			
		}
		return new ResponseEntity<Meseros>(mesero, HttpStatus.OK);
	}
	
	//Buscar
	// http://localhost:9000/MeserosWeb/buscar
	@PostMapping(path = "buscar")
	public ResponseEntity<?> buscar (@RequestBody Meseros mesero){
		
		Meseros meseroEnc = serv.buscar(mesero.getId());
		
		if(serv.buscar(mesero.getId()) == null) {
			return new ResponseEntity<String>("El registro que buscas no existe", HttpStatus.OK);
			
		} else {
			return new ResponseEntity<Meseros>(meseroEnc, HttpStatus.CREATED);
			
		}
		
	}
	
	//Editar
	// http://localhost:9000/MeserosWeb/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?>editar(@RequestBody Meseros mesero){
		String respuesta = serv.editar(mesero);
		
		if(respuesta.equals("Editado")) {
			return new ResponseEntity<Meseros>(mesero, HttpStatus.CREATED);

		}else {
			return new ResponseEntity<String>("El registro que intentas editar no existe", HttpStatus.OK);
		}
		
	}
	
	//Eliminar
	// http://localhost:9000/MeserosWeb/eliminar
	@DeleteMapping(path = "eliminar")
	public ResponseEntity<?>eliminar(@RequestBody Meseros mesero){
		String respuesta = serv.eliminar(mesero);
		
		if(respuesta.equals("eliminado")) {
			return new ResponseEntity<String>("El registro se elimino correctamente", HttpStatus.OK);
		}else {
			return new ResponseEntity<String>("El registro que intentas borrar no existe", HttpStatus.OK);

		}
		
	}
	
}
