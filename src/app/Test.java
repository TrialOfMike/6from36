package app;
//Файл теста!
public class Test {
    public void main(String[] args) {
        Runnable tests[] = new Runnable[] {this::save, this::load};
        for (var test : tests)
            test.run();
    }
    public void save() {
        Save.saveBalance("login", "password", 10);
    }
    public void load() {
        System.out.println(Save.getBalance("login", "password"));
    }
}
