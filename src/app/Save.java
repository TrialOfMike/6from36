package app;

import java.io.*;

public class Save {
    public static String readFile() {
        // Это именно для Main.static{}
        try (BufferedReader fr = new BufferedReader(new FileReader("balance.data"))) {
            return fr.readAllAsString();
        } catch (FileNotFoundException _){
        } catch (IOException e) {
            System.out.println("Неизвестная ошибка.");
            System.exit(1);
        }
        return "";
    }

    public static void saveBalance(String login, String password, int balance) {
        String content = null;
        try (BufferedReader fr = new BufferedReader(new FileReader("balance.data"))) {
            content = fr.readAllAsString();
        } catch (FileNotFoundException e){
            content = "";
        } catch (IOException e) {
            System.out.println("Неизвестная ошибка.");
            System.exit(1);
        }
        boolean found = false;
        for (String line : content.split("\n")) {
            if (line.startsWith(login + '/' + password + ':')) {
                content = content.replace(line, login + '/' + password + ':' + balance);
                found = true;
                break;
            }
        }
        if (!found) {
            content += '\n' + login + '/' + password + ':' + balance;
        }
        try (var fw = new FileWriter("balance.data")) {
            fw.write(content);
        } catch (IOException e) {
            System.out.println("Произошла ошибка IO. Скорее всего недостаточно места на диске.");
        }

    }

    public static int getBalance(String login, String password) {
        String content = "";
        try (BufferedReader fr = new BufferedReader(new FileReader("balance.data"))) {
            content = fr.readAllAsString();
        } catch (FileNotFoundException e){
            return 100;
        } catch (IOException e) {
            System.out.println("Неизвестная ошибка.");
            System.exit(1);
        }
        for (String line : content.split("\n")) {
            if (line.startsWith(login + '/')) {
                if (!(line.startsWith(login + '/' + password + ':')))
                    return -1;
                try {
                    return Integer.parseInt(Tools.removePrefix(line, login + '/' + password + ':'));
                } catch (NumberFormatException e) {
                    return -2;
                }
            }
        }
        return -3;
    }
}
