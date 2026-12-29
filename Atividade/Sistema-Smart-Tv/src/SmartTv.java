public class SmartTv {
    // ATRIBUTOS: as características da TV, com os valores iniciais
    boolean ligada = false;
    int canal = 1;
    int volume = 25;

    // MÉTODOS: as ações da TV
    // void = o método executa algo, mas não devolve um valor
    public void ligar() {
        ligada = true;
    }

    public void desligar() {
        ligada = false;
    }

    public void aumentarVolume() {
        volume++; // o mesmo que volume = volume + 1
    }

    public void diminuirVolume() {
        volume--; // o mesmo que volume = volume - 1
    }

    // novoCanal é um PARÂMETRO: recebe o valor enviado (o 13)
    public void mudarCanal(int novoCanal) {
        canal = novoCanal;
    }
}