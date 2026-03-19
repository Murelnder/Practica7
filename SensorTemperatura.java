/**
 * Clase concreta que representa un sensor de temperatura.
 * Hereda de la clase abstracta Sensor.
 */
public class SensorTemperatura extends Sensor {
    /** Guarda el último valor de temperatura leído. */
    private double valorActual;

    /** Constructor de la clase. */
    public SensorTemperatura(String modelo, String fabricante, double consumoEnergia) {
        /**
         * Llama al constructor de la clase padre (Sensor).
         * Se define la unidad de medida como "C".
         */
        super(modelo, fabricante, consumoEnergia, "C");
    }

    // *Implementación del método abstracto leerValor()*/
    // *Valor actual toma un valor aletorio del 0 al 35*/
    public double leerValor() {
        valorActual = 20 + Math.random() * 15;
        System.out.println("Leyendo temperatura: " + valorActual + " " + unidadMedida);
        return valorActual;
    }
}