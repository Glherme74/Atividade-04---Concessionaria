import java.util.Scanner;

public class Vendas
{
    public static int[] vendaCliente = new int[100];
    public static int[] vendaVeiculo = new int[100];
    public static int contadorVendas = 0;

    public static void cadastrarVendas(Scanner entrada)
    {
        System.out.println("\n=-=-=-=-=-=-=-=-=-=-= | Listar as Vendas | =-=-=-=-=-=-=-=-=-=-=-=\n");

        Cliente.clienteLista(null);
        Veiculo.veiculoLista(null);

        System.out.println("# Digite '0' para retornar ao Menu.");

        System.out.print("\n * Escolha o CLIENTE, inserindo o número correspondente: ");
        int escolha1 = entrada.nextInt();
        if(escolha1 == 0){ return;}

        System.out.print("\n * Escolha o VEÍCULO (disponível), inserindo o número correspondente: ");
        int escolha2 = entrada.nextInt();
        if(escolha1 == 0){ return;}

        int clienteIdx = escolha1 - 1;
        int veiculoIdx = escolha2 - 1;

        if(Cliente.nomeCliente[clienteIdx] == null)
        {
            System.out.println("# Atenção! Não foi possível lista essa venda!");
            System.out.println("# O cliente selecionado não existe, confira e tente novamente.");
        }

        else if(Veiculo.veiculoStatus[veiculoIdx].equals("Disponível") && Cliente.nomeCliente[clienteIdx] != null)
        {
            Veiculo.veiculoStatus[veiculoIdx] = "Vendido";

            System.out.println("\n# Venda efetuada com sucesso!");

            vendaCliente[contadorVendas] = clienteIdx;
            vendaVeiculo[contadorVendas] = veiculoIdx;

            contadorVendas++;
        }

        else
        {
            System.out.println("# Atenção! Não foi possível lista essa venda!");
            System.out.println("# O veículo selecionado está " + Veiculo.veiculoStatus[veiculoIdx]);
        }


        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-\n");
    }

    public static void vendasHistorico()
    {

        System.out.println("\n=-=-=-=-=-=-=-=-=-=-= | Histórico de Vendas | =-=-=-=-=-=-=-=-=-=-=-=-");

        if(contadorVendas == 0)
        {
            System.out.println("\n# Histórico de Vendas vazio...\n");
        }

        else
        {
            for (int i = 0; i < contadorVendas; i++)
            {
                int clienteIndice = vendaCliente[i];
                int veiculoIndice = vendaVeiculo[i];

                System.out.println("\n- - - - - - - - - - - - - - - - - -");
                System.out.println("#" + contadorVendas + "º Venda ");
                System.out.println("Cliente: " + Cliente.nomeCliente[clienteIndice]);
                System.out.println("Veiculo: " + Veiculo.veiculoMarca[veiculoIndice] + " " + Veiculo.veiculoModelo[veiculoIndice] + "\n");
                System.out.println("- - - - - - - - - - - - - - - - - -");
            }
        }
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-==-=-=-=-=-=-=-=-=-=-=-=\n");
    }

}
