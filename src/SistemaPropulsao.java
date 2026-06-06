public abstract class SistemaPropulsao {
    private final String tipoCombustivel;
    private boolean motorAtivo;

    public SistemaPropulsao(String tipoCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
        this.motorAtivo = false;
    }

    public void ligarSistema() {
        this.motorAtivo = true;
        System.out.println("Sistema de propulsão ativado. Combustível pronto: " + tipoCombustivel);
    }

    public void desligarSistema() {
        this.motorAtivo = false;
        System.out.println("Sistema de propulsão desativado.");
    }

    public abstract void acelerar(double porcentagemPotencia) throws Exception;

    public String getTipoCombustivel() { return tipoCombustivel; }
    public boolean isMotorAtivo() { return motorAtivo; }
}