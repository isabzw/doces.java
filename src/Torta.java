public class Torta extends Doce{
    public Torta(){
    }
    public Torta(String nome, double peso, String cor){
        super(nome, peso, cor);
    }

    @Override
    public void Massa() {
        super.Massa();
        IO.println("Doce");
    }

    @Override
    public void Cobertura() {
        super.Cobertura();
        IO.println("Limão");
    }
}
