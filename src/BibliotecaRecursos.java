
// Esta clase sirve para gestionar la biblioteca de recursos de la aplicacion

// Atributos
public class BibliotecaRecursos {
    private int idRecurso;
    private String nombre;
    private String tipo;
    private String licencia;

    // Costructor
    public BibliotecaRecursos(int idRecurso, String nombre, String tipo, String licencia) {
        this.idRecurso = idRecurso;
        this.nombre = nombre;
        this.tipo = tipo;
        this.licencia = licencia;
    }

    // Getters y Setters
    public int getIdRecurso() {
        return idRecurso;
    }

    public void setIdRecurso(int idRecurso) {
        this.idRecurso = idRecurso;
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

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    // Métodos, pendiente el codigo e ifraestructura de la biblioteca de recursos
    // Al agregar el recurso se crea el objeto
    public BibliotecaRecursos agregarRecurso() {
        System.out.println("Agregando recurso " + nombre);
        BibliotecaRecursos recursoAgregado = new BibliotecaRecursos(this.idRecurso, this.nombre, this.tipo, this.licencia);
        System.out.println("Recurso " + nombre + " agregado exitosamente a la biblioteca");
        return recursoAgregado;
    }
    // Al buscar un objeto se obtiene su informacion
    public void buscarRecurso() {
        System.out.println("ID: " + this.idRecurso);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Tipo: " + this.tipo);
        System.out.println("Licencia: " + this.licencia);
    }
    // Pendiente
    public void descargarRecurso() {
        System.out.println("Descargando recurso " + nombre);
    }
    // Se elimina el objeto del archivo y se crea un registro por seguridad
    public BibliotecaRecursos eliminarRecurso(int idRecurso) {
        System.out.println("Intentando eliminar recurso con ID: " + idRecurso);
        if (this.idRecurso == idRecurso) {
            System.out.println("ID coincidente. Eliminando recurso " + nombre);
            BibliotecaRecursos recursoEliminado = new BibliotecaRecursos(this.idRecurso, this.nombre, this.tipo, this.licencia);

            this.idRecurso = 0;
            this.nombre = null;
            this.tipo = null;
            this.licencia = null;

            System.out.println("Recurso eliminado exitosamente de la biblioteca. Objeto borrado.");
            return recursoEliminado;
        } else {
            System.out.println("ID no coincide. No se puede eliminar el recurso.");
            return null;
        }
    }
}