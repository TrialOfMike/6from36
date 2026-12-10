package app;

import java.util.Scanner;

import static app.Tools.*;

public class Main {
    private static int balance;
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

    private static int getGuess() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите ставку, кратную десяти");
        while (true) {
            if (sc.hasNextInt()) {
                int guess = sc.nextInt();
                if (guess % 10 == 0 && guess <= balance) {
                    return guess;
                }
            }
            System.out.println("Введите ЧИСЛО, кратное ДЕСЯТИ");
        }
    }

    static void main(String[] args) {
        System.out.println("Лотерея 6 из 36");
        getGuess();
        int[] list = new int[6];
        int r;
        for (int i = 0; i < 6; i++) {
            while ((eqAny(list, (r = (int) (Math.random() * 36 + 1))))) {} list[i] = r;
        }
        int[] guess = getGuesses();
        System.out.println("Принято!");
        System.out.println("Генерация комбинации...");
        System.out.println("Выигрышная комбинация: ");
        printList(list);
        System.out.println("Вы угадали " + countMatch(list, guess) + (" из 6"));
    }
}
