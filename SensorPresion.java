/**
 * Clase concreta que representa un sensor de presion.
 * Hereda de la clase abstracta Sensor.
 */
public class SensorPresion extends Sensor {
    /** Guarda el último valor de temperatura leído. */
    private double valorActual;

    /** Constructor de la clase. */
    public SensorPresion(String modelo, String fabricante, double consumoEnergia) {
        /**
         * Llama al constructor de la clase padre (Sensor).
         * Se define la unidad de medida como "hPa".
         */
        super(modelo, fabricante, consumoEnergia, "hPa");
    }

    // *Implementación del método abstracto leerValor()*/
    // *Valor actual toma un valor aletorio del 900 al 1100*/
    public double leerValor() {
        valorActual = 900 + Math.random() * 200;
        System.out.println("Leyendo presión: " + valorActual + " " + unidadMedida);
        return valorActual;
    }
}
