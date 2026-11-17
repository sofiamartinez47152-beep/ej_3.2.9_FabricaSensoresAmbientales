public class SensorSPI implements SensorIoT{
    private int pinChipSelect;
    private String estado = "Desconectado";

    public SensorSPI(int pinChipSelect){
        this.pinChipSelect = pinChipSelect;
    }
    @Override
    public void conectar() throws Exception{
        if(pinChipSelect < 1 || pinChipSelect > 50){
            throw new Exception("Pin Chip Select (CS) SPI inválido.");
        }
        System.out.println("Configurando bus SPI de alta velocidad en pin CS: " +pinChipSelect);
        this.estado = "Activo (SPI Master 8MHz)";
    }
    @Override
    public String obtenerEstado(){
        return estado;
    }
}