package informatica2b.locadora.main;

public class Aluguel {

    private String diaInicial;
    private String diaFinal;
    private int quilometragemInicial;
    private int quilometragemFinal;
    private int idCliente;
    private int idCarro;

    public Aluguel(String diaInicial, String diaFinal, int quilometragemInicial, int quilometragemFinal, int idCliente, int idCarro) {
        this.diaInicial = diaInicial;
        this.diaFinal = diaFinal;
        this.quilometragemInicial = quilometragemInicial;
        this.quilometragemFinal = quilometragemFinal;
        this.idCliente = idCliente;
        this.idCarro = idCarro;
    }

    public String getDiaInicial() {
        return diaInicial;
    }

    public String getDiaFinal() {
        return diaFinal;
    }

    public int getQuilometragemInicial() {
        return quilometragemInicial;
    }

    public int getQuilometragemFinal() {
        return quilometragemFinal;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public int getIdCarro() {
        return idCarro;
    }

}
