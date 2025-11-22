import java.util.ArrayList;
import java.util.List;

// Esta clase define al Administrador y hereda de Usuario

public class Administrador extends Usuario {
    private int idAdmin;
    private String nombre;
    private String contrasena;

    private List<Usuario> listaUsuarios;
    private List<Proyecto> proyectos;
    private List<Archivo> archivos;
    private List<Inventario> inventarioLista;
    private List<Cotizacion> cotizaciones;

    // Constructor
    public Administrador(int idAdmin, String nombre, String contraseña) {
        super(idAdmin, nombre, null, contraseña, "Administrador", "Administración");
        this.nombre = nombre;
        this.contrasena = contraseña;
        this.listaUsuarios = new ArrayList<>();
        this.proyectos = new ArrayList<>();
        this.archivos = new ArrayList<>();
        this.inventarioLista = new ArrayList<>();
        this.cotizaciones = new ArrayList<>();
    }

    // Getters y Setters
    public int getIdAdmin() {
        return idAdmin;
    }

    public void setIdAdmin(int idAdmin) {
        this.idAdmin = idAdmin;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    // Métodos

    // Inicia sesion
    @Override
    public boolean iniciarSesion(String nombre, String contraseña) {
        if (this.nombre.equals(nombre) && this.contraseña.equals(contraseña)) {
            sesionActiva = true;
            System.out.println("Inicio de sesión exitoso como Administrador. Bienvenido, " + nombre + "!");
            return true;
        } else {
            System.out.println("Error: Credenciales de administrador incorrectas.");
            return false;
        }
    }

    // Cerrar sesion
    @Override
    public void cerrarSesion() {
        if (sesionActiva) {
            sesionActiva = false;
            System.out.println("El administrador " + nombre + " ha cerrado sesión correctamente.");
        } else {
            System.out.println("No hay sesión activa para cerrar.");
        }
    }

    // Crear un nuevo usuario
    public Usuario crearUsuario(int id, String nombre, String correo, String contraseña, String cargo, String area) {
        Usuario nuevo = new Usuario(id, nombre, correo, contraseña, cargo, area);
        listaUsuarios.add(nuevo);
        System.out.println("Usuario creado exitosamente: " + nombre);
        return nuevo;
    }

    // Eliminar usuario por nombre
    public boolean eliminarUsuario(String nombre) {
        for (Usuario u : listaUsuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                listaUsuarios.remove(u);
                System.out.println("Usuario eliminado exitosamente: " + nombre);
                return true;
            }
        }
        System.out.println("Usuario no encontrado: " + nombre);
        return false;
    }

    // Lista de todos los usuarios
    public void listarUsuarios() {
        System.out.println("\n--- Lista de usuarios registrados ---");
        if (listaUsuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
        } else {
            for (Usuario u : listaUsuarios) {
                System.out.println("• " + u.getNombre() + " (" + u.getCargo() + " - " + u.getArea() + ")");
            }
        }
    }

    // Buscar un usuario específico
    public Usuario buscarUsuario(String nombre) {
        for (Usuario u : listaUsuarios) {
            if (u.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Usuario encontrado: " + u.getNombre());
                return u;
            }
        }
        System.out.println("Usuario no encontrado: " + nombre);
        return null;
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
}