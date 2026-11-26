package excepciones;

public class persistenciaExcep extends restauranteExcep {
    private static final long serialVersionUID = 1L;

    public persistenciaExcep(String mensaje) {
        super(mensaje);
    }

    public persistenciaExcep(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
