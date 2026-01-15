package com.examen.acme.infraestructura.persistencia.jpa;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "recepciones")
public class RecepcionJpa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String observaciones;
}
