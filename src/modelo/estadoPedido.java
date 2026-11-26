package modelo;

public enum estadoPedido {
    PENDIENTE("Pendiente"),
    EN_PREPARACION("En preparación"),
    LISTO("Listo"),
    ENTREGADO("Entregado");

    private final String descripcion;

    estadoPedido(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public estadoPedido siguiente() {
        estadoPedido[] valores = values();
        int idx = this.ordinal();
        if (idx < valores.length - 1) {
            return valores[idx + 1];
        }
        return this;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
