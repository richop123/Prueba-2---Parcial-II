package excepciones;

public class restauranteExcep extends Exception {
    private static final long serialVersionUID = 1L;

    public restauranteExcep(String mensaje) {
        super(mensaje);
    }

    public restauranteExcep(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
