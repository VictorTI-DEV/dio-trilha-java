// Classe que USA a SmartTv (representa a pessoa com o controle remoto)
public class Usuario {
    public static void main(String[] args) {

        // Cria um OBJETO do tipo SmartTv
        // SmartTv (tipo)  smartTv (nome da variável)  new SmartTv() (cria a TV)
        SmartTv smartTv = new SmartTv();

        // ===== VOLUME =====
        // Os parênteses () indicam que estamos chamando um MÉTODO (uma ação)
        smartTv.diminuirVolume(); // volume - 1
        smartTv.diminuirVolume(); // volume - 1
        smartTv.diminuirVolume(); // volume - 1
        smartTv.aumentarVolume(); // volume + 1
        // Resultado: 2 a menos que o volume inicial

        // ===== CANAL =====
        // Sem parênteses, estamos lendo um ATRIBUTO (uma característica)
        System.out.println("Canal atual: " + smartTv.canal); // canal inicial

        // O 13 é um ARGUMENTO: o valor que o método recebe para trabalhar
        smartTv.mudarCanal(13);

        // ===== ESTADO ATUAL DA TV =====
        System.out.println("Tv ligada? " + smartTv.ligada);
        System.out.println("Canal atual: " + smartTv.canal); // 13
        System.out.println("Volume atual: " + smartTv.volume);

        // ===== LIGAR E DESLIGAR =====
        smartTv.ligar(); // muda ligada para true
        System.out.println("Novo status -> Tv ligada? " + smartTv.ligada); // true

        smartTv.desligar(); // muda ligada para false
        System.out.println("Novo status -> Tv ligada? " + smartTv.ligada); // false
    }
}