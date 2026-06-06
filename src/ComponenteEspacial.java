public abstract class ComponenteEspacial {
    private String id;
    private String nome;
    private boolean status; // true para ligado, false para desligado
    private double temperaturaCelcius;

    public ComponenteEspacial(String id, String nome, double temperaturaCelcius) {
        this.id = id;
        this.nome = nome;
        this.status = false; //componente começa desligado por padrão
        this.temperaturaCelcius = temperaturaCelcius;
    }

    public String getId() { return this.id; }
    public String getNome() { return this.nome; }
    public boolean isStatus() { return this.status; }
    public double getTemperaturaCelcius() { return this.temperaturaCelcius; }
    public void setNome(String nome) { this.nome = nome; }
    public void setTemperaturaCelcius(double temperatura) { this.temperaturaCelcius = temperatura; }

    // Métodos concretos
    public void ligar() {
        if (!this.status) {
            this.status = true;
            System.out.println(nome + " (ID: " + id + ") foi ligado.");
        } else {
            System.out.println(nome + " já está ligado.");
        }
    }

    public void desligar() {
        if (this.status) {
            this.status = false;
            System.out.println(nome + " (ID: " + id + ") foi desligado.");
        } else {
            System.out.println(nome + " já está desligado.");
        }
    }

    //Metodo abstrato
    public abstract void realizarDiagnostico();
}
