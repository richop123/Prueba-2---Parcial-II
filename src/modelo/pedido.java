package modelo;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class pedido implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final String id;
    private final LocalDateTime fechaRegistro;
    private final ArrayList<itemPedido> items;
    private modalidadServicio modalidad;
    private estadoPedido estado;
    private String referenciaCliente;

    public pedido(String id, modalidadServicio modalidad, String referenciaCliente) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El identificador del pedido es obligatorio.");
        }
        if (modalidad == null) {
            throw new IllegalArgumentException("La modalidad de servicio es obligatoria.");
        }
        this.id = id.trim();
        this.fechaRegistro = LocalDateTime.now();
        this.items = new ArrayList<>();
        this.modalidad = modalidad;
        this.estado = estadoPedido.PENDIENTE;
        this.referenciaCliente = (referenciaCliente == null || referenciaCliente.trim().isEmpty())
                ? "Cliente general"
                : referenciaCliente.trim();
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public String getFechaFormateada() {
        return fechaRegistro.format(FORMATO_FECHA);
    }

    public List<itemPedido> getItems() {
        return Collections.unmodifiableList(items);
    }

    public modalidadServicio getModalidad() {
        return modalidad;
    }

    public void setModalidad(modalidadServicio modalidad) {
        if (modalidad == null) {
            throw new IllegalArgumentException("La modalidad no puede ser nula.");
        }
        this.modalidad = modalidad;
    }

    public estadoPedido getEstado() {
        return estado;
    }

    public void setEstado(estadoPedido estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo.");
        }
        this.estado = estado;
    }

    public String getReferenciaCliente() {
        return referenciaCliente;
    }

    public void setReferenciaCliente(String referenciaCliente) {
        this.referenciaCliente = (referenciaCliente == null || referenciaCliente.trim().isEmpty())
                ? "Cliente general"
                : referenciaCliente.trim();
    }

    public void agregarProducto(producto producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("Debe seleccionar un producto válido.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero.");
        }
        for (itemPedido item : items) {
            if (item.getProducto().getCodigo().equalsIgnoreCase(producto.getCodigo())) {
                item.setCantidad(item.getCantidad() + cantidad);
                return;
            }
        }
        items.add(new itemPedido(producto, cantidad));
    }

    public boolean eliminarProductoPorIndice(int indice) {
        if (indice >= 0 && indice < items.size()) {
            items.remove(indice);
            return true;
        }
        return false;
    }

    public void limpiarItems() {
        items.clear();
    }

    public boolean estaVacio() {
        return items.isEmpty();
    }

    public int getTotalUnidades() {
        return contarUnidadesRecursivo(items, 0);
    }

    private static int contarUnidadesRecursivo(List<itemPedido> lista, int indice) {
        if (lista == null || indice >= lista.size()) {
            return 0;
        }
        return lista.get(indice).getCantidad() + contarUnidadesRecursivo(lista, indice + 1);
    }

    public double calcularImporteTotal() {
        return calcularImporteRecursivo(items, 0);
    }

    
    public static double calcularImporteRecursivo(List<itemPedido> listaItems, int indice) {
        if (listaItems == null || indice >= listaItems.size()) {
            return 0.0;
        }
        itemPedido itemActual = listaItems.get(indice);
        double subtotalActual = itemActual.getProducto().getPrecio() * itemActual.getCantidad();
        return subtotalActual + calcularImporteRecursivo(listaItems, indice + 1);
    }
}
