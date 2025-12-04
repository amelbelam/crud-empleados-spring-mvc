package com.example.entities;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "departamentos")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Departamento implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id; 
    private String nombre; 

    //Las realciones entre las entidades en jpa son bidireccionales 
    //a diferencia de las relaciones que se establecen en los sistemas de 
    //gestion de bases de datos relacionales como por ejemplo
    // MYSQL  que son unidireccionales 
    //QUIERE DECIR QUE EL PADRE NO SABE ACERCA DE LOS HIJOS QUE TIENE
    //,MIENTRAS QUE LOS HIJOS SI LO SABEN , porque la foreign key se crea de lado de los hijos
    // en padre no verias nada que relacione con el hijo 

    //en JPA en padre sabe de los hijos y los hijos del padre porque
    //es bidimensiional 

    //ahora decir al padre que tiene hijos 
    //estoy en un departamento to many empleados 
    //empleados en un solo departamento 
    //AUNQUE SEA BIDIMENSIONAL MANDA EL PADRE, EL CAMPO QUE ESTA EN EL LADO DE MUCHOS 
    //en el lado de michos esta departamento  por eso ponemos mapped by a departamento que esta en el 
    //otro lado , entonces departamento es el padre el que manda 
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE, mappedBy = "departamento")
    private List<Empleado> empleados;
}
