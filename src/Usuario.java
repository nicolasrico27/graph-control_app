import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// Esta clase define los usuarios del sistema

//Atributos
public class Usuario {
    protected int idUsuario;
    protected String nombre;
    protected String correo;
    protected String contraseña;
    protected String cargo;
    protected String area;
    protected boolean sesionActiva;

    private List<Proyecto> proyectos;
    private List<Archivo> archivos;
    private List<Inventario> inventarioLista;
    private List<Cotizacion> cotizaciones;
    protected List<Mensaje> mensajesEnviados;
    protected List<Mensaje> mensajesRecibidos;

    public Usuario(int idUsuario, String nombre, String correo, String contraseña, String cargo, String area) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.cargo = cargo;
        this.area = area;
        this.sesionActiva = false;
        this.mensajesEnviados = new ArrayList<>();
        this.mensajesRecibidos = new ArrayList<>();
        this.proyectos = new ArrayList<>();
        this.archivos = new ArrayList<>();
        this.inventarioLista = new ArrayList<>();
        this.cotizaciones = new ArrayList<>();
    }

    // Getters y Setters
    public int getIdAdmin() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    // Métodos

    // Revisa si la sesion esta activa
    public boolean isSesionActiva() {
        return sesionActiva;
    }

    // Inicia sesion en la aplicacion
    public boolean iniciarSesion(String nombre, String contraseña) {
        if (this.nombre.equals(nombre) && this.contraseña.equals(contraseña)) {
            sesionActiva = true;
            System.out.println("Inicio de sesión exitoso. Bienvenido, " + nombre + " (" + cargo + ")");
            return true;
        } else {
            System.out.println("Error: Credenciales incorrectas para el usuario " + nombre);
            return false;
        }
    }

    // Cierra sesion en la aplicacion
    public void cerrarSesion() {
        if (sesionActiva) {
            sesionActiva = false;
            System.out.println("Sesión cerrada correctamente. Hasta pronto, " + nombre + "!");
        } else {
            System.out.println("No hay una sesión activa para cerrar.");
        }
    }

    public void mostrarInformacion() {
        System.out.println("Información del usuario:");
        System.out.println("ID: " + idUsuario);
        System.out.println("Nombre: " + nombre);
        System.out.println("Correo: " + (correo != null ? correo : "No registrado"));
        System.out.println("Cargo: " + cargo);
        System.out.println("Área: " + area);
        System.out.println("Sesión activa: " + (sesionActiva ? "Sí" : "No"));
    }

    // Metodos de otras clases
    public void agregarProyecto(Proyecto proyecto) {
        this.proyectos.add(proyecto);
    }

    public void subirArchivo(Archivo archivo) {
        this.archivos.add(archivo);
    }

    public void agregarInventario(Inventario inventario) {
        this.inventarioLista.add(inventario);
    }

    public void agregarCotizacion(Cotizacion cotizacion) {
        this.cotizaciones.add(cotizacion);
    }

    // Métodos de mensajes
    public void enviarMensaje(Usuario destinatario, int idMensaje, String contenido) {
        if (!sesionActiva) {
            System.out.println("No se puede enviar mensaje. Inicia sesión primero.");
            return;
        }

        Mensaje nuevoMensaje = new Mensaje(idMensaje, this.nombre, destinatario.getNombre(), contenido );
        mensajesEnviados.add(nuevoMensaje);
        destinatario.recibirMensaje(nuevoMensaje);

        System.out.println("Mensaje enviado de " + this.nombre + " a " + destinatario.getNombre());
    }

    protected void recibirMensaje(Mensaje mensaje) {
        mensajesRecibidos.add(mensaje);
        System.out.println(this.nombre + " ha recibido un nuevo mensaje de " + mensaje.getRemitente());
    }

    public void verMensajesRecibidos() {
        System.out.println("\n Mensajes recibidos por " + nombre + ":");
        if (mensajesRecibidos.isEmpty()) {
            System.out.println("No tienes mensajes nuevos.");
        } else {
            for (Mensaje m : mensajesRecibidos) {
                m.leerMensaje();
                System.out.println("--------------------------");
            }
        }
    }

    public void verMensajesEnviados() {
        System.out.println("\n Mensajes enviados por " + nombre + ":");
        if (mensajesEnviados.isEmpty()) {
            System.out.println("No has enviado mensajes.");
        } else {
            for (Mensaje m : mensajesEnviados) {
                m.leerMensaje();
                System.out.println("--------------------------");
            }
        }
    }
}