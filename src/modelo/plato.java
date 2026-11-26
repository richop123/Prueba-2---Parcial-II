package modelo;

public class plato extends producto {
    private static final long serialVersionUID = 1L;

    private int tiempoPreparacionMin;
    private boolean vegetariano;

    public plato(String codigo, String nombre, double precio, int tiempoPreparacionMin, boolean vegetariano) {
        super(codigo, nombre, precio, categoriaProducto.PLATO);
        if (tiempoPreparacionMin <= 0) {
            throw new IllegalArgumentException("El tiempo de preparación debe ser mayor que cero.");
        }
        this.tiempoPreparacionMin = tiempoPreparacionMin;
        this.vegetariano = vegetariano;
    }

    public int getTiempoPreparacionMin() {
        return tiempoPreparacionMin;
    }

    public void setTiempoPreparacionMin(int tiempoPreparacionMin) {
        if (tiempoPreparacionMin <= 0) {
            throw new IllegalArgumentException("El tiempo de preparación debe ser mayor que cero.");
        }
        this.tiempoPreparacionMin = tiempoPreparacionMin;
    }

    public boolean isVegetariano() {
        return vegetariano;
    }

    public void setVegetariano(boolean vegetariano) {
        this.vegetariano = vegetariano;
    }

    @Override
    public String getDetalleEspecifico() {
        return String.format("Prep: %d min | %s", tiempoPreparacionMin, vegetariano ? "Vegetariano" : "Regular");
    }
}

