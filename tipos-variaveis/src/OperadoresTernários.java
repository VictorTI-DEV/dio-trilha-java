// OPERADOR TERNÁRIO escolhe entre dois valores, de acordo com uma condição.
// condição ? valor se for true : valor se for false
public class OperadoresTernários {
    public static void main(String[] args) {
        int a, b;
        a = 5;
        b = 6;

        // 5 == 6 é false, então fica com o valor depois dos dois pontos
        // Resultado: falso
        String resultado = (a == b) ? "verdadeiro" : "falso";
        System.out.println(resultado);

        // Também funciona com números: guarda o maior dos dois
        // Resultado: 6
        int maior = (a > b) ? a : b;
        System.out.println(maior);
    }
}
