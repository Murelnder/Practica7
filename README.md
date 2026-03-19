 #Práctica 7 “Herencia”
# Estudiante: Guillen Aviles Eduardo 
# Matricula: 1180209
# Lab: Programacion Orientada a Objetos
Este es el documento markdown, README.ms donde vienen las instrucciones de ejecución y descripción de programa.

## 📋 Requisitos
- Java JDK 17 o superior

# Descripción:
Se requiere desarrollar la lógica central para un Sistema de Monitoreo de Hardware Distribuido (SMHD). Este sistema debe ser capaz de gestionar y leer datos de diversos sensores instalados en una red de dispositivos.

Todos los sensores son, en esencia, Dispositivos Electrónicos, pero cada uno tiene una función de medición única (temperatura, presión, aceleración, etc.). Se debe asegurar que cualquier nuevo sensor que se añada al sistema cumpla con una estructura básica común.

- DispositivoElectronico-
Base de cualquier componente del sistema.

- Sensor-
Hereda de DispositivoElectronico y define características comunes de los sensores.

- SensorTemperatura-
Genera valores entre 20°C y 35°C

- SensorPresion-
Genera valores entre 900 hPa y 1100 hPa

- SensorAceleracion-
Genera valores en los ejes X, Y, Z
Calcula la magnitud del vector de aceleración

- SistemaMonitoreo-
Clase main donde se simula los sensores.

# Contenido: 
DispositivoElectronico.java
Sensor.java
SensorTemperatura.java
SensorPresion.java
SensorAceleracion.java
SistemaMonitoreo.java
# Instrucciones de ejecución
En tu ruta, ve al archivo SistemaMonitoreo.java complia y corre este archivo para correr el programa. 

# Documentación
En la ruta: /doc/

Aquí puedes encontrar toda la documentación relacionado con el programa. 
