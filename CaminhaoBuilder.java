public class CaminhaoBuilder implements VeiculoBuilder {
    private Veiculo veiculo;
    
    public CaminhaoBuilder() { this.veiculo = new Veiculo("Caminhão"); }
    public void buildMotor() { veiculo.setMotor("Motor a Diesel"); }
    public void buildTransmissao() { veiculo.setTransmissao("Manual Pesada"); }
    public void buildCor() { veiculo.setCor("Branco"); }
    public void buildRodas() { veiculo.setRodas(6); }
    public Veiculo getVeiculo() { return this.veiculo; }
}