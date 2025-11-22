import java.time.LocalDateTime;

// Esta clase sirve para gestionar las cotizaciones realizadas

// Atributos
public class Cotizacion {
    public enum EstadoCotizacion {
        BORRADOR,
        ENVIADA,
        ACEPTADA
    }

    private int idCotizacion;
    private String cliente;
    private String producto;
    private double precio;
    private int cantidad;
    private EstadoCotizacion estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    // Constructores
    public Cotizacion() {
        this.estado = EstadoCotizacion.BORRADOR;
        this.fechaCreacion = LocalDateTime.now();
        this.fechaActualizacion = this.fechaCreacion;
    }

    public Cotizacion(int idCotizacion, String cliente, String producto, double precio, int cantidad) {
        this.idCotizacion = idCotizacion;
        this.cliente = cliente;
        this.producto = producto;
        this.precio = precio;
        this.cantidad = cantidad;
        this.estado = EstadoCotizacion.BORRADOR;
        this.fechaCreacion = LocalDateTime.now();
        this.fechaActualizacion = this.fechaCreacion;
        validar();
    }

    // Getters y Setters
    public int getIdCotizacion() {
        return idCotizacion;
    }

    public void setIdCotizacion(int idCotizacion) {
        this.idCotizacion = idCotizacion;
        tocar();
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
        tocar();
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
        tocar();
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
        tocar();
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        tocar();
    }

    public EstadoCotizacion getEstado() {
        return estado;
    }

    public void setEstado(EstadoCotizacion estado) {
        this.estado = estado;
        tocar();
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    // Utilidades
    public double calcularTotal() {
        return precio * cantidad;
    }

    private void validar() {
        if (cliente == null || cliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }
        if (producto == null || producto.trim().isEmpty()) {
            throw new IllegalArgumentException("El producto es obligatorio");
        }
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0");
        }
    }

    private void tocar() {
        this.fechaActualizacion = LocalDateTime.now();
    }

    // Métodos pendiente implementar la generacion de un pdf de la cotizacion

    // Se genera una nueva cotizacion
    public Cotizacion agregarCotizacion() {
        validar();
        this.estado = EstadoCotizacion.ENVIADA;
        tocar();
        System.out.println("Cotización creada/agregada con los siguientes datos:");
        System.out.println("ID: " + this.idCotizacion);
        System.out.println("Cliente: " + this.cliente);
        System.out.println("Producto: " + this.producto);
        System.out.println("Precio: " + this.precio);
        System.out.println("Cantidad: " + this.cantidad);
        System.out.println("Total: " + calcularTotal());
        System.out.println("Estado: " + this.estado);
        System.out.println("Fecha creación: " + this.fechaCreacion);
        System.out.println("Fecha actualización: " + this.fechaActualizacion);

        return new Cotizacion(this.idCotizacion, this.cliente, this.producto, this.precio, this.cantidad);
    }
    // Modifica datos de una cotizacion
    public Cotizacion modificarCotizacion(String nuevoProducto, double nuevoPrecio, int nuevaCantidad) {
        this.producto = nuevoProducto;
        this.precio = nuevoPrecio;
        this.cantidad = nuevaCantidad;
        validar();
        tocar();
        System.out.println("Cotización modificada con los siguientes datos:");
        System.out.println("ID: " + this.idCotizacion);
        System.out.println("Cliente: " + this.cliente);
        System.out.println("Producto: " + this.producto);
        System.out.println("Precio: " + this.precio);
        System.out.println("Cantidad: " + this.cantidad);
        System.out.println("Total: " + calcularTotal());
        System.out.println("Estado: " + this.estado);
        System.out.println("Fecha creación: " + this.fechaCreacion);
        System.out.println("Fecha actualización: " + this.fechaActualizacion);

        return new Cotizacion(this.idCotizacion, this.cliente, this.producto, this.precio, this.cantidad);
    }
    // Pendiente
    public void generarPDF() {
        System.out.println("Generando PDF de cotización " + idCotizacion + " para cliente " + cliente +
                ". Total: " + calcularTotal() + ". Estado: " + estado);
    }
    // Archiva una cotizacion
    public Cotizacion aprobacion(int idCotizacion) {
        System.out.println("Intentando aprobar cotización con ID: " + idCotizacion);
        if (this.idCotizacion == idCotizacion) {
            System.out.println("ID coincidente. Aprobando cotización " + this.idCotizacion);
            this.estado = EstadoCotizacion.ACEPTADA;
            this.fechaActualizacion = LocalDateTime.now();
            System.out.println("Cotización aprobada exitosamente:");
            System.out.println("ID: " + this.idCotizacion);
            System.out.println("Cliente: " + this.cliente);
            System.out.println("Producto: " + this.producto);
            System.out.println("Precio: " + this.precio);
            System.out.println("Cantidad: " + this.cantidad);
            System.out.println("Total: " + calcularTotal());
            System.out.println("Estado: " + this.estado);
            return new Cotizacion(this.idCotizacion, this.cliente, this.producto, this.precio, this.cantidad);
        } else {
            System.out.println("ID no coincide. No se puede aprobar la cotización.");
            return null;
        }
    }
}