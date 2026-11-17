public class CreadorI2C extends CreadorSensor{
    private int direccionHex;
    public CreadorI2C(int direccionHex){
        this.direccionHex = direccionHex;
    }
    @Override
    public SensorIoT crearSensor() throws Exception{
        return new SensorI2C(direccionHex);
    }
}