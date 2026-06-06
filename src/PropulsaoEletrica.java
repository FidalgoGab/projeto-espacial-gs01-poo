public class PropulsaoEletrica extends SistemaPropulsao {
    private double energiaKwDisponivel;

    public PropulsaoEletrica(String tipoCombustivel, double energiaKwDisponivel) {
        super(tipoCombustivel);
        this.energiaKwDisponivel = energiaKwDisponivel;
    }

    // Sobrescrevendo o metodo acelerar
    @Override
    public void acelerar(double porcentagemPotencia) throws Exception {
        if (porcentagemPotencia < 0 || porcentagemPotencia > 100) {
            throw new Exception("Potência inválida. Deve ser de 0 a 100.");
        }
        if (!super.isMotorAtivo()) {
            super.ligarSistema();
        }
        double consumo = porcentagemPotencia * 0.3;
        if (energiaKwDisponivel >= consumo) {
            energiaKwDisponivel -= consumo;
            double empuxo = porcentagemPotencia * 2.0;
            System.out.println("Propulsão Elétrica acelerando a " + porcentagemPotencia + "%. Empuxo gerado: " + empuxo + " kN. Energia restante: " + energiaKwDisponivel + " kW");
        } else {
            System.out.println("Propulsão Elétrica falhou: Energia insuficiente.");
        }
    }

    public double getEnergiaKwDisponivel() { return energiaKwDisponivel; }
}