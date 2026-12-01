package informatica2b.locadora.main;

public class Cliente {

    private String nome;
    private String telefone;
    private String endereco;
    private Double saldo;

    public Cliente(String nome, String telefone, String endereco, Double saldo) {
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
        this.saldo = saldo;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public Double getSaldo() {
        return saldo;
    }

}
