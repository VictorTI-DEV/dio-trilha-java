public class OperadoresLogicos {
    public static void main(String[] args) {
        boolean condicao1 = true;
        boolean condicao2 = false; // mudei para false para ver a diferença entre && e ||

        // ===== && = AND (E) =====
        // Só é true se TODAS as condições forem true
        // true  && true  -> true
        // true  && false -> false
        // false && true  -> false
        // false && false -> false
        if (condicao1 && (7 > 4)) { // true && true -> true
            System.out.println("As duas condições são verdadeiras");
        }

        if (condicao1 && condicao2) { // true && false -> false
            System.out.println("Esta mensagem não será exibida");
        } else {
            System.out.println("Pelo menos uma das condições é falsa");
        }

        // ===== || = OR (OU) =====
        // É true se PELO MENOS UMA condição for true
        // true  || true  -> true
        // true  || false -> true
        // false || true  -> true
        // false || false -> false
        if (condicao1 || condicao2) { // true || false -> true
            System.out.println("Pelo menos uma das condições é verdadeira");
        }

        // ===== ! = NOT (NÃO) =====
        // Inverte o valor
        // !true  -> false
        // !false -> true
        if (!condicao2) { // !false -> true
            System.out.println("A condicao2 é falsa");
        }

        System.out.println("Fim");
    }
}