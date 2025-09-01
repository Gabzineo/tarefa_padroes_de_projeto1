public class FabricaSedan extends FabricaDeCarro {
    @Override
    public Carro criarCarro() {
        return new Sedan();
    }
}
