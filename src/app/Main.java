package app;

import java.io.*;
import java.util.Scanner;

import static app.Tools.*;

public class Main {
    static String login, password;
    private static int balance;
    private static final Scanner sc = new Scanner(System.in, System.console() != null ? System.console().charset() : java.nio.charset.StandardCharsets.UTF_8);

    static {
        System.out.println("\n\n\n\u001B[92mЛотерея \u001B[93m6 из 36\u001B[0m");
        System.out.println();
        System.out.println("\n\u001B[92mТаблица выигрышей: \n");
        System.out.println("\u001B[93mСовпадения\t| Выигрыш\u001B[0m");
        System.out.println("\u001B[92m0\t\t\u001B[93m| \u001B[92mx0");
        System.out.println("\u001B[92m1\t\t\u001B[93m| \u001B[92mx0");
        System.out.println("\u001B[92m2\t\t\u001B[93m| \u001B[92mx1");
        System.out.println("\u001B[92m3\t\t\u001B[93m| \u001B[92mx3");
        System.out.println("\u001B[92m4\t\t\u001B[93m| \u001B[91mx20");
        System.out.println("\u001B[92m5\t\t\u001B[93m| \u001B[91mx200");
        System.out.println("\u001B[92m6\t\t\u001B[93m| \u001B[91mx10000\u001B[0m");
        System.out.println("\nПожалуйста, пройдите авторизацию.");
        System.out.println("\nЕсли вы новичок - придумайте логин и пароль.");
        System.out.println("\nЕсли вы были здесь, Ваш баланс восстановится!");
        while (true) {
            System.out.println("\n\u001B[92mВведите логин\u001b[0m");
            login = sc.nextLine();
            if (login.indexOf('/') != -1 || login.indexOf(':') != -1) {
                System.out.println("В логине не должно быть : и /");
                continue;
            }
            System.out.println("\u001B[92mВведите пароль\u001b[0m");
            password = sc.nextLine();
            if (password.indexOf('/') != -1 || password.indexOf(':') != -1) {
                System.out.println("В пароле не должно быть : и /");
                continue;
            }
            else if (Save.getBalance(login, password) == -1) {
                System.out.println("Неверный пароль. Если вы здесь в первый раз, то выберите другой логин.");
                continue;
            }
            else if (Save.getBalance(login, password) == -2) {
                System.out.println("Ошибка! удалите файл balance.data - у него неверный формат!");
                System.exit(3);
            }
            else if (Save.getBalance(login, password) == -3) {
                System.out.println("\nВы зарегестрированы!");
                balance = 100;
            }
            else {
                System.out.println("\nВы успешно вошли!");
                balance = Save.getBalance(login, password);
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
            System.out.println("Введите 6 чисел через пробел\u001B[96m\n");
            String[] guesStr = sc.nextLine().split(" ");
            System.out.print("\u001B[0m");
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
            System.out.println("\n[ОШИБКА ВВОДА] повторите попытку");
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

    static void main() throws IOException, InterruptedException {
        if (balance == 0) {
            System.out.println("\u001b[31mВаш баланс - 0. Для Вас игра окончена.\u001b[0m");
            return;
        }

        Runtime.getRuntime().addShutdownHook(new Thread(() -> Save.saveBalance(login, password, balance)));
        System.out.println("\u001B[96m\nУ вас " + balance + " монет.\u001B[0m\n");
        int bet = getBet();
        System.out.println("\nПринято!\n");
        int[] list = randomize();
        int[] guess = getGuesses();
        System.out.println("\nПринято!\n");
        System.out.print("Генерация комбинации...");
        Thread.sleep(1000);
        System.out.print("\r\u001b[95mГенерация\u001b[0m комбинации...");
        Thread.sleep(1000);
        System.out.print("\r\u001B[95mГенерация комбинации\u001b[0m...");
        Thread.sleep(1000);
        System.out.println("\r\u001B[95mГенерация комбинации...\r\u001b[0m\n");
        Thread.sleep(1000);
        printList(list);
        System.out.println(" - Выигрышная комбинация");
        printList(guess);
        System.out.println(" - Ваша комбинация");
        int correct = countMatch(list, guess);
        System.out.println("\u001b[93m\nВы угадали " + correct + " из 6\u001b[0m\n");
        int win = 0;
        if (correct == 2) {
            win = bet;
        } else if (correct == 3) {
            win = bet * 3;
        }
        else if (correct == 4) {
            win = bet * 20;
        } else if (correct == 5) {
            win = bet * 200;
        } else if (correct == 6) {
            win = bet * 10000;
        }
        balance += win - bet;
        System.out.println("\u001b[92mВаш выигрыш: " + win + " монет\n");
        System.out.println("\u001b[96mУ вас теперь " + balance + " монет\u001b[m\n");
        if (balance == 0) {
            System.out.println("\u001b[91mДля Вас игра окончена.\u001b[0m");
            return;
        }
        System.out.println("Хотите сыграть ещё? (Введите \"да\" или \"нет\")");
        String ans;
        while (true) {
            if ((ans = sc.nextLine()).equalsIgnoreCase("да")) {
                System.out.println("\nВы выбрали повторить игру.");
                main();
                break;
            } else if (ans.equalsIgnoreCase("нет")) {
                System.out.println("\nВы выбрали закончить игру.");
                break;
            } else {
                System.out.println("Неправильный ввод. Повторите попытку.");
            }
        }
    }
}
