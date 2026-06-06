public interface Sensor {
    public abstract void inicializar();
    public abstract double lerDados();
    public abstract boolean verificarAlerta();
    public abstract String retornarTipo();
}