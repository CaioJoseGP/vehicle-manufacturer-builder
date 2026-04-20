public class CarroBuilder implements VeiculoBuilder {
    private Veiculo veiculo;
    
    public CarroBuilder() { this.veiculo = new Veiculo("Carro"); }
    public void buildMotor() { veiculo.setMotor("Motor 1.0"); }
    public void buildTransmissao() { veiculo.setTransmissao("Automática"); }
    public void buildCor() { veiculo.setCor("Prata"); }
    public void buildRodas() { veiculo.setRodas(4); }
    public Veiculo getVeiculo() { return this.veiculo; }
}