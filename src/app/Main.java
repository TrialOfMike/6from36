package app;

import java.util.Locale;
import java.util.Scanner;

import static app.Tools.*;

public class Main {
    private static int balance = 100;
    private static int[] getGuesses() {
        try {
            System.out.println("6 чисел через пробел");
            Scanner sc = new Scanner(System.in);
            String[] guesStr = sc.nextLine().split(" ");
            if (guesStr.length != 6)
                throw new NumberFormatException("Неверная длина массива");
            int[] guesses = new int[6];
            for (int i = 0; i < 6; i++) {
                guesses[i] = Integer.parseInt(guesStr[i]);
            }
            return guesses;
        } catch (Exception e) {
            System.out.println("[ОШИБКА ВВОДА] повторите попытку");
            return getGuesses();
        }
    }

    private static int getBet() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите ставку, кратную десяти");
        int g = 0;
        while (true) {
            if (sc.hasNextInt() && ((g = sc.nextInt())) % 10 == 0 && g <= balance) {
                return g;
            } else
                sc.nextInt();
            System.out.println("Повторите попытку");
        }
    }

    static void main(String[] args) {
        System.out.println("Лотерея 6 из 36");
        System.out.println("У вас " + balance + " монет.");
        int bet = getBet();
        System.out.println("Принято!");
        int[] list = new int[6];
        int r;
        for (int i = 0; i < 6; i++) {
            while ((eqAny(list, (r = (int) (Math.random() * 36 + 1))))) {} list[i] = r;
        }
        int[] guess = getGuesses();
        System.out.println("Принято!");
        System.out.println("Генерация комбинации...");
        printList(list);
        System.out.println(" - Выигрышная комбинация");
        printList(guess);
        System.out.println(" - Ваша комбинация");
        int correct = countMatch(list, guess);
        System.out.println("Вы угадали " + correct + (" из 6"));
        balance = balance - bet + (correct * bet);
        System.out.println("У вас теперь " + balance);
        System.out.println("Хотите сыграть ещё?");
        Scanner sc = new Scanner(System.in);
        if (sc.nextLine().equalsIgnoreCase("да")) {
            System.out.println("Вы выбрали повторить игру.");
            main(new String[1]);
        } else {
            System.out.println("Вы выбрали закончить игру. " +
                    "При этом Ваш баланс сбрасывается.");
        }
    }
}
