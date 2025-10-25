package com.mx.ApiRestComedor.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiRestComedor.model.Mesas;

public interface MesasDao extends JpaRepository<Mesas, Integer>{

}
