package bancamovil.in;

public class Usuario {
    private String nombre;
    private String contrasena;
    private double saldo;
    private String moneda; // 🔹 nueva línea

    public Usuario(String nombre, String contrasena, double saldo, String moneda) {
        this.nombre = nombre;
        this.contrasena = contrasena;
        this.saldo = saldo;
        this.moneda = moneda;
    }

    public String getNombre() { return nombre; }
    public String getContrasena() { return contrasena; }
    public double getSaldo() { return saldo; }
    public String getMoneda() { return moneda; }

    public void setSaldo(double saldo) { this.saldo = saldo; }
    public void setMoneda(String moneda) { this.moneda = moneda; }
}
