package modelo;

import excecoes.DadoInvalidoException;
import excecoes.VeiculoIndisponivelException;

public abstract class Veiculo implements Segurado {
    private final String placa;
    private String modelo;
    private double valorDiaria;
    private boolean disponivel = true;

    public Veiculo(String placa, String modelo, double valorDiaria) {
        if (placa == null || placa.isBlank())
            throw new DadoInvalidoException("Placa obrigatória.");
        this.placa = placa;
        setModelo(modelo);
        setValorDiaria(valorDiaria);
    }

    public abstract double calcularDiaria();

    @Override
    public double calcularSeguro() {
        return valorDiaria * 0.05;
    }

    public void alugar() throws VeiculoIndisponivelException {
        if (!disponivel)
            throw new VeiculoIndisponivelException("Veículo indisponível.");
        disponivel = false;
    }

    public void devolver() {
        disponivel = true;
    }

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public double getValorDiaria() { return valorDiaria; }
    public boolean isDisponivel() { return disponivel; }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank())
            throw new DadoInvalidoException("Modelo obrigatório.");
        this.modelo = modelo;
    }

    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria <= 0)
            throw new DadoInvalidoException("Diária deve ser positiva.");
        this.valorDiaria = valorDiaria;
    }
}
