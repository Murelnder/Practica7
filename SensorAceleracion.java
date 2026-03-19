/**
 * Clase concreta que representa un sensor de Aceleracion.
 * Hereda de la clase abstracta Sensor.
 */
public class SensorAceleracion extends Sensor {
    // *Double valor del eje x.*/
    private double valorEjeX;
    // *Double valor del eje y.*/
    private double valorEjeY;
    // *Double valor del eje z.*/
    private double valorEjeZ;
    // *Double valor del resultado.*/
    private double resultado;

    /** Constructor de la clase. */
    public SensorAceleracion(String modelo, String fabricante, double consumoEnergia) {
        /**
         * Llama al constructor de la clase padre (Sensor).
         * Se define la unidad de medida como "m/s^2".
         */
        super(modelo, fabricante, consumoEnergia, "m/s^2");
    }

    // *Implementación del método abstracto leerValor()*/
    // *Los valores EjeX,EjeY y EjeZ: toma un valor aletorio del 0 al 50*/
    public double leerValor() {
        valorEjeX = Math.random() * 50;
        valorEjeY = Math.random() * 50;
        valorEjeZ = Math.random() * 50;
        resultado = Math.sqrt(valorEjeX * valorEjeX + valorEjeY * valorEjeY + valorEjeZ * valorEjeZ);
        System.out.println("Magnitud: " + resultado + " " + unidadMedida);
        return resultado;
    }
}
