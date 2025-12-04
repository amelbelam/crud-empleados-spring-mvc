package com.example.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.entities.Empleado;
import java.util.List;


@Repository
public interface EmpleadoDao extends JpaRepository<Empleado, Integer> {
// esto es un repositorio o almacen de bean por eso la interface 
//hay que anotarla con @repository
//  cuando ve esa anotacion de repsoitro crea los beans y los metas en el contenedor de 
//inversion de control 

List<Empleado> findByName(String name);
boolean existsBySalary(double salary);
}
