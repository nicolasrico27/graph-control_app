import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//Clase Proyecto para gestionar proyectos

// Atributos
public class Proyecto {
    private int idProyecto;
    private String nombre;
    private String descripcion;
    private Date fechaInicio;
    private Date fechaFin;
    private String estado;

    private List<Usuario> listaUsuarios;
    private List<Archivo> archivos;
    private List<Cotizacion> cotizaciones;
    private List<BibliotecaRecursos> bibliotecas;
    private List<Cronograma> cronogramas;

    // Constructor
    public Proyecto(int idProyecto, String nombre, String descripcion, Date fechaInicio, Date fechaFin, String estado) {
        this.idProyecto = idProyecto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.estado = estado;
        this.listaUsuarios = new ArrayList<>();
        this.archivos = new ArrayList<>();
        this.cotizaciones = new ArrayList<>();
        this.bibliotecas = new ArrayList<>();
        this.cronogramas = new ArrayList<>();
    }

    // Getters y Setters
    public int getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(int idProyecto) {
        this.idProyecto = idProyecto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Métodos

    // Genera un nuevo proyecto
    public Proyecto agregarProyecto() {
        System.out.println("Agregando proyecto con los siguientes datos:");
        System.out.println("ID: " + this.idProyecto);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Descripcion: " + this.descripcion);
        System.out.println("Fecha inicio: " + this.fechaInicio);
        System.out.println("Fecha fin: " + this.fechaFin);
        System.out.println("Estado: " + this.estado);
        return new Proyecto(this.idProyecto, this.nombre, this.descripcion, this.fechaInicio, this.fechaFin, this.estado);
    }
    // Modifica un proyecto existente
    public Proyecto modificarProyecto(String nuevoNombre, String nuevaDescripcion, Date nuevaFechaInicio, Date nuevaFechaFin, String nuevoEstado) {
        this.nombre = nuevoNombre;
        this.descripcion = nuevaDescripcion;
        this.fechaInicio = nuevaFechaInicio;
        this.fechaFin = nuevaFechaFin;
        this.estado = nuevoEstado;
        System.out.println("Proyecto modificado. Datos actuales:");
        System.out.println("ID: " + this.idProyecto);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Descripcion: " + this.descripcion);
        System.out.println("Fecha inicio: " + this.fechaInicio);
        System.out.println("Fecha fin: " + this.fechaFin);
        System.out.println("Estado: " + this.estado);
        return new Proyecto(this.idProyecto, this.nombre, this.descripcion, this.fechaInicio, this.fechaFin, this.estado);
    }
    // Archiva un proyecto
    public Proyecto eliminarProyecto(int idProyecto) {
        System.out.println("Intentando eliminar proyecto con ID: " + idProyecto);
        if (this.idProyecto == idProyecto) {
            System.out.println("ID coincidente. Eliminando proyecto " + nombre);
            Proyecto proyectoEliminado = new Proyecto(this.idProyecto, this.nombre, this.descripcion, this.fechaInicio, this.fechaFin, this.estado);

            this.idProyecto = 0;
            this.nombre = null;
            this.descripcion = null;
            this.fechaInicio = null;
            this.fechaFin = null;
            this.estado = null;

            System.out.println("Proyecto eliminado exitosamente.");
            return proyectoEliminado;
        } else {
            System.out.println("ID no coincide. No se puede eliminar el proyecto.");
            return null;
        }
    }
    // Genera un reporte del proyecto
    public void generarReporte() {
        System.out.println("ID: " + this.idProyecto);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Descripcion: " + this.descripcion);
        System.out.println("Fecha inicio: " + this.fechaInicio);
        System.out.println("Fecha fin: " + this.fechaFin);
        System.out.println("Estado: " + this.estado);
    }
    // Metodos de otras clases
    public void subirArchivo(Archivo archivo) {
        this.archivos.add(archivo);
    }

    public void agregarCotizacion(Cotizacion cotizacion) {
        this.cotizaciones.add(cotizacion);
    }

    public void agregarCronograma(Cronograma cronograma) {
        this.cronogramas.add(cronograma);
    }
}