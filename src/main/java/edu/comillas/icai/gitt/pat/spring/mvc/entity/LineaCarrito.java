package edu.comillas.icai.gitt.pat.spring.mvc.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
public class LineaCarrito {

    @ManyToOne@JoinColumn(name = "id_carrito", referencedColumnName = "id_carrito")
    @OnDelete(action = OnDeleteAction.CASCADE) public Carrito carrito;

    @Column(nullable = false) public Long idArticulo;

    @Column(nullable = false) public Long precioUnitario;

    @Column(nullable = false) public int unidades;

    @Column(nullable = false) public Long costeLinea;

    public Long getIdCarrito() {
        if (carrito == null) {
            return null;
        }

        return carrito.getIdCarrito();
    }

    public Long getArticulo() {
        return this.idArticulo;
    }

    public void setArticulo(Long idArticulo) {
        this.idArticulo = idArticulo;
    }
}
