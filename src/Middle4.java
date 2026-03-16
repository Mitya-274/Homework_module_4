import java.util.Scanner;

public class Middle4 {
    public static void main(String[] args) {
        String friedEgg = "яйца";
        String omelet = "молоко и яйца";
        String coffee = "молоко и кофе";
        String fullBreakfast = "молоко яйца кофе";

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите список имеющихся продуктов");
        String setProducts = scanner.nextLine().toLowerCase();

        if (friedEgg.equals(setProducts)) {
            System.out.println("Можем приготовить яичницу");
        } else if (omelet.equals(setProducts)) {
            System.out.println("Можем приготовить омлет");
        } else if (coffee.equals(setProducts)) {
            System.out.println("Можем приготовить кофе");
        } else if (fullBreakfast.equals(setProducts)) {
            System.out.println("можем приготовить омлет яичницу и кофе");
        } else {
            System.out.println("Ничего не получается :(");
        }

    }


}

