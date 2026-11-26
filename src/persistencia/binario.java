package persistencia;

import excepciones.persistenciaExcep;
import modelo.pedido;
import modelo.producto;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class binario {
    private static final String DIRECTORIO_DEFECTO = "datos";
    private static final String ARCHIVO_PRODUCTOS = "productos.dat";
    private static final String ARCHIVO_PEDIDOS = "pedidos.dat";

    private final File archivoProductos;
    private final File archivoPedidos;

    public binario() {
        this(DIRECTORIO_DEFECTO);
    }

    public binario(String directorioBase) {
        File dir = new File(directorioBase);
        this.archivoProductos = new File(dir, ARCHIVO_PRODUCTOS);
        this.archivoPedidos = new File(dir, ARCHIVO_PEDIDOS);
    }

    public File getArchivoProductos() {
        return archivoProductos;
    }

    public File getArchivoPedidos() {
        return archivoPedidos;
    }

    private void asegurarDirectorio(File archivo) throws persistenciaExcep {
        File padre = archivo.getParentFile();
        if (padre != null && !padre.exists() && !padre.mkdirs()) {
            throw new persistenciaExcep(
                    "No se pudo crear el directorio de almacenamiento: " + padre.getAbsolutePath());
        }
    }

    public void guardarProductos(List<producto> productos) throws persistenciaExcep {
        asegurarDirectorio(archivoProductos);
        ArrayList<producto> copia = new ArrayList<>(productos);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivoProductos))) {
            oos.writeObject(copia);
            oos.flush();
        } catch (IOException e) {
            throw new persistenciaExcep(
                    "Error al guardar el catálogo de productos en '" + archivoProductos.getPath() + "': "
                            + e.getMessage(),
                    e);
        }
    }

    public List<producto> cargarProductos() throws persistenciaExcep {
        if (!archivoProductos.exists()) {
            throw new persistenciaExcep(
                    "El archivo binario de productos no existe todavía (" + archivoProductos.getPath() + ").");
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivoProductos))) {
            Object obj = ois.readObject();
            if (!(obj instanceof List<?>)) {
                throw new persistenciaExcep("El archivo de productos no contiene una lista válida.");
            }
            List<?> listaCruda = (List<?>) obj;
            List<producto> productos = new ArrayList<>();
            for (Object elemento : listaCruda) {
                if (!(elemento instanceof producto)) {
                    throw new persistenciaExcep(
                            "El archivo de productos contiene un objeto con formato incompatible.");
                }
                productos.add((producto) elemento);
            }
            return productos;
        } catch (InvalidClassException e) {
            throw new persistenciaExcep(
                    "Versión incompatible en el archivo binario de productos: " + e.getMessage(), e);
        } catch (EOFException e) {
            throw new persistenciaExcep(
                    "El archivo binario de productos está vacío o incompleto.", e);
        } catch (ClassNotFoundException e) {
            throw new persistenciaExcep(
                    "No se encontró una clase requerida al deserializar productos: " + e.getMessage(), e);
        } catch (IOException e) {
            throw new persistenciaExcep(
                    "Error de lectura al recuperar el catálogo de productos: " + e.getMessage(), e);
        }
    }

    public void guardarPedidos(List<pedido> pedidos) throws persistenciaExcep{
        asegurarDirectorio(archivoPedidos);
        ArrayList<pedido> copia = new ArrayList<>(pedidos);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivoPedidos))) {
            oos.writeObject(copia);
            oos.flush();
        } catch (IOException e) {
            throw new persistenciaExcep(
                    "Error al guardar los pedidos en '" + archivoPedidos.getPath() + "': " + e.getMessage(), e);
        }
    }

    public List<pedido> cargarPedidos() throws persistenciaExcep{
        if (!archivoPedidos.exists()) {
            throw new persistenciaExcep(
                    "El archivo binario de pedidos no existe todavía (" + archivoPedidos.getPath() + ").");
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivoPedidos))) {
            Object obj = ois.readObject();
            if (!(obj instanceof List<?>)) {
                throw new persistenciaExcep("El archivo de pedidos no contiene una lista válida.");
            }
            List<?> listaCruda = (List<?>) obj;
            List<pedido> pedidos = new ArrayList<>();
            for (Object elemento : listaCruda) {
                if (!(elemento instanceof pedido)) {
                    throw new persistenciaExcep(
                            "El archivo de pedidos contiene un objeto con formato incompatible.");
                }
                pedidos.add((pedido) elemento);
            }
            return pedidos;
        } catch (InvalidClassException e) {
            throw new persistenciaExcep(
                    "Versión incompatible en el archivo binario de pedidos: " + e.getMessage(), e);
        } catch (EOFException e) {
            throw new persistenciaExcep(
                    "El archivo binario de pedidos está vacío o incompleto.", e);
        } catch (ClassNotFoundException e) {
            throw new persistenciaExcep(
                    "No se encontró una clase requerida al deserializar pedidos: " + e.getMessage(), e);
        } catch (IOException e) {
            throw new persistenciaExcep(
                    "Error de lectura al recuperar los pedidos: " + e.getMessage(), e);
        }
    }

    public String obtenerResumenArchivo(File archivo) {
        if (!archivo.exists()) {
            return "No creado aún  |  Ruta: " + archivo.getAbsolutePath();
        }
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        String fecha = sdf.format(new Date(archivo.lastModified()));
        return String.format("Disponible (%d bytes)  |  Última modificación: %s  |  Ruta: %s",
                archivo.length(), fecha, archivo.getAbsolutePath());
    }
}
