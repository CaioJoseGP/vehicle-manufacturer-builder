public class MotoBuilder implements VeiculoBuilder {
    private Veiculo veiculo;
    
    public MotoBuilder() { this.veiculo = new Veiculo("Moto"); }
    public void buildMotor() { veiculo.setMotor("Motor 250cc"); }
    public void buildTransmissao() { veiculo.setTransmissao("Manual"); }
    public void buildCor() { veiculo.setCor("Preto"); }
    public void buildRodas() { veiculo.setRodas(2); }
    public Veiculo getVeiculo() { return this.veiculo; }
}