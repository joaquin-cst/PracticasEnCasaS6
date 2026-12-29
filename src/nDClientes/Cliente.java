package nDClientes;

public class Cliente {
    private String identificacion;
    private String nombre;
    private double totalCompras;
    private boolean activo;

    public Cliente(String identificacion, String nombre, double totalCompras, boolean activo) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.totalCompras = totalCompras;
        this.activo = activo;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public double getTotalCompras() {
        return totalCompras;
    }

    public boolean isActivo() {
        return activo;
    }

    public String mostrarInformacion() {
        String estado = activo ? "Activo" : "Inactivo";
        return identificacion + " - " + nombre + " - $" + totalCompras + " - " + estado;
    }
}
