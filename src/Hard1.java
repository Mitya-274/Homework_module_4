import java.util.Scanner;

public class Hard1 {
    public static final double PI = 3.14159;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Какую фигуру хотите посчитать?");
        System.out.println("Если круг введите: 1, прямоугольник 2, треугольник 3");
        int res = scanner.nextInt();

        switch (res){
            case (1):{
                System.out.println("Введите радиус этого круга");
                double radius = scanner.nextDouble();
                double area = PI * radius * radius;
                System.out.println("Площадь данного круга равна: " + area);
                break;
            }
            case (2):{
                System.out.println("Введите стороны прямоугольника a и b");
                int a = scanner.nextInt();
                int b = scanner.nextInt();
                int area = a * b;
                System.out.println("Площадь данного прямоугольника: " + area);
                break;
            }
            case (3):{
                System.out.println("Введите сторону треугольника и высату");
                int a = scanner.nextInt();
                int h = scanner.nextInt();
                int area = (a * h)/2;
                System.out.println("Площадь данного треугольника: " + area);
            }
        }
    }
}
