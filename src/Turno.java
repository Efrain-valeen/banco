public class Turno {
    private int numero;
    private String nombreCliente;

    public Turno(int numero, String nombreCliente) {
        this.numero = numero;
        this.nombreCliente = nombreCliente;
    }

    public int getNumero() {
        return numero;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    @Override
    public String toString() {
        return "Turno #" + numero + " - Cliente: " + nombreCliente;
    }
}