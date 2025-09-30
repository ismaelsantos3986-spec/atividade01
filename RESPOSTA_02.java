package AVALIACAO;

import java.util.Scanner;

public class RESPOSTA_02 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite valor da tempera em graus Celsius: ");
        double Celsius = input.nextDouble();
        System.out.println("Valor de conversão da Tempera em graus Celsius: " + Celsius + "ºC");

        double Fahrenheit = (Celsius * 9/5) + 32;
        System.out.println("Valor de conversão da temperatura em Fahrenheit: " + Fahrenheit + "ºF");

        double Kelvin = (Celsius + 273.15);
        System.out.println("Valor de conversão da temperatura em Kelvin: " + Kelvin + "ºK");
    }
}
