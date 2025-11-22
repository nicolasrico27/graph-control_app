import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

 //Esta clase getiona los mensajes

 // Atributos
public class Mensaje {
    private int idMensaje;
    private String remitente;
    private String destinatario;
    private String contenido;
    private LocalDateTime fechaHora;

    // Constructor
    public Mensaje(int idMensaje, String remitente, String destinatario, String contenido) {
        this.idMensaje = idMensaje;
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.contenido = contenido;
        this.fechaHora = LocalDateTime.now();
    }

    // Getters y Setters
    public int getIdMensaje() {
        return idMensaje;
    }

    public void setIdMensaje(int idMensaje) {
        this.idMensaje = idMensaje;
    }

    public String getRemitente() {
        return remitente;
    }

    public void setRemitente(String remitente) {
        this.remitente = remitente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    // Métodos

    // Enviar mensaje
    public void enviarMensaje() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("Mensaje enviado");
        System.out.println("De: " + remitente);
        System.out.println("Para: " + destinatario);
        System.out.println("Contenido: " + contenido);
        System.out.println("Fecha y hora: " + fechaHora.format(formato));
    }

    // Leer mensaje
    public void leerMensaje() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("Leyendo mensaje...");
        System.out.println("ID: " + idMensaje);
        System.out.println("De: " + remitente);
        System.out.println("Para: " + destinatario);
        System.out.println("Contenido: " + contenido);
        System.out.println("Fecha y hora de envío: " + fechaHora.format(formato));
    }

    // Se elimina mensaje y se crea un registro por seguridad
    public Mensaje eliminarMensaje(int idMensaje) {
        System.out.println("Intentando eliminar mensaje con ID: " + idMensaje);
        if (this.idMensaje == idMensaje) {
            System.out.println("ID coincidente. Eliminando mensaje");
            Mensaje mensajeEliminado = new Mensaje(this.idMensaje, this.remitente, this.destinatario, this.contenido);

            this.idMensaje = 0;
            this.remitente = null;
            this.destinatario = null;
            this.contenido = null;
            this.fechaHora = LocalDateTime.now();

            System.out.println("Mensaje eliminado exitosamente");
            return mensajeEliminado;
        } else {
            System.out.println("ID no coincide. No se puede eliminar el mensaje.");
            return null;
        }
    }
}