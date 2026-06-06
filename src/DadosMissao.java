import javax.management.BadAttributeValueExpException;

public class DadosMissao {
    private String idMissao;
    private double distanciaDestinoKm;
    // Atributos sensíveis/protegidos
    private String coordenadasDestino;
    private String codigoDeAcessoSecreto;
    private double nivelCombustivel = 100.0;
    private String trajetoria = "Não informada";
    private int numTripulantes;

    public DadosMissao(String idMissao, double distanciaDestinoKm, String coordenadasDestino, String codigoDeAcessoInicial) throws BadAttributeValueExpException {
        this.idMissao = idMissao;
        setDistanciaDestinoKm(distanciaDestinoKm);
        this.coordenadasDestino = coordenadasDestino;
        this.codigoDeAcessoSecreto = codigoDeAcessoInicial;
        this.numTripulantes = 0;
    }

    public String getIdMissao() {
        return idMissao;
    }

    public void setIdMissao(String idMissao) throws BadAttributeValueExpException {
        if (!idMissao.trim().isEmpty()) {
            this.idMissao = idMissao;
        } else {
            throw new BadAttributeValueExpException("O ID da missão não pode ser vazio.");
        }
    }

    public double getDistanciaDestinoKM() {
        return distanciaDestinoKm;
    }

    public void setDistanciaDestinoKm(double distanciaDestinoKm) throws BadAttributeValueExpException {
        if (distanciaDestinoKm >= 0) {
            this.distanciaDestinoKm = distanciaDestinoKm;
        } else {
            throw new BadAttributeValueExpException("A distância para o destino não pode ser negativa (" + distanciaDestinoKm + " Km rejeitado).");
        }
    }

    // O acesso às coordenadas exige a senha atual da missão
    public String getCoordenadasDestino(String codigoDeVerificacao) throws Exception  {
        if (autenticar(codigoDeVerificacao)) {
            return this.coordenadasDestino;
        } else {
            throw new Exception("Código de acesso inválido!");
        }
    }

    // Alterar as coordenadas exige a senha atual da missão e validação do texto
    public void setCoordenadasDestino(String novasCoordenadas, String codigoDeVerificacao) throws Exception {
        if (!autenticar(codigoDeVerificacao)) {
            throw new Exception("Código de acesso inválido. Impossível alterar coordenadas.");
        }

        if (novasCoordenadas != null && !novasCoordenadas.trim().isEmpty()) {
            this.coordenadasDestino = novasCoordenadas;
            System.out.println("Coordenadas atualizadas com sucesso.");
        } else {
            throw new BadAttributeValueExpException("As novas coordenadas não podem estar vazias.");
        }
    }

    public void alterarCodigoDeAcesso(String codigoAntigo, String novoCodigo) throws Exception {
        if (!autenticar(codigoAntigo)) {
            throw new Exception("Código atual incorreto. Impossível redefinir a senha.");
        }

        if (novoCodigo != null && novoCodigo.length() >= 6) {
            this.codigoDeAcessoSecreto = novoCodigo;
            System.out.println("Código de acesso da missão atualizado com sucesso.");
        } else {
            throw new Exception("O novo código deve ter pelo menos 6 caracteres.");
        }
    }


    // Metodo para centralizar a lógica de verificação de segurança
    private boolean autenticar(String codigoParaTestar) {
        return this.codigoDeAcessoSecreto.equals(codigoParaTestar);
    }

    public double getNivelCombustivel() {
        return this.nivelCombustivel;
    }

    public void setNivelCombustivel(double nivelCombustivel) throws Exception {
        if (nivelCombustivel < 0 || nivelCombustivel > 100) {
            throw new Exception("Nível de combustível deve ser de 0 a 100.");
        }
        this.nivelCombustivel = nivelCombustivel;
        if (this.nivelCombustivel < 20.0) {
            System.out.println("ALERTA: Nível de combustível baixo (" + this.nivelCombustivel + "%).");
        }
    }

    public String getTrajetoria() {
        return this.trajetoria;
    }

    public void setTrajetoria(String trajetoria) throws Exception {
        if (trajetoria == null || trajetoria.trim().isEmpty()) {
            throw new Exception("Trajetória não pode ser vazia.");
        }
        this.trajetoria = trajetoria;
    }

    public int getNumTripulantes() {
        return this.numTripulantes;
    }

    public void setNumTripulantes(int numTripulantes) throws Exception {
        if (numTripulantes < 0) {
            throw new Exception("Número de tripulantes não pode ser negativo.");
        }
        this.numTripulantes = numTripulantes;
    }
}