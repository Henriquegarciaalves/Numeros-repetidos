public class App {
    public static void main(String[] args) {

        int[] vetor = {2, 2, 5, 4, 8, 8, 2};

        for (int i = 0; i < vetor.length; i++) {

            boolean repetiu = false;
            boolean jafoi = false;

            // Verifica se existe outro elemento igual
            for (int j = 0; j < vetor.length; j++) {
                if (i != j && vetor[i] == vetor[j]) {
                    repetiu = true;
                }
            }

            // Verifica se esse número já apareceu antes
            for (int k = 0; k < i; k++) {
                if (vetor[k] == vetor[i]) {
                    jafoi = true;
                }
            }

            // Imprime apenas se repetiu e ainda não foi impresso
            if (repetiu && !jafoi) {
                System.out.println(vetor[i]);
            }
        }
    }
}
