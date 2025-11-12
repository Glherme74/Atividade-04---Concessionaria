import java.util.Scanner;

public class Main
{
    static Scanner entrada = new Scanner(System.in);
    public static boolean loginConfirmado = false;

    public static void main(String[] args)
    {
        GerenciadorDeArquivos.carregarDados();


        int escolha = 0;
        do
        {

            System.out.println("\n=-=-=-=-=-=-=-=-= | CONCESSIONARIA SEMINOVOS BH | =-=-=-=-=-=-=-=-=");
            System.out.print(" # Você possui cadastro?:" + "\n[1] Sim" + "\n[2] Não");
            System.out.println("\n=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
            System.out.print("* Escolha uma opção (digite 1 ou 2): ");
            String cadastro = entrada.nextLine();

            if (cadastro.equals("1"))
            {
                loginConfirmado = Login.loginVendedor(entrada);
            }
            else if (cadastro.equals("2"))
            {
                Login.cadastroVendedor(entrada);
            }
            else
            {
                System.out.println(" # ERRO 404 - Opção não encontrada!");
            }

        }while(!loginConfirmado);

        do
        {
            System.out.println("\n=-=-=-=-=-=-=-=-=-=-=-= | Menu | =-=-=-=-=-=-==-=-=-=-=-=");
            System.out.println("| [1] Cadastrar Funcionário / Lista de Funcionários     |");
            System.out.println("| [2] Cadastrar Cliente / Lista de Clientes             |");
            System.out.println("| [3] Gerenciar Veículos                                |");
            System.out.println("| [4] Vendas / Histórico de Vendas                      |");
            System.out.println("| [5] Fechar Programa                                   |");
            System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
            System.out.print("\n * Escolha (Digite o número correspondente): ");

            escolha = entrada.nextInt();

            entrada.nextLine(); // Fantasma para o nextInt não "comer" o '\n (Enter)';,,

            switch (escolha) {
                case 1:

                    System.out.println("\n- - - - - - - | Gerenciar  Vendedores | - - - - - - -");
                    System.out.println("| [1] Fazer Cadastro                                |");
                    System.out.println("| [2] Lista de Vendedores                           |");
                    System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - - - -");
                    System.out.print(" * Escolha (Digite o número correspondente): ");
                    escolha = entrada.nextInt();

                    entrada.nextLine(); // Fantasma para o nextInt não "comer" o '\n (Enter)';

                    if(escolha == 1)
                    {
                        Vendedor.vendedorCadastro(entrada);
                    }
                    else if(escolha == 2)
                    {
                        Vendedor.vendedorLista(entrada);
                    }
                    else
                    {
                        System.out.println(" # ERRO 404 - Opção não encontrada!");
                    }
                    break;

                case 2:

                    System.out.println("\n- - - - - - - | Gerenciar  Clientes | - - - - - - -");
                    System.out.println("| [1] Fazer Cadastro                              |");
                    System.out.println("| [2] Lista de Clientes                           |");
                    System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - - -");
                    System.out.print(" * Escolha (Digite o número correspondente): ");
                    escolha = entrada.nextInt();

                    entrada.nextLine(); // Fantasma para o nextInt não "comer" o '\n (Enter)';

                    if(escolha == 1)
                    {
                        Cliente.clienteCadastro(entrada);
                    }
                    else if(escolha == 2)
                    {
                        Cliente.clienteLista(entrada);
                    }
                    else
                    {
                        System.out.println(" # ERRO 404 - Opção não encontrada!");
                    }
                    break;

                case 3:

                    System.out.println("\n- - - - - - - | Gerenciar  Carros | - - - - - - - -");
                    System.out.println("| [1] Fazer Cadastro do Veículo                   |");
                    System.out.println("| [2] Lista de Veículos                           |");
                    System.out.println("| [3] Alterar Status do Veículo                   |");
                    System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - - -");
                    System.out.print(" * Escolha (Digite o número correspondente): ");
                    escolha = entrada.nextInt();

                    entrada.nextLine(); // Fantasma para o nextInt não "comer" o '\n (Enter)';

                    if(escolha == 1)
                    {
                        Veiculo.veiculoCadastro(entrada);
                    }
                    else if(escolha == 2)
                    {
                        Veiculo.veiculoLista(entrada);
                    }
                    else if (escolha == 3)
                    {
                        Veiculo.veiculoStatus(entrada);
                    }
                    else
                    {
                        System.out.println(" # ERRO 404 - Opção não encontrada!");
                    }
                    break;

                case 4:

                    System.out.println("\n- - - - - - - | Gerenciar  Vendas | - - - - - - - -");
                    System.out.println("| [1] Anotar Veículos Vendidos                    |");
                    System.out.println("| [2] Histórico de Vendas                         |");
                    System.out.println("- - - - - - - - - - - - - - - - - - - - - - - - - -");
                    System.out.print(" * Escolha (Digite o número correspondente): ");
                    escolha = entrada.nextInt();

                    entrada.nextLine(); // Fantasma para o nextInt não "comer" o '\n (Enter)';

                    if(escolha == 1)
                    {
                        Vendas.cadastrarVendas(entrada);
                    }
                    else if(escolha == 2)
                    {
                        Vendas.vendasHistorico();
                    }
                    else
                    {
                        System.out.println(" # ERRO 404 - Opção não encontrada!");
                    }

                    break;

                case 5:

                    System.out.println("\n\n# A CONCESSIONARIA SEMINOVOS BH agradece pela preferência! \n# Fechando programa...");

                    break;

                default:

                    System.out.println(" # ERRO 404 - Opção não encontrada!");

                    break;
            }

        } while(escolha != 5);

        System.out.println("\n# Salvando dados antes de fechar...");
        GerenciadorDeArquivos.salvarDados();

        entrada.close();
    }
}




