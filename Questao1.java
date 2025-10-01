import java.util.Scanner;
public class Questao1 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        try {
            System.out.print("Digite um número: ");
            int numero1 = leitor.nextInt();
            System.out.print("Digite mais um número: ");
            int numero2 = leitor.nextInt();
            int resultado =  numero1 / numero2;
            System.out.println(numero1 + " % " + numero2 + " = " + resultado);
        } catch (ArithmeticException e) {
            System.err.println("Divisão por zero.");
        } catch (Exception e) {
            System.err.println("Algum erro ocorreu.");
        }
    }
}
