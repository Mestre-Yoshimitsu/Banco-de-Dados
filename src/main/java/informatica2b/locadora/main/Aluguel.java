package informatica2b.locadora.main;

public class Aluguel {

    private int quantidadeDias;
    private int quilometros;
    private int idCliente;
    private int idCarro;

    public int getQuantidadeDias() {
        return quantidadeDias;
    }

    public int getQuilometros() {
        return quilometros;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public int getIdCarro() {
        return idCarro;
    }

    public Aluguel(int quantidadeDias, int quilometros, int idCliente, int idCarro) {
        this.quantidadeDias = quantidadeDias;
        this.quilometros = quilometros;
        this.idCliente = idCliente;
        this.idCarro = idCarro;
    }

}
