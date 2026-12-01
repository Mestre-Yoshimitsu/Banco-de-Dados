package informatica2b.locadora.main;

public class Carro {

    private String modelo;
    private String marca;
    private int quilometragem;
    private String placa;
    private double valorDiaria;

    public String getModelo() {
        return modelo;
    }

    public String getMarca() {
        return marca;
    }

    public int getQuilometragem() {
        return quilometragem;
    }

    public String getPlaca() {
        return placa;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public Carro(String modelo, String marca, int quilometragem, String placa, double valorDiaria) {
        this.modelo = modelo;
        this.marca = marca;
        this.quilometragem = quilometragem;
        this.placa = placa;
        this.valorDiaria = valorDiaria;
    }

}
