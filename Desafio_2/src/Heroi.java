abstract class Heroi {
    private String Nome;
    private String poder;

    public String getNome() {
        return Nome;
    }

    public String getPoder() {
        return poder;
    }

    public Heroi(String nome, String poder) {
        Nome = nome;
        this.poder = poder;
    }

    abstract void atacar();
}
