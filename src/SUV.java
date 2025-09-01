public class SUV extends Carro {
    public SUV() {
        super("SUV", "2.0 Turbo");
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Carro: " + modelo + " | Motor: " + motor);
    }
}
