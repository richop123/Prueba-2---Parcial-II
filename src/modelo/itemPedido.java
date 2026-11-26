package modelo;

import java.io.Serializable;

public class itemPedido implements Serializable {
    private static final long serialVersionUID = 1L;

    private final producto producto;
    private int cantidad;

    public itemPedido(producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto del artículo no puede ser nulo.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }
}
