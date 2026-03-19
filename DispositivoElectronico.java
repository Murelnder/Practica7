/**
 * @author Guillen Aviles Eduardo
 * @version 1.0
 *          Clase de DispositivoElectronico
 */
public class DispositivoElectronico {
    /** Atributo String modelo */
    private String modelo;
    /** Atributo String fabricante */
    private String fabricante;
    /** Atributo double ConsumoEnergeria */
    private double consumoEnergia;
    /** Atributo boolean encendio */
    private boolean encendido;

    /**
     * Constructor de la clase DispositivoElectronico.
     * 
     * @param modelo         El nombre del modelo.
     * @param fabricante     el nombre del fabricante.
     * @param consumoEnergia El consumo de energia.
     */
    public DispositivoElectronico(String modelo, String fabricante, double consumoEnergia) {
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.consumoEnergia = consumoEnergia;
        encendido = false;
    }

    /**
     * Método para cambiar el estado del dispositivo a encendido.
     */
    public void encender() {
        System.out.println("\nEncendiendo Sensor:" + modelo);
        encendido = true;
    }

    /**
     * Método para cambiar el estado del dispositivo a apagado.
     */
    public void apagar() {
        System.out.println("Apagando dispositivo " + modelo);
        encendido = false;
    }

    /**
     * Método que captura la información del dispositivo y su estado en una variable
     * String
     * 
     * @return Variable llamada cadena contiene la información que se captura
     */
    public String obtenerEstado() {
        String estado = encendido ? "Escendido" : "Apagado";
        String cadena;
        cadena = "Modelo:" + modelo + "\nFabricante:" + fabricante + "\nConsumo:" + consumoEnergia + "\nEstado:"
                + estado + "\n";
        return cadena;
    }
}