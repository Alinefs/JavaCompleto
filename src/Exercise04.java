package src;

import java.util.Scanner;

public class Exercise04 {

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if(num>=0){
            System.out.println("Positivo");
        }else{
            System.out.println("Negativo");
        }
    }
}
