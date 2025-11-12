import javax.annotation.processing.FilerException;
import java.io.*;
import java.util.Scanner;

public class GerenciadorDeArquivos
{

    public static void carregarDados()
    {
        carregarClientes();
        carregarVendedores();
        carregarVeiculos();
        carregarVendas();

        if(Veiculo.contadorVe == 0){
            Veiculo.veiculosCadastrados();
        }
    }

    public static void salvarDados()
    {
        salvarClientes();
        salvarVendedores();
        salvarVeiculos();
        salvarVendas();
    }

    public static void carregarVendedores()
    {
        try(BufferedReader reader = new BufferedReader(new FileReader("vendedores.txt"))) { String linha;

            while((linha = reader.readLine()) != null)
            {
                String[] partes = linha.split(",");

                if(partes.length == 2)
                {
                    Vendedor.nomeVendedor[Vendedor.contadorV] = partes[0];
                    Vendedor.cpfVendedor[Vendedor.contadorV] = partes[1];
                    Vendedor.contadorV++;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("[SISTEMA] 'vendedor.txt' não encontrado. Um novo será criado ao salvar.");
        } catch (IOException e) {
            System.out.println("[SISTEMA] Erro ao carregar vendedores: " + e.getMessage());
        }
    }

    public static void carregarClientes()
    {
        try(BufferedReader reader = new BufferedReader(new FileReader("clientes.txt"))) { String linha;

            while((linha = reader.readLine()) != null)
            {
                String[] partes = linha.split(",");

                if(partes.length == 2)
                {
                    Cliente.nomeCliente[Cliente.contadorC] = partes[0];
                    Cliente.cpfCliente[Cliente.contadorC] = partes[1];
                    Cliente.contadorC++;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("[SISTEMA] 'clientes.txt' não encontrado. Um novo será criado ao salvar.");
        } catch (IOException e) {
            System.out.println("[SISTEMA] Erro ao carregar clientes: " + e.getMessage());
        }
    }

    public static void carregarVeiculos()
    {
        try(BufferedReader reader = new BufferedReader(new FileReader("veiculos.txt"))) { String linha;

        while((linha = reader.readLine()) != null)
        {
            String[] partes = linha.split(",");

            if(partes.length == 4)
            {
                Veiculo.veiculoMarca[Veiculo.contadorVe] = partes[0];
                Veiculo.veiculoModelo[Veiculo.contadorVe] = partes[1];
                Veiculo.veiculoPreco[Veiculo.contadorVe] = partes[2];
                Veiculo.veiculoStatus[Veiculo.contadorVe] = partes[3];
                Veiculo.contadorVe++;
            }
        }
    } catch (FileNotFoundException e) {
        System.out.println("[SISTEMA] 'veiculos.txt' não encontrado. Um novo será criado ao salvar.");
    } catch (IOException e) {
        System.out.println("[SISTEMA] Erro ao carregar veiculos: " + e.getMessage());
    }

    }

    public static void carregarVendas()
    {
        try(BufferedReader reader = new BufferedReader(new FileReader("vendas.txt"))) { String linha;

            while((linha = reader.readLine()) != null)
            {
                String[] partes = linha.split(",");

                if(partes.length == 2)
                {
                    int indiceCliente = Integer.parseInt(partes[0]);
                    int indiceVeiculo = Integer.parseInt(partes[1]);

                    Vendas.vendaCliente[Vendas.contadorVendas] = indiceCliente;
                    Vendas.vendaVeiculo[Vendas.contadorVendas] = indiceVeiculo;
                    Vendas.contadorVendas++;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("[SISTEMA] 'vendas.txt' não encontrado. Um novo será criado ao salvar.");
        } catch (IOException e) {
            System.out.println("[SISTEMA] Erro ao carregar vendas: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("[SISTEMA] Erro ao ler 'vendas.txt': formato de número inválido.");
        }

    }


    public static void salvarVendedores()
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("vendedores.txt"))) {

            for (int i = 0; i < Vendedor.contadorV; i++) {
                writer.write(Vendedor.nomeVendedor[i] + "," + Vendedor.cpfVendedor[i]);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("[SISTEMA] Erro ao salvar vendedores: " + e.getMessage());
        }
    }

    public static void salvarClientes()
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("clientes.txt"))) {

            for (int i = 0; i < Cliente.contadorC; i++) {
                writer.write(Cliente.nomeCliente[i] + "," + Cliente.cpfCliente[i]);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("[SISTEMA] Erro ao salvar clientes: " + e.getMessage());
        }
    }

    public static void salvarVeiculos()
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("veiculos.txt"))) {

            for (int i = 0; i < Veiculo.contadorVe; i++) {
                writer.write(Veiculo.veiculoMarca[i] + "," + Veiculo.veiculoModelo[i]+ "," + Veiculo.veiculoPreco[i] + "," + Veiculo.veiculoStatus[i]);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("[SISTEMA] Erro ao salvar veiculos: " + e.getMessage());
        }
    }

    public static void salvarVendas()
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("vendas.txt"))) {

            for (int i = 0; i < Vendas.contadorVendas; i++) {
                writer.write(Vendas.vendaCliente[i] + "," + Vendas.vendaVeiculo[i]);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("[SISTEMA] Erro ao salvar vendas: " + e.getMessage());
        }
    }

}
