package com.example.services;

import java.util.List;

import com.example.entities.Departamento;

public interface DepartamentoService {

    Departamento saveDepartamento(Departamento departmento); 
    List<Departamento> getAllDepartamentos(); 

}
