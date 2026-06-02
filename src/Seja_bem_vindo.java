import java.util.Scanner;

public class Seja_bem_vindo {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("SEJA BEM VINDO");

        System.out.println("Digite seu nome completo");
        String nomeCompleto = scanner.nextLine();

        System.out.println("Digite seu cpf");
        String cpf = scanner.nextLine();

        System.out.println("Digite sua idade");
        int idade = scanner.nextInt();

        System.out.println("Digite seu peso");
        double peso = scanner.nextDouble();

        System.out.println("Digite sua altura em metros");
        double altura = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Digite seu estado civil");
        String estadoCivil = scanner.nextLine();

        System.out.println("Seu nome completo é: " + nomeCompleto);
        System.out.println("Seu cpf é: " + cpf);
        System.out.println("Sua idade é: " + idade + " anos");
        System.out.println("Seu peso é: " + peso + "Kg");
        System.out.println("Sua altura é: " + altura + " metros");
        System.out.println("Seu estado civil é: " + estadoCivil);


        scanner.close();
    }
}
