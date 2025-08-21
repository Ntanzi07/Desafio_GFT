public class Guerreiro extends Heroi {

    public Guerreiro() {
        super("Guerreiro", "espada");
    }

    @Override
    void atacar() {
        System.out.printf("%s: Ataca com %s!!!\n", super.getNome(), super.getPoder());
    }
}
