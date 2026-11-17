public class SensorModBus implements SensorIoT{
    private String direccionMemoria;
    private String estado = "Desconectado";

    public SensorModBus(String direccionMemoria){
        this.direccionMemoria = direccionMemoria;
    }
    @Override
    public void conectar() throws Exception{
        if(direccionMemoria == null || direccionMemoria.trim().isEmpty()){
            throw new Exception("Dirección de memoria ModBus inválida o nula.");
        }
        System.out.println("Configurando puerto serie y leyendo dirección ModBus: " +direccionMemoria);
        this.estado = "Activo (ModBus - 9600 baudios)";
    }
    @Override
    public String obtenerEstado(){
        return estado;
    }
}