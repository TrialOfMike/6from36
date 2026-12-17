package app;

import java.io.*;
import java.util.Scanner;

import static app.Tools.*;

public class Main {
    static String login, password;
    private static int balance;
    private static final Scanner sc = new Scanner(System.in);

    static {
        System.out.println("Лотерея 6 из 36");
        System.out.println("Пожалуйста, пройдите авторизацию.");
        System.out.println("Если вы новичок - придумайте логин и пароль.");
        System.out.println("Если вы были здесь, Ваш баланс восстановится!");
        System.out.println("Хотите вывести список использованных логинов, чтобы придумать свой?");
        if (sc.nextLine().equalsIgnoreCase("да")) {
            System.out.println("Список исп. логинов:");
            for (String line : Save.readFile().split("\ns")) {
                System.out.println("\t" + line.split("/")[0]);
            }
        }
        while (true) {
            System.out.println("Введите логин");
            login = sc.nextLine();
            if (login.indexOf('/') != -1 || login.indexOf(':') != -1) {
                System.out.println("В логине не должно быть : и /");
                continue;
            }
            System.out.println("Введите пароль");
            password = sc.nextLine();
            if (password.indexOf('/') != -1 || password.indexOf(':') != -1) {
                System.out.println("В пароле не должно быть : и /");
                continue;
            }
            else if (Save.getBalance(login, password) == -1) {
                System.out.println("Неверный пароль");
                continue;
            }
            else if (Save.getBalance(login, password) == -2) {
                System.out.println("Ошибка! удалите файл balance.data - у него неверный формат!");
                System.exit(3);
            }
            else if (Save.getBalance(login, password) == -3) {
                System.out.println("Вы зарегестрированы!");
                balance = 100;
            }
            else {
                System.out.println("Вы успешно вошли");
            }
            break;
        }
    }

    private static int[] randomize() {
        int [] ret = new int[6];
        int r;
        for (int i = 0; i < 6; i++) {
            while ((eqAny(ret, (r = (int) (Math.random() * 36 + 1))))) {} ret[i] = r;
        }
        return ret;
    }

    private static int[] getGuesses() {
        try {
            System.out.println("6 чисел через пробел");

            String[] guesStr = sc.nextLine().split(" ");
            if (guesStr.length != 6)
                throw new NumberFormatException("Неверная длина массива");
            int[] guesses = new int[6];
            for (int i = 0; i < 6; i++) {
                guesses[i] = Integer.parseInt(guesStr[i]);
                if (!(guesses[i] >= 1 && guesses[i] <= 36))
                    throw new NumberFormatException("Число слишком большое или слишком маленькое");
            }
        if (isUnique(guesses))
            return guesses;
        else
            throw new ArrayStoreException("Число повторяется");
        } catch (Exception e) {
            System.out.println("[ОШИБКА ВВОДА] повторите попытку");
            return getGuesses();
        }
    }

    private static int getBet() {
        System.out.println("Введите ставку, кратную десяти");
        int g;
        while (true) {
            try {
                if (sc.hasNextInt()) {
                    if (((g = Integer.parseInt(sc.nextLine())) % 10 == 0) && g <= balance && g > 0)
                        return g;
                } else
                  sc.nextLine();
            } catch (NumberFormatException _) {}
            System.out.println("Неверный ввод. Повторите попытку");
        }
    }

    static void main() throws IOException {
        if (balance == 0)
            return;
        System.out.println("У вас " + balance + " монет.");
        int bet = getBet();
        System.out.println("Принято!");
        int[] list = randomize();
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
        if (balance == 0) {
            System.out.println("Для Вас игра окончена.");
            return;
        }
        System.out.println("Хотите сыграть ещё? (Введите \"да\" или \"нет\")");
        String ans;
        while (true) {
            if ((ans = sc.nextLine()).equalsIgnoreCase("да")) {
                System.out.println("Вы выбрали повторить игру.");
                main();
                break;
            } else if (ans.equalsIgnoreCase("нет")) {
                System.out.println("Вы выбрали закончить игру.");
                Save.saveBalance(login, password, balance);
                break;
            } else {
                System.out.println("Неправильный ввод. Повторите попытку.");
            }
        }
    }
}
