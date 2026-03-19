import java.util.ArrayList;

/**
 * Clase principal del sistema de monitoreo de hardware.
 * 
 * Esta clase se encarga de probar la jerarquía de sensores
 * utilizando polimorfismo. Se crean distintos tipos de sensores,
 * se almacenan en una lista y se ejecutan sus métodos.
 * 
 * @author Guillen Aviles Eduardo.
 * @version 1.0
 */
public class SistemaMonitoreo {
    public static void main(String[] args) {
        ArrayList<Sensor> listaSensores = new ArrayList<>();
        listaSensores.add(new SensorTemperatura("PT100", "HoneyWell", 0.3));
        listaSensores.add(new SensorTemperatura("PT1000", "Bosch", 0.8));
        listaSensores.add(new SensorPresion("PRS100", "Siemens", 0.7));
        listaSensores.add(new SensorPresion("PRS200", "Honeywell", 0.8));
        listaSensores.add(new SensorAceleracion("ACC100", "Bosch", 0.9));
        listaSensores.add(new SensorAceleracion("ACC200", "Sony", 1.0));
        for (Sensor sensor : listaSensores) {
            sensor.encender();
            sensor.calibrar();
            double lectura = sensor.leerValor();
            System.out.println("Resultado: " + lectura);
            System.out.println();
        }
    }
}
