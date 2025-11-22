// Esta clase sirve para gestionar los archivos de cada proyecto

// Atributos
public class Archivo {
    private int idArchivo;
    private String nombre;
    private String tipo;
    private double tamano;
    private String proyectoAsociado;

    // Constructor
    public Archivo(int idArchivo, String nombre, String tipo, double tamano, String proyectoAsociado) {
        this.idArchivo = idArchivo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.tamano = tamano;
        this.proyectoAsociado = proyectoAsociado;
    }

    // Getters y Setters
    public int getIdArchivo() {
        return idArchivo;
    }

    public void setIdArchivo(int idArchivo) {
        this.idArchivo = idArchivo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getTamano() {
        return tamano;
    }

    public void setTamano(double tamano) {
        this.tamano = tamano;
    }

    public String getproyectoAsociado() {
        return proyectoAsociado;
    }

    public void setproyectoAsociado(String proyectoAsociado) {
        this.proyectoAsociado = proyectoAsociado;
    }

    // Métodos, pendiente el codigo e infraestructura para almacenar archivo en la nube

    // Al subir el archivo crea el objeto
    public Archivo subirArchivo() {
        System.out.println("Subiendo archivo " + nombre);

        Archivo archivoSubido = new Archivo(this.idArchivo, this.nombre, this.tipo, this.tamano, this.proyectoAsociado);
        System.out.println("Archivo " + nombre + " subido exitosamente: " + proyectoAsociado);
        return archivoSubido;
    }
    // Pendiente
    public void descargarArchivo() {
        System.out.println("Descargando archivo " + nombre);
    }
    // Se elimina el objeto del archivo y se crea un registro por seguridad
    public Archivo eliminarArchivo(int idArchivo) {
        System.out.println("Intentando eliminar archivo con ID: " + idArchivo);
        if (this.idArchivo == idArchivo) {
            System.out.println("ID coincidente. Eliminando archivo " + nombre);
            Archivo archivoEliminado = new Archivo(this.idArchivo, this.nombre, this.tipo, this.tamano, this.proyectoAsociado);

            this.idArchivo = 0;
            this.nombre = null;
            this.tipo = null;
            this.tamano = 0.0;
            this.proyectoAsociado = null;

            System.out.println("Archivo eliminado exitosamente del proyecto. Objeto borrado.");
            return archivoEliminado;
        } else {
            System.out.println("ID no coincide. No se puede eliminar el archivo.");
            return null;
        }
    }
}