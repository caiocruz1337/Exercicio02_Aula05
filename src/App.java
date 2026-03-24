// Caio Augusto Vicente da Cruz
// 1261936785

import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Digite o lado A");
    double ladoA = scanner.nextDouble();

    System.out.println("Digite o lado B");
    double ladoB = scanner.nextDouble();

    System.out.println("Digite o lado C");
    double ladoC = scanner.nextDouble();

    if (ladoA == ladoB && ladoB == ladoC) {
        System.out.println("Triangulo Equilátero");
    }
    else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
        System.out.println("Triangulo Isósceles");
    } else {
        System.out.println("Triangulo Escaleno");
    }
    
    scanner.close();
    }
  
}

