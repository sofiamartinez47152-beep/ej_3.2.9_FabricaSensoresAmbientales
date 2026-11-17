public class SensorI2C implements SensorIoT {
    private int direccionHex;
    private String estado = "Desconectado";

    public SensorI2C(int direccionHex){
        this.direccionHex = direccionHex;
    }
    @Override
    public void conectar() throws Exception{
        if(direccionHex < 0x00 || direccionHex > 0x7F){
            throw new Exception("Dirección I2C fuera del rango válido (0x00 - 0x7F).");
        }
        System.out.println("Inicializando bus I2C en dirección: 0x" +Integer.toHexString(direccionHex));
        this.estado = "Activo (I2C Fast Mode 400kHz)";
    }
    @Override
    public String obtenerEstado(){
        return estado;
    }
}