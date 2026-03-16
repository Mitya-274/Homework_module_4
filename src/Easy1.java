import java.util.Scanner;

public class Easy1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите значение");
        int x = scanner.nextInt();
        int y = 0;
        if (x > 0){
             y = 2 * x;
        } else if (x < 0) {
             y = -2 * x;
        }else {
            System.out.println("Значение не корректно");
        }
        System.out.println("Y Равен: " + y);
    }
}
