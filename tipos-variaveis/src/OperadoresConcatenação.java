public class OperadoresConcatenação {
    public static void main(String[] args){
        String Concatenacao = "?";

        //  A regra do java:  ele faz a leitura da esquerda para a direita.
        //  Quando ele encontra uma String, ele não faz mais a soma ele apenas concatena.
        //  número + número = soma

        // Soma os números primeiro (1 + 1 + 1 = 3) e depois junta com "1"
        // Resultado: 31
        Concatenacao = 1 + 1 + 1 + "1";
        System.out.println(Concatenacao);

        // 1 + "1" já vira o texto "11", então os próximos números são só juntados
        // Resultado: 1111
        Concatenacao = 1 + "1" + 1 + 1;
        System.out.println(Concatenacao);

        // Vira texto logo no início, então nenhuma soma acontece
        // Resultado: 1111
        Concatenacao = 1 + "1" + 1 + "1";
        System.out.println(Concatenacao);

        // Começa com String, então todos os números são juntados como texto
        // Resultado: 1111
        Concatenacao = "1" + 1 + 1 + 1;
        System.out.println(Concatenacao);

        // Os parênteses são resolvidos primeiro (1 + 1 + 1 = 3) e depois junta com "1"
        // Resultado: 13
        Concatenacao = "1" + (1 + 1 + 1);
        System.out.println(Concatenacao);
    

    }
}

