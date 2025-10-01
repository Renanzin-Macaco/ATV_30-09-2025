import java.util.Scanner;

public class Questao3 {
    public static void main(String[] args) {
        try {
            Scanner leitor = new Scanner(System.in);
            String[] animes = {"Dragon Ball", "JoJo", "Hajime no Ippo", "Vinland Saga", "Hunter X Hunter"};
            System.out.print("Digite qual o índice que você deseja acessar: ");
            int index = leitor.nextInt();
            System.out.println(animes[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Este índice não existe dentro deste Array.");
        } catch (Exception e) {
            System.err.println("Algum erro ocorreu.");
        }
    }
}
