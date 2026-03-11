public enum Movilidad {
    Normal(4),
    Mucha(12);
    private final int valor;

    Movilidad(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}
