import java.util.Scanner;

public class Middle2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите два числа");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        if (a % b == 0){
            System.out.println("Делиться без остатка");
        }else {
            System.out.println("Остаток от деления: " + a % b);
        }
    }
}
