import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Conversor de Temperaturas ===");
        System.out.println("Escolha a conversão desejada:");
        System.out.println("1 - Celsius para Fahrenheit");
        System.out.println("2 - Fahrenheit para Celsius");
        System.out.print("Opção: ");
        int opcao = input.nextInt();

        if (opcao == 1) {
            // Celsius para Fahrenheit
            System.out.print("Digite a temperatura em Celsius: ");
            double celsius = input.nextDouble();
            double fahrenheit = (celsius * 9 / 5) + 32;
            System.out.printf("Temperatura em Fahrenheit: %.2f °F\n", fahrenheit);
        } else if (opcao == 2) {
            // Fahrenheit para Celsius
            System.out.print("Digite a temperatura em Fahrenheit: ");
            double fahrenheit = input.nextDouble();
            double celsius = (fahrenheit - 32) * 5 / 9;
            System.out.printf("Temperatura em Celsius: %.2f °C\n", celsius);
        } else {
            System.out.println("Opção inválida!");
        }

        input.close();
    }
}
