public interface SensorIoT {
    void conectar() throws Exception; //Contrato que puede lanzar excepciones de hardware
    String obtenerEstado(); //Devuelve métricas del estado operativo inicial
}