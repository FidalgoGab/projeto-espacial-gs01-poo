public class SensorPressao implements Sensor {
    private double pressaoPascal;
    private final double LIMITE_MINIMO_SEGURO_PASCAL = 90000.0;

    public SensorPressao(double pressaoInicialPascal) {
        this.pressaoPascal = pressaoInicialPascal;
    }

    @Override
    public void inicializar() {
        System.out.println("Ligando sensor de pressão");
    }

    @Override
    public double lerDados() {
        return this.pressaoPascal;
    }

    @Override
    public boolean verificarAlerta() {
        // Alerta se a pressão cair abaixo do limite seguro
        return this.pressaoPascal < LIMITE_MINIMO_SEGURO_PASCAL;
    }

    @Override
    public String retornarTipo() {
        return "Pressão";
    }

    public void setPressaoPascal(double novaPressaoPascal) {
        this.pressaoPascal = novaPressaoPascal;
    }
}