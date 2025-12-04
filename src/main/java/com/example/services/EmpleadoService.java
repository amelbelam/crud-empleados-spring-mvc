package com.example.services;

import java.util.List;

import com.example.entities.Empleado;

public interface EmpleadoService {

    List<Empleado> getAllEmpleados();
    Empleado getEmpleado();
    Empleado saveEmpleado();
    void delete(Empleado empleado);
    Empleado updatEmpleado(int empleadoId); 
    List<Empleado> encontrarEmpleadp(String name); 
    boolean existsEmpleadoPorSalario (double salary);

}
