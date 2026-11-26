package modelo;

public enum categoriaProducto {
    PLATO("Plato"),
    BEBIDA("Bebida"),
    POSTRE("Postre");

    private final String descripcion;

    categoriaProducto(String descripcion) {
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
