
// Esta clase sirve para gestionar el inventario

//Atributos
public class Inventario {
    private int idInventario;
    private String nombre;
    private int cantidad;
    private int stockMinimo;
    private String tipo;

    // Constructor
    public Inventario(int idInventario, String nombre, int cantidad, int stockMinimo, String tipo) {
        this.idInventario = idInventario;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.stockMinimo = stockMinimo;
        this.tipo = tipo;
    }

    // Getters y Setters
    public int getIdInventario() {
        return idInventario;
    }

    public void setIdInventario(int idInventario) {
        this.idInventario = idInventario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Métodos

    // Agrega un insumo al inventario
    public Inventario agregarInsumo() {
        System.out.println("Agregando insumo al inventario");
        this.cantidad++;
        System.out.println("Datos actuales del inventario:");
        System.out.println("ID: " + this.idInventario);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Cantidad: " + this.cantidad);
        System.out.println("Stock mínimo: " + this.stockMinimo);
        System.out.println("Tipo: " + this.tipo);
        return new Inventario(this.idInventario, this.nombre, this.cantidad, this.stockMinimo, this.tipo);
    }
    // Elimina un insumo del inventario
    public Inventario eliminarInsumo(int idInventario) {
        System.out.println("Intentando eliminar insumo del inventario con ID: " + idInventario);
        if (this.idInventario == idInventario) {
            System.out.println("ID coincidente. Eliminando insumo y limpiando inventario " + this.idInventario);
            Inventario inventarioEliminado = new Inventario(this.idInventario, this.nombre, this.cantidad, this.stockMinimo, this.tipo);

            this.idInventario = 0;
            this.nombre = null;
            this.cantidad = 0;
            this.stockMinimo = 0;
            this.tipo = null;

            System.out.println("Inventario eliminado exitosamente. Objeto actual limpiado.");
            return inventarioEliminado;
        } else {
            System.out.println("ID no coincide. No se puede eliminar el inventario.");
            return null;
        }
    }
    // Actualiza la cantidad de un insumo en el inventario
    public Inventario actualizarCantidad(int nuevaCantidad) {
        this.cantidad = nuevaCantidad;
        System.out.println("Cantidad actualizada. Datos del inventario:");
        System.out.println("ID: " + this.idInventario);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Cantidad: " + this.cantidad);
        System.out.println("Stock mínimo: " + this.stockMinimo);
        System.out.println("Tipo: " + this.tipo);
        return new Inventario(this.idInventario, this.nombre, this.cantidad, this.stockMinimo, this.tipo);
    }
    // Verifica la cantidad en stock
    public void verificarStock() {
        if (this.cantidad <= this.stockMinimo) {
            System.out.println("Alerta: Stock bajo para " + nombre + ". Cantidad actual: " + this.cantidad + ", Stock mínimo: " + this.stockMinimo);
        } else {
            System.out.println("Stock suficiente para " + nombre + ". Cantidad actual: " + this.cantidad + ", Stock mínimo: " + this.stockMinimo);
        }
    }
    // Genera un alerta en caso de que hayan pocas existencias de un insumo
    public void generarAlerta() {
        System.out.println("Generando alerta de stock para " + nombre);
        int diferencia = this.cantidad - this.stockMinimo;

        if (this.cantidad <= this.stockMinimo) {
            System.out.println("ALERTA CRÍTICA: Stock por debajo del mínimo. Cantidad: " + this.cantidad + ", Mínimo: " + this.stockMinimo);
        } else if (diferencia <= 2) {
            System.out.println("ALERTA: Stock muy cerca del mínimo. Cantidad: " + this.cantidad + ", Mínimo: " + this.stockMinimo + " (diferencia: " + diferencia + ")");
        } else {
            System.out.println("Stock en niveles normales. Cantidad: " + this.cantidad + ", Mínimo: " + this.stockMinimo);
        }
    }
}