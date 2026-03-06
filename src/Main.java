import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 3){
            System.out.println("\n--- CALCULADORA DE ÁREAS ---");
            System.out.println("1 - Criar um retângulo");
            System.out.println("2 - Criar um Círculo");
            System.out.println("3 - Criar um triângulo");
            System.out.println("4 - Criar um quadrado");
            System.out.println("5 - sair");
            System.out.println("Escolha uma opção: ");

            Figura figuraDoUsuario = null;

            try {
                opcao = scanner.nextInt();
                switch (opcao) {
                    case 1:
                        System.out.println("Digite a base do retângulo: ");
                        double base = scanner.nextDouble();
                        System.out.println("Digite a altura do retângulo: ");
                        double altura = scanner.nextDouble();
                        figuraDoUsuario = new Retangulo(base, altura);
                        break;
                    case 2:
                        System.out.println("Digite o raio do círculo: ");
                        double raio = scanner.nextDouble();
                        // A váriavel figura do usuário agora tem a forma de um círculo.
                        figuraDoUsuario = new Circulo(raio);
                        break;
                    case 3:
                        System.out.println("Digite a altura do triângulo: ");
                        double h = scanner.nextDouble();
                        System.out.println("Digite a base do triângulo: ");
                        double b = scanner.nextDouble();
                        figuraDoUsuario = new Triangulo(b, h);
                        break;
                    case 4:
                        System.out.println("Digite o valor de uma das retas do quadrado: ");
                        double lado = scanner.nextDouble();
                        figuraDoUsuario = new Quadrado(lado);
                        break;
                    case 5:
                        System.out.println("Até logo!");
                        continue;
                    default:
                        System.out.println("Inválido!");
                        break;
                }

                if (figuraDoUsuario != null) {
                    System.out.println("_____________________________________");
                    System.out.println("Á área de sua figura é: " + String.format("%.2f", figuraDoUsuario.calcularArea()));
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro! Por favor digite uma valor numérico válido!");
                scanner.next();
            }


        }
        scanner.close();

    }
}