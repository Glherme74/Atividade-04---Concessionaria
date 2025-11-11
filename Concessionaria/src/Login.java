import java.util.Scanner;

public class Login
{
    public static String[] nomeCadastro = new String[11];
    public static String[] senhaCadastro = new String[11];
    public static int contadorCadastro = 0;

    public static void cadastroVendedor(Scanner entrada)
   {
       boolean cadastroConfirmado = false;

       if (contadorCadastro > 10)
       {
           System.out.println("\n# Limite de cadastros atingido!");
           System.out.println("# Consulte o seu Gerente para exceder esse limite!");
       }

       else
       {
           do
           {
               System.out.println("\n=-=-=-=-=-=-=-=-=-= | Fazer  Cadastro | =-=-=-=-=-=-=-=-=-=");

               System.out.println("Atenção só é permitido até 10 cadastros (" + contadorCadastro + "/10)");


               System.out.print("\n - Nome: ");
               nomeCadastro[contadorCadastro] = entrada.nextLine();

               System.out.print(" - Senha: ");
               senhaCadastro[contadorCadastro] = entrada.nextLine();


               if (nomeCadastro[contadorCadastro] == null && senhaCadastro[contadorCadastro] == null) {
                   System.out.println(" # ERRO: Nome/Senha inseridos Invalido(s)!");
               } else {
                   System.out.println("\n# Parabéns " + nomeCadastro[contadorCadastro] + " seu cadastro foi feito com sucesso!");
                   contadorCadastro++;
                   cadastroConfirmado = true;
               }

               System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");

           } while (!cadastroConfirmado);
       }
   }

    public static boolean loginVendedor(Scanner entrada)
    {
        do
        {
            System.out.println("\n=-=-=-=-=-=-=-=-= | Tela de Login | =-=-=-=-=-=-=-=-=");

            System.out.println("# Digite 'exit' se quiser voltar pra tela inicial");

            System.out.print("\n - Nome: ");
            String nome = entrada.nextLine();

            if(nome.equals("exit")){return false;};

            System.out.print(" - Senha: ");
            String senha = entrada.nextLine();

            for(int i = 0; i < contadorCadastro; i++)
            {
                if(nome.equals(nomeCadastro[i]) && senha.equals(senhaCadastro[i]))
                {
                    System.out.println("\n# Login feito com sucesso! Seja bem vindo " + nomeCadastro[i]+"!");
                    System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
                    return true;
                }
            }

            System.out.println("\n# ERRO: Nome/Senha inseridos Invalido(s)!");

            System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        } while(true);
    }

}
