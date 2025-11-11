import java.util.Scanner;

public class Veiculo
{
    public static String[] veiculoMarca = new String[100];
    public static String[] veiculoModelo = new String[100];
    public static String[] veiculoPreco = new String[100];
    public static String[] veiculoStatus = new String[100];

    public static int contadorVe = 0;

    public static void veiculosCadastrados()
    {
        veiculoMarca[0] = "Fiat"; veiculoModelo[0] = "Argo (1.0)"; veiculoPreco[0] = "89.000,00"; veiculoStatus[0] = "Disponível";
        veiculoMarca[1] = "Fiat"; veiculoModelo[1] = "Mobi(1.0)"; veiculoPreco[1] = "75.000,00"; veiculoStatus[1] = "Disponível";
        veiculoMarca[2] = "Nissan"; veiculoModelo[2] = "Kicks (1.6)"; veiculoPreco[2] = "118.000,00"; veiculoStatus[2] = "Disponível";
        veiculoMarca[3] = "Hyundai"; veiculoModelo[3] = "Creta (1.0T)"; veiculoPreco[3] = "145.00,00"; veiculoStatus[3] = "Disponível";
        veiculoMarca[4] = "Jeep"; veiculoModelo[4] = "Compass"; veiculoPreco[4] = "180.000,00"; veiculoStatus[4] = "Disponível";

        contadorVe = 5;
    }
    public static void veiculoCadastro(Scanner entrada)
    {
        System.out.println("- - - - - - - | Cadastro do Veículo | - - - - - - -");
        System.out.print(" - Insira a Marca: ");
        veiculoMarca[contadorVe] = entrada.nextLine();

        System.out.print(" - Insira o Modelo: ");
        veiculoModelo[contadorVe] = entrada.nextLine();

        System.out.print(" - Insira o Preço: R$ ");
        veiculoPreco[contadorVe] = entrada.nextLine();

        System.out.print(" - Insira o Status(Disponível / Vendido): ");
        veiculoStatus[contadorVe] = entrada.nextLine();

        System.out.println("\n# Cadastro feito com sucesso!");
        System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - - -");


        contadorVe++;
    }

    public static void veiculoLista(Scanner entrada)
    {
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-= | Lista de Veículos | =-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");

        for(int i = 0; i < contadorVe; i++)
        {
            System.out.println(i+1 + " - Marca: " + veiculoMarca[i] + " | Modelo: " + veiculoModelo[i] + " | Preço: R$" + veiculoPreco[i] + " - { Status: " + veiculoStatus[i] + " }");
        }

        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=\n");
    }

    public static void veiculoStatus(Scanner entrada)
    {
        System.out.println("=-=-=-=-=-=-=-=-= | Alterar Status dos Veículos | =-=-=-=-=-=-=-=-=");

        System.out.print("\n - Insira o número do veículo: ");
        int veiculoNum = entrada.nextInt();
        System.out.println("# Veículo: " + veiculoMarca[veiculoNum - 1 ]+ " | " + veiculoModelo[veiculoNum - 1] + " selecionado!");
        entrada.nextLine(); // Fantasma para o nextInt não "comer" o '\n (Enter)';


        System.out.println("\n- - - | *Status | - - -");
        System.out.println("| [1] Disponível      |");
        System.out.println("| [2] Vendido         |");
        System.out.println("| [3] Reservado       |");
        System.out.println("| [4] Em manutenção   |");
        System.out.println("- - - - - - - - - - - -");

        System.out.print("\n * Escolha qual Status deseja inserir no lugar: ");
        int escolha = entrada.nextInt();
        switch (escolha)
        {
            case 1: veiculoStatus[veiculoNum - 1] = "Disponivel";

                break;
            case 2: veiculoStatus[veiculoNum - 1] = "Vendido";

                break;
            case 3: veiculoStatus[veiculoNum - 1] = "Reservado";

                break;
            case 4: veiculoStatus[veiculoNum - 1] = "Em manutenção";

                break;
            default:
                System.out.println("# ERRO 404 - Opção não encontrada!");
                break;
        }

        System.out.println("\n# Status do carro: " + veiculoMarca[veiculoNum - 1 ]+ " | " + veiculoModelo[veiculoNum - 1] + " alterado com sucesso!");
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
    }
}
