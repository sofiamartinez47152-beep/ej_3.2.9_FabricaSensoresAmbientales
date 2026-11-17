public class CreadorModBus extends CreadorSensor{
    private String direccion;
    public CreadorModBus(String direccion){
        this.direccion = direccion;
    }
    @Override
    public SensorIoT crearSensor() throws Exception{
        return new SensorModBus(direccion); //Pasa los parámetros de memoria al producto
    }
}