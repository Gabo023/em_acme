package com.examen.acme.infraestructura.persistencia.jpa;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "detalles_orden")
public class DetalleOrdenJpa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Double cantidad;
    private Double costoUnitario;
    private Double subtotal;

    @ManyToOne
    @JoinColumn(name = "insumo_id")
    private InsumoJpa insumo;

    @ManyToOne
    @JoinColumn(name = "orden_id")
    private OrdenCompraJpa ordenCompra;
}