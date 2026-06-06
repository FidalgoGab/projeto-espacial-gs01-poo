public class SensorTemperatura implements Sensor {
    private double temperaturaAtualCelcius;
    private final double LIMITE_MAXIMO_CELCIUS = 150.0;

    public SensorTemperatura(double temperaturaInicialCelcius) {
        this.temperaturaAtualCelcius = temperaturaInicialCelcius;
    }

    @Override
    public void inicializar() {
        System.out.println("Ligando sensor de temperatura");
    }

    @Override
    public double lerDados() {
        return this.temperaturaAtualCelcius;
    }

    @Override
    public boolean verificarAlerta() {
        return this.temperaturaAtualCelcius > LIMITE_MAXIMO_CELCIUS;
    }

    @Override
    public String retornarTipo() {
        return "Temperatura";
    }

    public void setTemperaturaAtualCelcius(double novaTemperaturaCelcius) {
        this.temperaturaAtualCelcius = novaTemperaturaCelcius;
    }
}