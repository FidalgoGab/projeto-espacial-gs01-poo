public class Satelite extends ComponenteEspacial{
    private double distanciaDaTerraEmKm;

    public Satelite(String id, String nome, double temperaturaCelcius, double distanciaDaTerraEmKm) {
        super(id, nome, temperaturaCelcius);
        this.distanciaDaTerraEmKm = distanciaDaTerraEmKm;
    }

    @Override
    public void realizarDiagnostico() {
        if(super.isStatus()){
            System.out.println("\n\n--- Iniciando Diagnóstico do Satélite ---");
            System.out.println("Distância da Terra: " + this.getDistanciaDaTerraEmKm() + "Km");
            System.out.println("Temperatura atual do sistema: " + super.getTemperaturaCelcius() + "°C");

            if (super.getTemperaturaCelcius() > 250) {
                System.out.println("ALERTA: Temperatura crítica detectada!");
                System.out.println("Status da missão: Comprometida.\n\n");
            } else {
                System.out.println("Status da missão: Dentro do esperado.\n\n");
            }
        } else {
            System.out.println("Componente desligado, não é possível fazer essa ação");
        }
    }

    public double getDistanciaDaTerraEmKm() { return distanciaDaTerraEmKm; }
    public void setDistanciaDaTerraEmKm(double distanciaDaTerraEmKm) { this.distanciaDaTerraEmKm = distanciaDaTerraEmKm; }
}
