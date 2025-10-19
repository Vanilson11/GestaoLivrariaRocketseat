package Entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private Integer id;
    private String nome;
    private String email;
    private List<Emprestimo> emprestimosCliente = new ArrayList<>();
    private List<Emprestimo> devolvidos = new ArrayList<>();

    public Cliente(Integer id, String nome, String email){
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Emprestimo> getEmprestimosCliente() {
        return emprestimosCliente;
    }

    public void adicionar(Emprestimo emprestimoCliente) {
        if(emprestimosCliente.isEmpty()){
            adicionarEmprestimoCliente(emprestimoCliente);
        }else if(verificarTituloLivroExisteEmprestimo(emprestimosCliente, emprestimoCliente)){
            System.out.println("ERROR: Esse livro já está emprestado para esse cliente.");
        }else {
            emprestimosCliente.add(emprestimoCliente);
        }
    }

    public void remover(Emprestimo emprestimoCliente){
        emprestimoCliente.setDataDevolucao(LocalDate.now());
        devolvidos.add(emprestimoCliente);

        emprestimosCliente.remove(emprestimoCliente);
    }

    private void adicionarEmprestimoCliente(Emprestimo emprestimoCliente){
        emprestimosCliente.add(emprestimoCliente);
    }

    private boolean verificarTituloLivroExisteEmprestimo(List<Emprestimo> emprestimosCliente, Emprestimo emprestimoCliente){
        for (var emprestimo : emprestimosCliente) {
            if (emprestimo.getLivro().getTitulo() == emprestimoCliente.getLivro().getTitulo()) {
                return true;
            }
        }
        return false;
    }

    public List<Emprestimo> getDevolvidos() {
        return devolvidos;
    }
}
