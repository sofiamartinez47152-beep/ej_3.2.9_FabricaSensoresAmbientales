public class Main {
    public static void main(String[] args) {
        System.out.println("\nPrueba 1: Sensor ModBus con dirección válida: ");
        CreadorSensor sensor1 = new CreadorModBus("0x04_Reg100");
        sensor1.inicializarDispositivo();

        System.out.println("\nPrueba 2: Sensor I2C con dirección inválida (Fallo de hardware simulado): ");
        CreadorSensor sensor2 = new CreadorI2C(0xFF); //Rango inválido
        sensor2.inicializarDispositivo();

        System.out.println("\nPrueba 3: Sensor SPI con pin correcto: ");
        CreadorSensor sensor3 = new CreadorSPI(10);
        sensor3.inicializarDispositivo();
    }
}