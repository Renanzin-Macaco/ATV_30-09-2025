import java.util.Scanner;

public class Questao2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int numeroInteiro = 0;
            System.out.print("Digite uma string para ser convertida em número inteiro: ");
            String entrada = leitor.nextLine();
            try {
                numeroInteiro = Integer.parseInt(entrada);
                System.out.println("Sucesso na conversão!");
                System.out.println("A string '" + entrada + "' foi convertida para o inteiro: " + numeroInteiro);
            } catch (NumberFormatException e) {
                System.out.println("\nERRO DE CONVERSÃO:");
                System.out.println("A string '" + entrada + "' não é um formato de número inteiro válido.");
            } catch (Exception e) {
                System.out.println("\nOCORREU UM ERRO INESPERADO:");
            }
    }
}