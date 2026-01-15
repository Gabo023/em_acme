package com.examen.acme.infraestructura.persistencia.jpa;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "insumos")
public class InsumoJpa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String codigo;
    private String nombre;
    private Double stockActual;
    private Double costoPromedio;
}