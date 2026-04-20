public class Montadora {
    public void construir(VeiculoBuilder builder) {
        builder.buildMotor();
        builder.buildTransmissao();
        builder.buildCor();
        builder.buildRodas();
    }
}