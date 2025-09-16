import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int balance = 100;
        boolean isRunning = true;
        String[] symbols = {"❤️", "💎", "🏀", "🏆", "🎮"};

        System.out.println("🎰 Welcome to the Slot Machine! 🎰");
        System.out.println("Symbols: ❤️ 💎 🏀 🏆 🎮");

        while (isRunning) {
            System.out.println("\n💰 Balance: " + balance);
            System.out.println("1️⃣ Enter the game");
            System.out.println("2️⃣ Quit the game");
            System.out.print("Choose option: ");
            int option = scanner.nextInt();

            switch (option) {
                case 1 -> {
                    if (balance <= 0) {
                        System.out.println("❌ You have no money left! Game over.");
                        isRunning = false;
                        break;
                    }

                    System.out.print("Enter your bet: ");
                    int bet = scanner.nextInt();

                    if (bet > balance || bet <= 0) {
                        System.out.println("⚠ Invalid bet. Try again.");
                        break;
                    }

                    balance -= bet;

                    System.out.print("Spinning");
                    for (int i = 0; i < 5; i++) {
                        Thread.sleep(500); // delay for animation
                        System.out.print(".");
                    }
                    System.out.println();

                    String s1 = symbols[random.nextInt(symbols.length)];
                    String s2 = symbols[random.nextInt(symbols.length)];
                    String s3 = symbols[random.nextInt(symbols.length)];

                    for (int i = 0; i < 3; i++) {
                        System.out.print("🎡 Rolling...\r");
                        Thread.sleep(400);
                    }
                    System.out.println(s1 + " | " + s2 + " | " + s3);

                    if (s1.equals(s2) && s2.equals(s3)) {
                        int payout = bet * 5; // Jackpot
                        balance += payout;
                        System.out.println("🎉 JACKPOT! You win " + payout + "!");
                    } else if (s1.equals(s2) || s2.equals(s3) || s1.equals(s3)) {
                        int payout = bet * 2; // Small win
                        balance += payout;
                        System.out.println("😊 You got a pair! You win " + payout + "!");
                    } else {
                        System.out.println("😢 You lost this round.");
                    }
                }
                case 2 -> {
                    System.out.println("👋 You exited the game with balance: " + balance);
                    isRunning = false;
                }
                default -> System.out.println("⚠ Enter a correct option.");
            }
        }

        scanner.close();
    }
}
