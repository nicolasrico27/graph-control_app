import java.util.Date;

// Esta clase principal permite probar las otras clases

public class Main {
    public static void main(String[] args) {

        // Crea un administrador y hace el inicio de sesión
        Administrador admin = new Administrador(1, "AdminPrincipal", "1234");
        admin.iniciarSesion("AdminPrincipal", "1234");

        // Se crean dos usuarios
        Usuario usuario1 = admin.crearUsuario(101, "Carlos", "carlos@empresa.com", "dghy678", "Diseñador", "Diseño");
        Usuario usuario2 = admin.crearUsuario(102, "Fernando", "fernando@empresa.com", "xyz789", "Impresor", "Produccion");

        admin.listarUsuarios();

        // Enviar un mensaje entre usuarios
        System.out.println("\n--- COMUNICACIÓN ENTRE USUARIOS ---");
        Mensaje mensaje = new Mensaje(1, usuario1.getNombre(), usuario2.getNombre(), "Hola Fernando, me puedes confirmar el estado de la impresion.");
        mensaje.enviarMensaje();

        // Gestionar inventario
        System.out.println("\n--- GESTIÓN DE INVENTARIO ---");
        Inventario insumo = new Inventario(1, "Papel para Sublimado A4", 40, 5, "Sublimacion");
        insumo.verificarStock();
        insumo.agregarInsumo();
        insumo.generarAlerta();

        // Crear un cronograma
        System.out.println("\n--- CRONOGRAMA DE PROYECTO ---");
        Date fechaInicio = new Date();
        Date fechaFin = new Date(fechaInicio.getTime() + 2 * 24 * 60 * 60 * 1000); // +2 días
        Cronograma cronograma = new Cronograma(1, "Cronograma Restaurante las Brasas", fechaInicio, fechaFin, "Diseño, Impresion, Laminado, Entrega");
        cronograma.agregarCronograma();
        cronograma.generarAlerta();

        // Crear una cotización
        System.out.println("\n--- GESTIÓN DE COTIZACIONES ---");
        Cotizacion cotizacion = new Cotizacion(1, "Restaurante Las Brasas", "Impresion y laminado de menus", 40000.0, 25);
        cotizacion.agregarCotizacion();
        cotizacion.modificarCotizacion("Impresion y laminado de menu para pared", 60000.0, 2);
        cotizacion.aprobacion(1);

        // Gestionar archivos
        System.out.println("\n--- GESTIÓN DE ARCHIVOS ---");
        Archivo archivo = new Archivo(1, "MenuLasBrasas.pdf", "PDF", 50.4, "Restaurante las brasas");
        archivo.subirArchivo();
        archivo.descargarArchivo();
        archivo.eliminarArchivo(1);

        // Biblioteca de recursos
        System.out.println("\n--- BIBLIOTECA DE RECURSOS ---");
        BibliotecaRecursos recurso = new BibliotecaRecursos(1, "Plato", "Fotografia", "Licencia libre");
        recurso.agregarRecurso();
        recurso.buscarRecurso();
        recurso.eliminarRecurso(1);

        // Cerrar sesión
        System.out.println("\n--- CIERRE DE SESIÓN ---");
        admin.cerrarSesion();

        System.out.println("\n=== FIN DEL PROGRAMA ===");
    }
}
