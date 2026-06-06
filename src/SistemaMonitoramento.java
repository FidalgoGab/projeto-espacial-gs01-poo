import javax.management.BadAttributeValueExpException;
import java.util.Scanner;

public class SistemaMonitoramento {
    public static void main(String[] args) {
        try {
            Satelite satelite = new Satelite("ST-1", "STX-4080", 120.5, 120_000.0);
            SensorTemperatura termometro = new SensorTemperatura(22.5);
            SensorPressao sensorPressao = new SensorPressao(100_000.0);
            SensorRadiacao sensorRadiacao = new SensorRadiacao(0.01);
            DadosMissao missao = new DadosMissao("Artemis-2", 400_400.0, "00° 41′ 15″ S, 23° 26′ 00″ E", "1234");
            SistemaPropulsao motorQuimico = new PropulsaoQuimica("Hidrogênio Líquido", 1000.0);
            SistemaPropulsao motorIonico = new PropulsaoEletrica("Bateria", 28.0);

            Scanner scanner = new Scanner(System.in);
            boolean rodando = true;

            while (rodando) {
                System.out.println("\n--- PLATAFORMA DE MONITORAMENTO ESPACIAL ---");
                System.out.println("1. Verificar sensores");
                System.out.println("2. Controlar propulsão");
                System.out.println("3. Gerenciar dados da missão");
                System.out.println("4. Simular alertas");
                System.out.println("5. Exibir status completo");
                System.out.println("6. Sair");
                System.out.print("Escolha uma opção: ");

                int opcao = 0;
                if (scanner.hasNextInt()) {
                    opcao = scanner.nextInt();
                }
                scanner.nextLine();

                switch (opcao) {
                    case 1:
                        verificarSensores(termometro, sensorPressao, sensorRadiacao);
                        break;
                    case 2:
                        controlarPropulsao(scanner, motorQuimico, motorIonico);
                        break;
                    case 3:
                        gerenciarMissao(scanner, missao);
                        break;
                    case 4:
                        simularAlertas(scanner, termometro, sensorPressao, sensorRadiacao);
                        break;
                    case 5:
                        exibirStatusCompleto(satelite, missao, termometro, sensorPressao, sensorRadiacao, motorQuimico, motorIonico);
                        break;
                    case 6:
                        rodando = false;
                        System.out.println("Saindo do sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            }
            scanner.close();
        } catch (Exception e) {
            System.out.println("Erro inesperado no sistema: " + e.getMessage());
        }
    }

    private static void verificarSensores(SensorTemperatura t, SensorPressao p, SensorRadiacao r) {
        System.out.println("\n--- VERIFICAÇÃO DOS SENSORES ---");
        
        double valorTemperatura = t.lerDados();
        System.out.println("Sensor: " + t.retornarTipo() + " | Valor: " + valorTemperatura + " °C");
        if (valorTemperatura > 220.0) {
            System.out.println("[CRÍTICO] Temperatura extremamente perigosa!");
        } else if (valorTemperatura > 180.0) {
            System.out.println("[ALERTA] Temperatura muito elevada!");
        } else if (valorTemperatura > 150.0) {
            System.out.println("[ATENÇÃO] Temperatura acima do limite padrão.");
        } else {
            System.out.println("[OK] Temperatura normal.");
        }

        double valorPressao = p.lerDados();
        System.out.println("Sensor: " + p.retornarTipo() + " | Valor: " + valorPressao + " Pa");
        if (valorPressao < 60000.0) {
            System.out.println("[CRÍTICO] Pressão extremamente baixa!");
        } else if (valorPressao < 80000.0) {
            System.out.println("[ALERTA] Pressão perigosamente baixa!");
        } else if (valorPressao < 90000.0) {
            System.out.println("[ATENÇÃO] Pressão abaixo da normalidade.");
        } else {
            System.out.println("[OK] Pressão normal.");
        }

        double valorRadiacao = r.lerDados();
        System.out.println("Sensor: " + r.retornarTipo() + " | Valor: " + valorRadiacao + " Sv");
        if (valorRadiacao > 0.3) {
            System.out.println("[CRÍTICO] Radiação em nível letal!");
        } else if (valorRadiacao > 0.1) {
            System.out.println("[ALERTA] Radiação muito alta!");
        } else if (valorRadiacao > 0.05) {
            System.out.println("[ATENÇÃO] Radiação acima do limite seguro.");
        } else {
            System.out.println("[OK] Radiação normal.");
        }
    }

    private static void controlarPropulsao(Scanner scanner, SistemaPropulsao q, SistemaPropulsao e) {
        System.out.println("\n--- CONTROLAR PROPULSÃO ---");
        System.out.println("1. Propulsão Química (" + q.getTipoCombustivel() + ")");
        System.out.println("2. Propulsão Elétrica (" + e.getTipoCombustivel() + ")");
        System.out.print("Escolha o motor: ");
        int motor = scanner.nextInt();
        scanner.nextLine();

        SistemaPropulsao motorSelecionado = (motor == 1) ? q : ((motor == 2) ? e : null);
        if (motorSelecionado == null) {
            System.out.println("Motor inválido.");
            return;
        }

        System.out.println("1. Ligar Sistema");
        System.out.println("2. Desligar Sistema");
        System.out.println("3. Acelerar com Potência");
        System.out.print("Escolha a ação: ");
        int acao = scanner.nextInt();
        scanner.nextLine();

        try {
            if (acao == 1) {
                motorSelecionado.ligarSistema();
            } else if (acao == 2) {
                motorSelecionado.desligarSistema();
            } else if (acao == 3) {
                System.out.print("Digite a potência de aceleração (0 a 100): ");
                double potencia = scanner.nextDouble();
                scanner.nextLine();
                motorSelecionado.acelerar(potencia);
            } else {
                System.out.println("Ação inválida.");
            }
        } catch (Exception ex) {
            System.out.println("Erro ao controlar propulsão: " + ex.getMessage());
        }
    }

    private static void gerenciarMissao(Scanner scanner, DadosMissao m) {
        System.out.println("\n--- DADOS DA MISSÃO ---");
        System.out.println("1. Exibir dados públicos");
        System.out.println("2. Exibir coordenadas (requer código)");
        System.out.println("3. Alterar coordenadas (requer código)");
        System.out.println("4. Gerenciar combustível, trajetória e tripulação");
        System.out.println("5. Alterar código de acesso");
        System.out.print("Opção: ");
        int option = scanner.nextInt();
        scanner.nextLine();

        try {
            if (option == 1) {
                System.out.println("ID da Missão: " + m.getIdMissao());
                System.out.println("Distância do Destino: " + m.getDistanciaDestinoKM() + " km");
            } else if (option == 2) {
                System.out.print("Código de acesso: ");
                String codigoAcesso = scanner.nextLine();
                System.out.println("Coordenadas: " + m.getCoordenadasDestino(codigoAcesso));
            } else if (option == 3) {
                System.out.print("Código de acesso: ");
                String codigoAcesso = scanner.nextLine();
                System.out.print("Novas coordenadas: ");
                String coordenadas = scanner.nextLine();
                m.setCoordenadasDestino(coordenadas, codigoAcesso);
            } else if (option == 4) {
                System.out.println("1. Ver dados");
                System.out.println("2. Alterar combustível");
                System.out.println("3. Alterar trajetória");
                System.out.println("4. Alterar número de tripulantes");
                System.out.print("Ação: ");
                int acao = scanner.nextInt();
                scanner.nextLine();
                if (acao == 1) {
                    System.out.println("Combustível: " + m.getNivelCombustivel() + "%");
                    System.out.println("Trajetória: " + m.getTrajetoria());
                    System.out.println("Tripulantes: " + m.getNumTripulantes());
                } else if (acao == 2) {
                    System.out.print("Nível de combustível (0 a 100): ");
                    double comb = scanner.nextDouble();
                    scanner.nextLine();
                    m.setNivelCombustivel(comb);
                } else if (acao == 3) {
                    System.out.print("Nova trajetória: ");
                    String trajetoria = scanner.nextLine();
                    m.setTrajetoria(trajetoria);
                } else if (acao == 4) {
                    System.out.print("Número de tripulantes: ");
                    int tripulantes = scanner.nextInt();
                    scanner.nextLine();
                    m.setNumTripulantes(tripulantes);
                }
            } else if (option == 5) {
                System.out.print("Código atual: ");
                String codigoAntigo = scanner.nextLine();
                System.out.print("Novo código (mínimo 6 caracteres): ");
                String codigoNovo = scanner.nextLine();
                m.alterarCodigoDeAcesso(codigoAntigo, codigoNovo);
            }
        } catch (Exception ex) {
            System.out.println("Operação negada: " + ex.getMessage());
        }
    }

    private static void simularAlertas(Scanner scanner, SensorTemperatura t, SensorPressao p, SensorRadiacao r) {
        System.out.println("\n--- SIMULAR ALERTAS ---");
        System.out.print("Digite novo valor de temperatura (°C): ");
        double temperaturaValor = scanner.nextDouble();
        t.setTemperaturaAtualCelcius(temperaturaValor);

        System.out.print("Digite novo valor de pressão (Pa): ");
        double pressaoValor = scanner.nextDouble();
        p.setPressaoPascal(pressaoValor);

        System.out.print("Digite novo valor de radiação (Sv): ");
        double radiacaoValor = scanner.nextDouble();
        r.setNivelRadiacao(radiacaoValor);
        scanner.nextLine();

        System.out.println("\nValores atualizados. Verificando sensores:");
        verificarSensores(t, p, r);
    }

    private static void exibirStatusCompleto(Satelite sat, DadosMissao m, SensorTemperatura t, SensorPressao p, SensorRadiacao r, SistemaPropulsao q, SistemaPropulsao e) {
        System.out.println("\n--- STATUS COMPLETO DO SISTEMA ---");
        System.out.println("Satelite ID: " + sat.getId() + " | Nome: " + sat.getNome() + " | Status: " + (sat.isStatus() ? "Ligado" : "Desligado") + " | Temp: " + sat.getTemperaturaCelcius() + " °C");
        sat.realizarDiagnostico();
        System.out.println("Missão ID: " + m.getIdMissao() + " | Combustível: " + m.getNivelCombustivel() + "% | Trajetória: " + m.getTrajetoria() + " | Tripulantes: " + m.getNumTripulantes());
        System.out.println("Sensores:");
        System.out.println(" - Temperatura: " + t.lerDados() + " °C | Alerta: " + (t.verificarAlerta() ? "Sim" : "Não"));
        System.out.println(" - Pressão: " + p.lerDados() + " Pa | Alerta: " + (p.verificarAlerta() ? "Sim" : "Não"));
        System.out.println(" - Radiação: " + r.lerDados() + " Sv | Alerta: " + (r.verificarAlerta() ? "Sim" : "Não"));
        System.out.println("Propulsão Química: " + (q.isMotorAtivo() ? "Ativo" : "Inativo") + " | Combustível: " + ((PropulsaoQuimica) q).getMassaCombustivelKG() + " KG");
        System.out.println("Propulsão Elétrica: " + (e.isMotorAtivo() ? "Ativo" : "Inativo") + " | Energia: " + ((PropulsaoEletrica) e).getEnergiaKwDisponivel() + " kW");
    }
}
