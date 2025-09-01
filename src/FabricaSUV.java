public class FabricaSUV extends FabricaDeCarro {
    @Override
    public Carro criarCarro() {
        return new SUV();
    }
}
