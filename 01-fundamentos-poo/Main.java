public class Main {
    public static void main(String[] args) {
        // Criando (instanciando) dois objetos a partir da classe Carro
        Carro meuCarro1 = new Carro("Fusca");
        Carro meuCarro2 = new Carro("Civic");

        // Chamando o método acelerar() de cada objeto
        meuCarro1.acelerar();
        meuCarro2.acelerar();
    }
}