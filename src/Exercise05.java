package src;

import java.util.Scanner;

public class Exercise05 {
    public static void executar() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a<b){
            System.out.println("Durou " + (b-a));
        }else{
            System.out.println("Durou" + ((24-a)+b));
        }
    }
}
