import java.util.Date;

// Esta clase sirve para gestionar los cronogramas generados

//Atributos
public class Cronograma {
    private int idCronograma;
    private String nombre;
    private Date fechaInicio;
    private Date fechaFin;
    private String actividades;

    // Constructor
    public Cronograma(int idCronograma, String nombre, Date fechaInicio, Date fechaFin, String actividades) {
        this.idCronograma = idCronograma;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.actividades = actividades;
    }

    // Getters y Setters
    public int getIdCronograma() {
        return idCronograma;
    }

    public void setIdCronograma(int idCronograma) {
        this.idCronograma = idCronograma;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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

    public String getActividades() {
        return actividades;
    }

    public void setActividades(String actividades) {
        this.actividades = actividades;
    }

    // Métodos

    // Genera un nuevo cronograma
    public Cronograma agregarCronograma() {
        System.out.println("Agregando cronograma con los siguientes datos:");
        System.out.println("ID: " + this.idCronograma);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Fecha inicio: " + this.fechaInicio);
        System.out.println("Fecha fin: " + this.fechaFin);
        System.out.println("Actividades: " + this.actividades);
        return new Cronograma(this.idCronograma, this.nombre, this.fechaInicio, this.fechaFin, this.actividades);
    }
    // Modifica un cronograma existente
    public Cronograma modificarCronograma(String nuevoNombre, Date nuevaFechaInicio, Date nuevaFechaFin, String nuevasActividades) {
        this.nombre = nuevoNombre;
        this.fechaInicio = nuevaFechaInicio;
        this.fechaFin = nuevaFechaFin;
        this.actividades = nuevasActividades;
        System.out.println("Cronograma modificado. Datos actuales:");
        System.out.println("ID: " + this.idCronograma);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Fecha inicio: " + this.fechaInicio);
        System.out.println("Fecha fin: " + this.fechaFin);
        System.out.println("Actividades: " + this.actividades);
        return new Cronograma(this.idCronograma, this.nombre, this.fechaInicio, this.fechaFin, this.actividades);
    }
    // Genera una alerta si la fecha de fin esta cerca o vencida
    public void generarAlerta() {
        System.out.println("Generando alerta del cronograma " + nombre);
        if (this.fechaFin == null) {
            System.out.println("No hay fecha de fin definida.");
            return;
        }
        long ahoraMs = System.currentTimeMillis();
        long finMs = this.fechaFin.getTime();
        long diffMs = finMs - ahoraMs;
        long diasRestantes = (long) Math.ceil(diffMs / (1000.0 * 60 * 60 * 24));

        if (diffMs < 0) {
            System.out.println("ALERTA: El cronograma está vencido desde hace " + Math.abs(diasRestantes) + " día(s).");
        } else if (diasRestantes <= 3) {
            System.out.println("ALERTA: La fecha de fin está muy cerca (" + diasRestantes + " día(s) restante(s)).");
        } else {
            System.out.println("Información: Quedan " + diasRestantes + " día(s) para la fecha de fin.");
        }
    }
    // Elimina un cronograma
    public Cronograma eliminarCronograma(int idCronograma) {
        System.out.println("Intentando eliminar cronograma con ID: " + idCronograma);
        if (this.idCronograma == idCronograma) {
            System.out.println("ID coincidente. Eliminando cronograma " + this.idCronograma);
            Cronograma cronogramaEliminado = new Cronograma(this.idCronograma, this.nombre, this.fechaInicio, this.fechaFin, this.actividades);

            this.idCronograma = 0;
            this.nombre = null;
            this.fechaInicio = null;
            this.fechaFin = null;
            this.actividades = null;

            System.out.println("Cronograma eliminado exitosamente. Objeto actual limpiado.");
            return cronogramaEliminado;
        } else {
            System.out.println("ID no coincide. No se puede eliminar el cronograma.");
            return null;
        }
    }
}