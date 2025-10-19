import Entities.*;

import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {
        boolean rodando;
        do {
            rodando = true;

            Scanner sc = new Scanner(System.in);

            exibirMenu();

            String opcaoEscolhida = sc.next();

            switch (opcaoEscolhida) {
                case "1": {
                    var livrosLista = biblioteca.getLivrosDisponiveis();

                    if (livrosLista.isEmpty()) {
                        System.out.println("Lista de livros disponíveis vazia!");
                    } else {
                        exibirLivros(livrosLista);

                        System.out.println("Deseja realizar o empréstimo de algum livro? (Sim) ou (Não)");

                        String respEmprestimo = sc.next();

                        if (respEmprestimo.equals("Sim")) {
                            System.out.println("Informe o Id do livro que você deseja: ");
                            Integer idLivroEscolhido = sc.nextInt();

                            System.out.println("Informe o seu Id: ");
                            Integer idCliente = sc.nextInt();

                            processarEmprestimo(livrosLista, idLivroEscolhido, idCliente);
                        }
                    }
                    break;
                }
                case "2":{
                    System.out.println("----------Digite as informações sobre o livro:----------");

                    var autor = lerInformacoesAutor();
                    var livro = lerInformacoesLivro(autor);

                    biblioteca.adicionar(livro);

                    System.out.println("Livro registrado com sucesso!");

                    break;
                }
                case "3":{
                    var cliente = lerInformacoesCliente();

                    biblioteca.adicionar(cliente);

                    break;
                }
                case "4":{
                    System.out.println("----------LISTA DE CLIENTES CADASTRADOS----------");
                    var listaClientes = biblioteca.getClientesList();

                    if(listaClientes.isEmpty()){
                        System.out.println("Lista de clientes vazia!");
                    }else{
                        exibirClientes(listaClientes);
                    }

                    break;
                }
                case "5":{
                    System.out.println("Informe o Id do cliente: ");
                    var idCliente = sc.nextInt();

                    var cliente = procurarClientePorId(biblioteca.getClientesList(), idCliente);

                    if(cliente != null){
                        listarEmprestimosCliente(idCliente);
                    }else {
                        System.out.println("ERROR: Cliente informado não encontrado.");
                    }

                    break;
                }
                case  "6":{
                    System.out.println("----------LISTA DE LIVROS DISPONÍVEIS----------");

                    var listaLivrosDisponiveis = biblioteca.getLivrosDisponiveis();

                    if(listaLivrosDisponiveis.isEmpty()){
                        System.out.println("Não há livros disponíveis para empréstimo no momento.");
                    }else {
                        exibirLivros(listaLivrosDisponiveis);

                        System.out.println("Informe o Id do livro que deseja realizar o empréstimo: ");
                        var idLivro = sc.nextInt();

                        System.out.println("Informe o seu Id: ");
                        var idCliente = sc.nextInt();

                        processarEmprestimo(listaLivrosDisponiveis, idLivro, idCliente);
                    }

                    break;
                }
                case "7":{
                    System.out.println("----------DEVOLUÇÃO DE LIVROS----------");
                    System.out.println("Informe o seu Id: ");
                    var idCliente = sc.nextInt();
                    var listaClientes = biblioteca.getClientesList();
                    var cliente = procurarClientePorId(listaClientes, idCliente);

                    if(cliente == null){
                        System.out.println("ERROR: Cliente não encontrado.");
                    }else {
                        System.out.println(String.format("Livros emprestados de %s", cliente.getNome()));

                        var listaEmprestimosCliente = cliente.getEmprestimosCliente();

                        if(listaEmprestimosCliente.isEmpty()){
                            System.out.println(String.format("O cliente %s não realizou nenhum empréstimo ainda", cliente.getNome()));
                        }else {
                            exibirEmprestimosCliente(listaEmprestimosCliente);

                            System.out.println("Informe o Id do empréstimo que deseja remover: ");
                            var idEmprestimo = sc.nextInt();

                            var emprestimoExiste = procurarEmprestimoPorId(listaEmprestimosCliente, idEmprestimo);

                            if(emprestimoExiste != null){
                                emprestimoExiste.getLivro().setDisponivel(true);
                                removerEmprestimo(emprestimoExiste, cliente);

                                System.out.println("Livro devolvido com sucesso!");
                            }else {
                                System.out.println("ERROR: Empréstimo não encontrado.");
                            }
                        }
                    }
                    break;
                }
                case "8":{
                    System.out.println("Informe o Id do cliente: ");
                    var idCliente = sc.nextInt();

                    var clienteExiste = procurarClientePorId(biblioteca.getClientesList(), idCliente);

                    if(clienteExiste != null){
                        var listaDevolucoes = clienteExiste.getDevolvidos();

                        if(listaDevolucoes.isEmpty()){
                            System.out.println(String.format("O cliente %s ainda não fez nenhuma devolução", clienteExiste.getNome()));
                        }else {
                            System.out.println(String.format("Lista de devoluções do cliente %s", clienteExiste.getNome()));
                            exibirEmprestimosCliente(listaDevolucoes);
                        }
                    }else {
                        System.out.println("ERROR: Cliente informado não encontrado");
                    }

                    break;
                }
                case "9":{
                    rodando = false;
                    break;
                }
                default:{
                    System.out.println("Escolha uma opção válida!");
                    break;
                }
            }
        }while (rodando);

        System.out.println("Obrigado por usar nosso sistema! Volte sempre.");
    }

    private static void exibirMenu(){
        System.out.println("----------SISTEMA BIBLIOTECA----------");
        System.out.println("[ 1 ] Listar livros disponíveis");
        System.out.println("[ 2 ] Cadastrar um novo livro ao sistema");
        System.out.println("[ 3 ] Cadastrar um novo cliente");
        System.out.println("[ 4 ] Listar clientes");
        System.out.println("[ 5 ] Listar empréstimos de um cliente");
        System.out.println("[ 6 ] Realizar um empréstimo");
        System.out.println("[ 7 ] Devolver um livro");
        System.out.println("[ 8 ] Listar devoluções de um cliente");
        System.out.println("[ 9 ] Sair");
        System.out.println("--------------------------------------");
        System.out.println("Escolha a opção desejada: ");
    }
    private static void exibirLivros(List<Livro> livrosLista){
        String format = "Id: %d | Título: %s | Autor: %s | Disponível: %b | Cadastro em: %td/%<tm/%<tY";

        livrosLista.forEach(livro -> {
            System.out.println(String.format(format, livro.getId(), livro.getTitulo(), livro.getNomeAutor(), livro.isDisponivel(), livro.getDataCadastro()));
        });
    }
    private static void exibirClientes(List<Cliente> clientes){
        String format = "Id: %d | Nome: %s | Email: %s";

        clientes.forEach(cliente -> System.out.println(String.format(format, cliente.getId(), cliente.getNome(), cliente.getEmail())));
    }
    private static void exibirEmprestimosCliente(List<Emprestimo> emprestimoList){
        emprestimoList.forEach(emprestimo -> {
            var tituloLivro = emprestimo.getLivro().getTitulo();

            if(emprestimo.getDataDevolucao() != null){
                String formateer = "Id empresitmo: %d | Id do Livro: %d | Título do livro: %s | Nome do Cliente: %s | Data do Empréstimo: %td/%<tm/%<tY | Data devolução: %td/%<tm/%<tY";
                System.out.println(String.format(formateer, emprestimo.getId(), emprestimo.getLivro().getId(), tituloLivro, emprestimo.getNomeCliente(), emprestimo.getDataEmprestimo(), emprestimo.getDataDevolucao()));
            }else {
                String formateer = "Id empresitmo: %d | Id do Livro: %d | Título do livro: %s | Nome do Cliente: %s | Data do Empréstimo: %td/%<tm/%<tY";
                System.out.println(String.format(formateer, emprestimo.getId(), emprestimo.getLivro().getId(), tituloLivro, emprestimo.getNomeCliente(), emprestimo.getDataEmprestimo()));
            }
        });
    }
    private static void processarEmprestimo(List<Livro> livrosLista, Integer idLivroEscolhido, Integer idCliente){
        var listaClientes = biblioteca.getClientesList();
        var cliente = procurarClientePorId(listaClientes, idCliente);
        var livro = procurarLivroPorId(livrosLista, idLivroEscolhido);

        if (cliente == null){
            System.out.println("ERROR: Cliente não encontrado.");
        }else if (livro == null){
            System.out.println("ERROR: Livro informado não encontrado.");
        }else {
            livro.setDisponivel(false);
            int idEmprestimo = biblioteca.getEmprestimoListaTam() + 1;
            var emprestimo = new Emprestimo(idEmprestimo, livro, cliente.getId(), cliente.getNome(), LocalDate.now(), null);
            biblioteca.adicionar(emprestimo);
            cliente.adicionar(emprestimo);

            System.out.println("Operação realizada com sucesso!");
        }
    }
    private static void listarEmprestimosCliente(Integer idCliente){
        var listaClientes = biblioteca.getClientesList();
        List<Emprestimo> emprestimosCliente = new ArrayList<Emprestimo>();

        var cliente = procurarClientePorId(listaClientes, idCliente);

        if(cliente == null){
            System.out.println("ERROR: Cliente não encontrado.");
        }else {
            emprestimosCliente = cliente.getEmprestimosCliente();

            if(emprestimosCliente.isEmpty()){
                System.out.println(String.format("O cliente %s ainda não fez nenhum empréstimo.", cliente.getNome()));
            }else {
                System.out.println(String.format("Empréstimos do cliente %s", cliente.getNome()));

                exibirEmprestimosCliente(emprestimosCliente);

                processarDevolucao(cliente);
            }
        }
    }
    private static Autor lerInformacoesAutor(){
        var sc = new Scanner(System.in);

        System.out.print("Id do autor do livro: ");
        int idAutor = sc.nextInt();
        sc.nextLine();
        System.out.println("");

        System.out.print("Nome do autor: ");
        var nomeAutor = sc.nextLine();
        System.out.println("");

        System.out.print("Data de nascimento do autor (dd/MM/yyyy): ");
        var dataNascimentoAuto = sc.next();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        var dataNascimentoConcreta = LocalDate.parse(dataNascimentoAuto, dateTimeFormatter);
        System.out.println("");

        return new Autor(idAutor, nomeAutor, dataNascimentoConcreta);
    }
    private static Livro lerInformacoesLivro(Autor autor){
        var sc = new Scanner(System.in);

        System.out.print("Id do livro: ");
        var idLivro = sc.nextInt();
        sc.nextLine();
        System.out.println("");

        System.out.print("Título do livro: ");
        var tituloLivro = sc.nextLine();
        System.out.println("");

        return new Livro(idLivro, tituloLivro, autor, true, LocalDate.now(), null);
    }
    private static Cliente lerInformacoesCliente(){
        var sc = new Scanner(System.in);

        System.out.println("----------Digite as informações do cliente:----------");
        System.out.println("Id do cliente: ");
        var idCliente = sc.nextInt();
        sc.nextLine();
        System.out.println("");

        System.out.println("Nome: ");
        var nome = sc.nextLine();
        sc.nextLine();
        System.out.println("");

        System.out.println("E-mail: ");
        var email = sc.nextLine();
        System.out.println("");

        return new Cliente(idCliente, nome, email);
    }
    private static Cliente procurarClientePorId(List<Cliente> listaClientes, Integer idCliente){
        Cliente cliente = null;

        for (var clt : listaClientes){
            var idClt = clt.getId();
            if(idClt.equals(idCliente)){
                cliente = clt;
            }
        }

        return cliente;
    }
    private static Livro procurarLivroPorId(List<Livro> listaLivros, Integer idLivro){
        Livro livro = null;

        for (var liv : listaLivros){
            var idLiv = liv.getId();
            if(idLiv == idLivro){
                livro = liv;
            }
        }

        return livro;
    }
    private static Emprestimo procurarEmprestimoPorId(List<Emprestimo> listaEmprestimos, int idEmprestimo){
        Emprestimo emprest = null;

        for (var emprestimo : listaEmprestimos){
            if (emprestimo.getId() == idEmprestimo){
                emprest = emprestimo;
            }
        }

        return emprest;
    }
    private static Emprestimo verificarEmprestimoContemLivro(Livro livro){
        Emprestimo emprestimoExiste = null;

        for (var emprestimo : biblioteca.getEmprestimoList()){
            if(emprestimo.getLivro().getId() == livro.getId()){
                emprestimoExiste = emprestimo;
            }
        }

        return emprestimoExiste;
    }
    private static void removerEmprestimo(Emprestimo emprestimo, Cliente cliente){
        cliente.remover(emprestimo);
        biblioteca.remover(emprestimo);
    }
    private static void processarDevolucao(Cliente cliente){
        var sc = new Scanner(System.in);
        System.out.println("Deseja devolver algum desses livros? (Sim) ou (Não)");

        var resposta = sc.next();

        if(resposta.equals("Sim")){
            System.out.println("Informe o Id do livro que deseja devolver: ");
            var idLivro = sc.nextInt();

            var livroExiste = procurarLivroPorId(biblioteca.getLivrosLista(), idLivro);

            if(livroExiste != null){
                livroExiste.setDisponivel(true);

                var emprestimoContemLivroExiste = verificarEmprestimoContemLivro(livroExiste);

                if(emprestimoContemLivroExiste != null){
                    removerEmprestimo(emprestimoContemLivroExiste, cliente);

                    System.out.println("Livro devolvido com sucesso!");
                }else {
                    System.out.println("ERROR: Esse livro não está em nenhum empréstimo.");
                }
            }
        }
    }
}
