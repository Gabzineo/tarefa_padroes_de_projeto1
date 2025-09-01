public class Esportivo extends Carro {
    public Esportivo() {
        super("Esportivo", "3.0 V6");
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Carro: " + modelo + " | Motor: " + motor);
    }
}
