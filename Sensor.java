/**
 * Clase abstracta que representa un sensor genérico.
 * Hereda de DispositivoElectronico.
 */
public abstract class Sensor extends DispositivoElectronico {
    /** Unidad en la que mide el sensor (C, hPa, m/s^2). */
    public String unidadMedida;
    /** Indica si el sensor ya fue calibrado. */
    public boolean estaCalibrado;

    /**
     * Constructor de la clase Sensor.
     * Inicializa los atributos heredados y los propios.
     * 
     * @param modelo         El modelo del Sensor.
     * @param fabricante     El fabricante del Sensor.
     * @param consumoEnergia El consumo de Energia del Sensor.
     * @param unidadMedida   La unidad medida del Sensor.
     */
    public Sensor(String modelo, String fabricante, double consumoEnergia, String unidadMedida) {
        super(modelo, fabricante, consumoEnergia);
        this.unidadMedida = unidadMedida;
        this.estaCalibrado = false;
    }

    /**
     * Método que simula la calibración del sensor
     */
    public void calibrar() {
        System.out.println("Calibrando Sendor:");
        estaCalibrado = true;
    }

    /**
     * Método abstracto que debe ser implementado por las subclases
     * Cada tipo de sensor definirá cómo leer su valor
     */
    public abstract double leerValor();
}
