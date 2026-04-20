public class Main {
    public static void main(String[] args) {
        Montadora montadora = new Montadora();

        VeiculoBuilder carroBuilder = new CarroBuilder();
        montadora.construir(carroBuilder);
        Veiculo carro = carroBuilder.getVeiculo();
        System.out.println(carro);

        VeiculoBuilder caminhaoBuilder = new CaminhaoBuilder();
        montadora.construir(caminhaoBuilder);
        Veiculo caminhao = caminhaoBuilder.getVeiculo();
        System.out.println(caminhao);

        VeiculoBuilder motoBuilder = new MotoBuilder();
        montadora.construir(motoBuilder);
        Veiculo moto = motoBuilder.getVeiculo();
        System.out.println(moto);
    }
}