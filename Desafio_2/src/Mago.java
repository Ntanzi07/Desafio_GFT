public class Mago extends Heroi {
    public Mago() {
        super("Mago", "bola de fogo");
    }

    @Override
    void atacar() {
        System.out.printf("%s: Lança %s!!!\n", super.getNome(), super.getPoder());
    }
}
