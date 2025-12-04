package com.example.entities;

import java.io.Serializable;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import com.example.models.Gender;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "empleados")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

public class Empleado implements Serializable{
    
    private static final long serialVersionUID = 1L; 
    //proceso para serializar al empleado 

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id; 
    private String name; 
    private String firstName; 
    private String secondName; 

    //Esta anotacion es para que el genero se guarde en la tabla como String, el 
    //nombre del genero, y no como ordinal 
    @Enumerated(EnumType.STRING)
    private Gender gender; 

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;
    private double salary; 

    //Muchos empleados to muchos departamentos
    //MUCHOS A EMPLEADOS A UN SOLO DEPARTAMENRP
    // LAZY PARA QUE NO TRIAGA DIRECTAMENTE DEPARTAMENTO
    @ManyToOne(fetch = FetchType.LAZY)
    private Departamento departamento; 

}
