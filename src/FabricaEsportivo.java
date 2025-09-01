public class FabricaEsportivo extends FabricaDeCarro {
    @Override
    public Carro criarCarro() {
        return new Esportivo();
    }
}
