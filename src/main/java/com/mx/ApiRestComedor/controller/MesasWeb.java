package com.mx.ApiRestComedor.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ApiRestComedor.model.Mesas;
import com.mx.ApiRestComedor.service.MesasServ;

@RestController
@RequestMapping (path = "MesasWeb")
@CrossOrigin
public class MesasWeb {
	
	@Autowired
	MesasServ serv;
	
	
	//Mostrar
	// http://localhost:9000/MesasWeb/mostrar
	@GetMapping(path = "mostrar")
	public List<Mesas>mostrar(){
		return serv.mostrar();
	}

	//Guardar
	// http://localhost:9000/MesasWeb/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Mesas mesa){
		String respuesta = serv.guardar(mesa);
		
		if(respuesta.equals("mesaId")) {
			return new ResponseEntity<String>("El ID de la mesa ya existe",HttpStatus.OK);

		} else if(respuesta.equals("mesaNum")) {
			return new ResponseEntity<String>("El numero de la mesa ya existe",HttpStatus.OK);

		} else if (respuesta.equals("meseroId")) {
			return new ResponseEntity<String>("El ID del mesero no existe",HttpStatus.OK);

		}else {
			return new ResponseEntity<String>("Se guardo correctamente tu registro",HttpStatus.OK);
		}
	}
	
	//Buscar
	// http://localhost:9000/MesasWeb/buscar
	@PostMapping(path = "buscar")
	public ResponseEntity<?> buscar (@RequestBody Mesas mesa){
		
		Mesas mesaBus = serv.buscar(mesa.getId());
		
		if(serv.buscar(mesa.getId()) == null) {
			return new ResponseEntity<String>("El registro que buscas no existe",HttpStatus.OK);

		} else {
			
			return new ResponseEntity<Mesas>(mesaBus,HttpStatus.CREATED);

		}
		
	}
	
	//Editar
	// http://localhost:9000/MesasWeb/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?>editar(@RequestBody Mesas mesa){
		
		String respuesta = serv.editar(mesa);
		
		if(respuesta.equals("ErrorMesero")) {
			return new ResponseEntity<String>("El ID del mesero no existe",HttpStatus.OK);
		} else if (respuesta.equals("ErrorMesa")){
			return new ResponseEntity<String>("El ID de la mesa no existe",HttpStatus.OK);
		}else {
			return new ResponseEntity<Mesas>(mesa,HttpStatus.CREATED);

		}
		
	}
	
	//Eliminar
	// http://localhost:9000/MesasWeb/eliminar
	@DeleteMapping(path = "eliminar")
	public ResponseEntity<?> eliminar(@RequestBody Mesas mesa){
		
		String respuesta = serv.eliminar(mesa);
		if(respuesta.equals("Eliminado")) {
			return new ResponseEntity<String>("El Registro fue eliminado correctamente",HttpStatus.OK);
		} else {
			return new ResponseEntity<String>("El ID de la mesa no existe",HttpStatus.OK);
		}
	}
	
}
