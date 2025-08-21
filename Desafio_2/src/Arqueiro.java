public class Arqueiro extends Heroi {

    public Arqueiro() {
        super("Arqueiro", "varias flechas");
    }
    @Override
    void atacar() {
        System.out.printf("Dispara %s!!!\n", super.getPoder());
    }
}
