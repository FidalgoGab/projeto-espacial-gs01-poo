public class SensorRadiacao implements Sensor {
    private double nivelRadiacao;
    private final double LIMITE_SEGURO = 0.05;

    public SensorRadiacao(double nivelInicial) {
        this.nivelRadiacao = nivelInicial;
    }

    @Override
    public void inicializar() {
        System.out.println("Ligando sensor de radiação");
    }

    @Override
    public double lerDados() {
        return this.nivelRadiacao;
    }

    @Override
    public boolean verificarAlerta() {
        return this.nivelRadiacao > LIMITE_SEGURO;
    }

    @Override
    public String retornarTipo() {
        return "Radiação";
    }

    public void setNivelRadiacao(double novoNivel) {
        this.nivelRadiacao = novoNivel;
    }
}