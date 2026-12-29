public class OperadoresRelacionais {
    public static void main(String[] args) {

        // ===== COMPARANDO STRINGS =====
        String nomeUm = "victor";
        String nomeDois = new String("victor"); // força a criação de um novo objeto

        // equals() compara o CONTEÚDO (o texto)
        System.out.println("Com equals: " + nomeUm.equals(nomeDois)); // true

        // == compara se as variáveis apontam para o MESMO OBJETO na memória
        System.out.println("Com ==: " + (nomeUm == nomeDois)); // false

        // ===== COMPARANDO NÚMEROS =====
        int numeroUm = 1;
        int numeroDois = 2;

        // O resultado de uma comparação é sempre um boolean (true ou false)
        boolean simNao = numeroUm == numeroDois;

        // Reaproveita a variável, em vez de repetir a comparação
        if (simNao) {
            System.out.println("A nossa condição é verdadeira");
        } else {
            System.out.println("A nossa condição é falsa"); // este será exibido
        }

        System.out.println("numeroUm é igual a numeroDois? " + simNao); // false

        simNao = numeroUm != numeroDois;
        System.out.println("numeroUm é diferente de numeroDois? " + simNao); // true

        simNao = numeroUm > numeroDois;
        System.out.println("numeroUm é maior que numeroDois? " + simNao); // false

        simNao = numeroUm < numeroDois;
        System.out.println("numeroUm é menor que numeroDois? " + simNao); // true

        simNao = numeroUm >= numeroDois;
        System.out.println("numeroUm é maior ou igual a numeroDois? " + simNao); // false

        simNao = numeroUm <= numeroDois;
        System.out.println("numeroUm é menor ou igual a numeroDois? " + simNao); // true
    }
}
