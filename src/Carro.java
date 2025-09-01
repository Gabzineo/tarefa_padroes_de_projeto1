public abstract class Carro {
    protected String modelo;
    protected String motor;

    public Carro(String modelo, String motor) {
        this.modelo = modelo;
        this.motor = motor;
    }

    public abstract void exibirDetalhes();
}
