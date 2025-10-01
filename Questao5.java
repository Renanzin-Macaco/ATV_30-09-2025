import java.util.Scanner;
public class Questao5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String entrada = null;
        System.out.print("Digite uma string (ou digite NULL para forçar o erro): ");
        String string = leitor.nextLine();
        if (string.trim().equalsIgnoreCase("NULL")) {
            entrada = null;
            System.out.println("Variável de entrada forçada para: null");
        } else {
            entrada = string;
            System.out.println("Variável de entrada: " + entrada);
        }
        try {
            if (entrada == null) {
                System.out.println("A string foi verificada e É null.");
            }
            int comprimento = entrada.length();
            System.out.println("O comprimento da string é: " + comprimento);
        } catch (NullPointerException e) {
            System.err.println("Não é possível medir o comprimento de algo que não existe (é null).");
        } catch (Exception e) {
            System.err.println("ERRO INESPERADO");
        }
    }
}