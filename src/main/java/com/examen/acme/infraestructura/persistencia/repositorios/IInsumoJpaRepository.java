package com.examen.acme.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examen.acme.infraestructura.persistencia.jpa.InsumoJpa;

public interface IInsumoJpaRepository extends JpaRepository<InsumoJpa, Long> {

}
