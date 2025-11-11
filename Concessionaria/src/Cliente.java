import java.util.Scanner;

public class Cliente
{
    public static String[] nomeCliente = new String[100];
    public static String[] cpfCliente = new String[100];
    public static int contadorC = 0;

    public static void clienteCadastro(Scanner entrada)
    {

            System.out.println("- - - - - - - | Cadastro do Cliente | - - - - - - -");
            System.out.print(" - Insira o Nome: ");
            nomeCliente[contadorC] = entrada.nextLine();

            System.out.print(" - Insira o CPF: ");
            cpfCliente[contadorC] = entrada.nextLine();

            System.out.println("\n# Cadastro feito com sucesso!");
            System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - - -");


        contadorC++;

    }

    public static void clienteLista(Scanner entrada)
    {

        System.out.println("\n=-=-=-=-=-=-=-=-= | Lista de Clientes | =-=-=-=-=-=-=-=-=");

        if(contadorC == 0)
        {
            System.out.println("\n# Lista de Clientes vazia...\n");
        }

        else
        {
            for (int i = 0; i < contadorC; i++)
            {
                System.out.println(i + 1 + " - Nome: " + nomeCliente[i] + " | CPF: " + cpfCliente[i]);
            }
        }
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=\n");
    }

}
