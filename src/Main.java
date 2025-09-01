public class Main {
    public static void main(String[] args) {
        FabricaDeCarro fabricaSedan = new FabricaSedan();
        Carro sedan = fabricaSedan.criarCarro();
        sedan.exibirDetalhes();

        FabricaDeCarro fabricaSUV = new FabricaSUV();
        Carro suv = fabricaSUV.criarCarro();
        suv.exibirDetalhes();

        FabricaDeCarro fabricaEsportivo = new FabricaEsportivo();
        Carro esportivo = fabricaEsportivo.criarCarro();
        esportivo.exibirDetalhes();
    }
}
