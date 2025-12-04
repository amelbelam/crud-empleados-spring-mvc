package com.example.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.entities.Empleado;

@Service
public class EmpleadosServiceImpl implements EmpleadoService{

    @Override
    public List<Empleado> getAllEmpleados() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAllEmpleados'");
    }

    @Override
    public Empleado getEmpleado() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEmpleado'");
    }

    @Override
    public Empleado saveEmpleado() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'saveEmpleado'");
    }

    @Override
    public void delete(Empleado empleado) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public Empleado updatEmpleado(int empleadoId) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updatEmpleado'");
    }

    @Override
    public List<Empleado> encontrarEmpleadp(String name) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'encontrarEmpleadp'");
    }

    @Override
    public boolean existsEmpleadoPorSalario(double salary) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'existsEmpleadoPorSalario'");
    }

}
