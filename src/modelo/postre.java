package modelo;

public class postre extends producto {
    private static final long serialVersionUID = 1L;

    private int porciones;
    private boolean contieneGluten;

    public postre(String codigo, String nombre, double precio, int porciones, boolean contieneGluten) {
        super(codigo, nombre, precio, categoriaProducto.POSTRE);
        if (porciones <= 0) {
            throw new IllegalArgumentException("El número de porciones debe ser mayor que cero.");
        }
        this.porciones = porciones;
        this.contieneGluten = contieneGluten;
    }

    public int getPorciones() {
        return porciones;
    }

    public void setPorciones(int porciones) {
        if (porciones <= 0) {
            throw new IllegalArgumentException("El número de porciones debe ser mayor que cero.");
        }
        this.porciones = porciones;
    }

    public boolean isContieneGluten() {
        return contieneGluten;
    }

    public void setContieneGluten(boolean contieneGluten) {
        this.contieneGluten = contieneGluten;
    }

    @Override
    public String getDetalleEspecifico() {
        String sufijo = porciones == 1 ? "porción" : "porciones";
        return String.format("%d %s | %s", porciones, sufijo, contieneGluten ? "Con gluten" : "Sin gluten");
    }
}
