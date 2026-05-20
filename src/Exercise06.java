package src;

import java.util.Locale;
import java.util.Scanner;

public class Exercise06 {
    public static void executar() {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        if(a>0.0 && b>0.0){
            System.out.println("Q1");
        } else if (a<0.0 && b>0.0) {
            System.out.println("Q2");
        } else if (a<0.0 && b<0.0) {
            System.out.println("Q3");
        } else if (a>0.0 && b<0.0) {
            System.out.println("Q4");
        }else{
            System.out.println("Origem");
        }
    }
}
