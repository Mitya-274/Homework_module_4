import java.util.Scanner;

public class Middle3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите три стороны треугольника");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        if (a > b + c | b > a + c | c > a + b){
            System.out.println("No");
        }else {
            System.out.println("Yes");
        }
    }
}
