import java.util.Scanner;

public class Middle1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите три значения");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        if(a > b & a > c){
            if (b > c){
                System.out.println("max: " + a + " mid: " + b + " min: " + c);
            }else {
                System.out.println("max: " + a + " max: " + c + " max: " + b);
            }
        } else if (b > a & b > c) {
            if (a > c){
                System.out.println("max: " + b + " mid: " + a + " min: " + c);
            }else {
                System.out.println("max: " + b + " mid: " + c + " min: " + a);
            }
        } else if (c > b & c > a) {
            if (a > b){
                System.out.println("max: " + c + " mid: " + a + " min: " + b);
            }else {
                System.out.println("max: " + c + " mid: " + b + " min: " + a);
            }
        }else {
            System.out.println("Значение не корректно");
        }
    }
}
