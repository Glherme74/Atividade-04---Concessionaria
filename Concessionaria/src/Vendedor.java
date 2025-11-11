import java.util.Scanner;

public class Vendedor
{
    public static String[] nomeVendedor = new String[100];
    public static String[] cpfVendedor = new String[100];
    public static int contadorV = 0;

    public static void vendedorCadastro(Scanner entrada)
    {

        System.out.println("- - - - - - - | Cadastro do Vendedor | - - - - - - -");
        System.out.print(" - Insira o Nome: ");
        nomeVendedor[contadorV] = entrada.nextLine();

        System.out.print(" - Insira o CPF: ");
        cpfVendedor[contadorV] = entrada.nextLine();

        System.out.println("\n# Cadastro feito com sucesso!");
        System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - - -");


        contadorV++;

    }

    public static void vendedorLista(Scanner entrada)
    {
        System.out.println("=-=-=-=-=-=-=-=-=-= | Lista de Vendedores | =-=-=-=-=-=-=-=-=-=");


        if(contadorV == 0)
        {
            System.out.println("\n# Lista de Vendedores vazia...\n");
        }

        else
        {
            for (int i = 0; i < contadorV; i++)
            {
                System.out.println(i + 1 + " - Nome: " + nomeVendedor[i] + " | CPF: " + cpfVendedor[i]);
            }
        }
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=\n");
    }

}
