package src;

import java.util.Scanner;

public class Exercise01 {

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = a + b;
        System.out.println("SOMA = " + c);
    }
}
