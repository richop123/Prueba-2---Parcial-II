package modelo;

public enum modalidadServicio {
    CONSUMO_LOCAL("Consumo en el establecimiento"),
    DOMICILIO("Pedido a domicilio");

    private final String descripcion;

    modalidadServicio(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
