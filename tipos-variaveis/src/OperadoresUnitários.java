// OPERADORES UNÁRIOS: trabalham com um só valor.

public class OperadoresUnitários {
    public static void main(String[] args) {
        int numero = 5;

        // -  inverte o sinal
        // Resultado: -5
        numero = - numero;
        System.out.println(numero);

        // Multiplicar por -1 também inverte o sinal: -5 vira 5
        // Resultado: 5
        numero = numero * -1;
        System.out.println(numero);

        // +  mantém o sinal
        // Resultado: 5
        System.out.println(+numero);

        // ++ aumenta 1: 5 vira 6
        // Resultado: 6
        numero++;
        System.out.println(numero);

        // -- diminui 1: 6 volta para 5
        // Resultado: 5
        numero--;
        System.out.println(numero);

        // !  inverte um boolean: true vira false
        // Resultado: false
        boolean ativo = true;
        System.out.println(!ativo);

        // O ! não mudou a variável, só o valor impresso
        // Resultado: true
        System.out.println(ativo);

        // Para mudar de verdade, é preciso guardar o resultado
        // Resultado: false
        ativo = !ativo;
        System.out.println(ativo);
    }
}

