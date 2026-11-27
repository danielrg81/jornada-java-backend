public class Carro {
    // 1. Atributo (característica do carro)
    String modelo;

    // 2. Construtor (roda automaticamente quando usamos "new Carro(...)")
    public Carro(String modelo) {
        // "this.modelo" é o atributo da classe; "modelo" é o valor recebido no parêntese
        this.modelo = modelo;
    }

    // 3. Método (ação que o carro executa)
    public void acelerar() {
        System.out.println("Acelerando o " + this.modelo + "!");
    }
}