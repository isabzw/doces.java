public class Doce {
    private String nome;
    private double peso;
    private String cor;

    public Doce(){}

    public Doce(String nome, double peso, String cor) {
        this.nome = nome;
        this.peso = peso;
        this.cor = cor;
    }
    public void Massa(){
        IO.println("Tipo de massa: ");
    }
    public void Cobertura(){
        IO.println("Sabor da cobertura: ");
    }
}
