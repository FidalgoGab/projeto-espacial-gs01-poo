public class PropulsaoQuimica extends SistemaPropulsao {
    private double massaCombustivelKg;

    public PropulsaoQuimica(String tipoCombustivel, double massaCombustivelKg) {
        super(tipoCombustivel); // Chama o construtor de SistemaPropulsao
        this.massaCombustivelKg = massaCombustivelKg;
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
        double consumo = porcentagemPotencia * 2.5;
        if (massaCombustivelKg >= consumo) {
            massaCombustivelKg -= consumo;
            double empuxo = porcentagemPotencia * 15.0;
            System.out.println("Propulsão Química acelerando a " + porcentagemPotencia + "%. Empuxo gerado: " + empuxo + " kN. Combustível restante: " + massaCombustivelKg + " KG");
        } else {
            System.out.println("Propulsão Química falhou: Combustível insuficiente.");
        }
    }

    public double getMassaCombustivelKG() { return massaCombustivelKg; }
}