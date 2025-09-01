public class Sedan extends Carro {
    public Sedan() {
        super("Sedan", "1.6 Flex");
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Carro: " + modelo + " | Motor: " + motor);
    }
}
