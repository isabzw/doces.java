public class Bolo extends Doce{
    public Bolo(){
    }
    public Bolo(String nome, double peso, String cor){
        super(nome, peso, cor);
    }

    @Override
    public void Massa() {
        IO.println("Chocolate");
    }

    @Override
    public void Cobertura() {
        IO.println("Creme de ninho com morango");
    }
}
