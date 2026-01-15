package com.examen.acme.infraestructura.persistencia.jpa;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "ordenes_compra")
public class OrdenCompraJpa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private LocalDateTime fechaEmision;
    private String estado;
    private Double total;

    @ManyToOne
    @JoinColumn(name = "proveedor_id")
    private ProveedorJpa proveedor;

    @OneToMany(mappedBy = "ordenCompra", cascade = CascadeType.ALL)
    private List<DetalleOrdenJpa> detalles;
}