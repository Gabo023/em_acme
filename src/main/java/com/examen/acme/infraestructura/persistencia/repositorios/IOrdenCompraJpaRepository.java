package com.examen.acme.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examen.acme.infraestructura.persistencia.jpa.OrdenCompraJpa;

public interface IOrdenCompraJpaRepository extends JpaRepository<OrdenCompraJpa, Long> {

}
