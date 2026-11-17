public class CreadorSPI extends CreadorSensor{
    private int pinCS;
    public CreadorSPI(int pinCS){
        this.pinCS = pinCS;
    }
    @Override
    public SensorIoT crearSensor() throws Exception{
        return new SensorSPI(pinCS);
    }
}