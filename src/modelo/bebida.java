package modelo;

public class bebida extends producto {
    private static final long serialVersionUID = 1L;

    private int volumenMl;
    private boolean fria;

    public bebida(String codigo, String nombre, double precio, int volumenMl, boolean fria) {
        super(codigo, nombre, precio, categoriaProducto.BEBIDA);
        if (volumenMl <= 0) {
            throw new IllegalArgumentException("El volumen en ml debe ser mayor que cero.");
        }
        this.volumenMl = volumenMl;
        this.fria = fria;
    }

    public int getVolumenMl() {
        return volumenMl;
    }

    public void setVolumenMl(int volumenMl) {
        if (volumenMl <= 0) {
            throw new IllegalArgumentException("El volumen en ml debe ser mayor que cero.");
        }
        this.volumenMl = volumenMl;
    }

    public boolean isFria() {
        return fria;
    }

    public void setFria(boolean fria) {
        this.fria = fria;
    }

    @Override
    public String getDetalleEspecifico() {
        return String.format("%d ml | %s", volumenMl, fria ? "Fría" : "Caliente / Ambiente");
    }
}
