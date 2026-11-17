public abstract class CreadorSensor{
    public abstract SensorIoT crearSensor() throws Exception; //Metodo fábrica
    //Lógica central con manejo robusto de excepciones ante fallos de hardware
    public void inicializarDispositivo(){
        try{
            System.out.println("Iniciando secuencia de arranque en el bus de hardware...");
            SensorIoT sensor = crearSensor(); //Pide el sensor a la fábrica correspondiente
            sensor.conectar(); //Intenta conectar validando parámetros y memoria
            System.out.println("Métrica inicial registrada: " +sensor.obtenerEstado());
        }catch(Exception e){
            System.out.println("Fallo crítico en puerto de hardware: " +e.getMessage());
        }
    }
}