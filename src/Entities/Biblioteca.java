package Entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livrosLista = new ArrayList<>();
    private List<Autor> autoresList = new ArrayList<>();
    private List<Emprestimo> emprestimoList = new ArrayList<>();
    private List<Emprestimo> devolvidos = new ArrayList<>();
    private List<Cliente> clientesList = new ArrayList<>();

    public List<Livro> getLivrosLista() {
        return livrosLista;
    }

    public List<Livro> getLivrosDisponiveis(){
        List<Livro> livrosDisponiveis = new ArrayList<>();

        this.livrosLista.forEach(livro -> {
            if(livro.isDisponivel()){
                livrosDisponiveis.add(livro);
            }
        });

        return livrosDisponiveis;
    }

    public void adicionar(Livro livro) {
        livrosLista.add(livro);
    }

    public List<Autor> getAutoresList() {
        return autoresList;
    }

    public void adicionar(Autor autor) {
        autoresList.add(autor);
    }

    public List<Emprestimo> getEmprestimoList() {
        return emprestimoList;
    }

    public int getEmprestimoListaTam(){
        return this.emprestimoList.size();
    }

    public void adicionar(Emprestimo emprestimo) {
        emprestimoList.add(emprestimo);
    }

    public void remover(Emprestimo emprestimo){
        emprestimo.setDataDevolucao(LocalDate.now());
        devolvidos.add(emprestimo);

        emprestimoList.remove(emprestimo);
    }

    public List<Cliente> getClientesList() {
        return clientesList;
    }

    public void adicionar(Cliente cliente) {
        if(clientesList.isEmpty()){
            clientesList.add(cliente);
            System.out.println("Cliente cadastrado com sucesso!");
        }else if(verificarClienteJaCadastrado(clientesList, cliente)){
            System.out.println("ERROR: Cliente já cadastrado no sistema.");
        }else {
            clientesList.add(cliente);
            System.out.println("Cliente cadastrado com sucesso!");
        }
    }

    private boolean verificarClienteJaCadastrado(List<Cliente> clientesList, Cliente cliente){
        boolean result = false;

        for (Cliente clt:clientesList){
            var cltEmail = clt.getEmail();

            if(cltEmail.equals(cliente.getEmail())){
                result = true;
                break;
            }
        }

        return result;
    }
}
