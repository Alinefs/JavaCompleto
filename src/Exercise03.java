package src;

import java.util.Scanner;

public class Exercise03 {
    public static void executar() {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int diferenca = (a * b - c * d);
        System.out.println("DIFERENCA = " + diferenca);

    }
}
