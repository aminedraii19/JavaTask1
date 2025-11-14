import java.util.Scanner;

public class MainStrategyDemo {
    public static void main(String[] args) {
        Hero hero = new Hero();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose movement type:");
            System.out.println("1 - Walk");
            System.out.println("2 - Ride a horse");
            System.out.println("3 - Fly");
            System.out.println("0 - Exit");
            System.out.print("Your choice: ");

            String input = sc.nextLine().trim();  // read entire line
            int choice;

            try {
                choice = Integer.parseInt(input); // convert safely
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            if (choice == 0) break;

            switch (choice) {
                case 1 -> hero.setMoveStrategy(new WalkStrategy());
                case 2 -> hero.setMoveStrategy(new HorseRideStrategy());
                case 3 -> hero.setMoveStrategy(new FlyStrategy());
                default -> {
                    System.out.println("Invalid choice. Try again.");
                    continue;
                }
            }

            hero.move();
        }

        sc.close();
        System.out.println("Program finished.");
    }
}
