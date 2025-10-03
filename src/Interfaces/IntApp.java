package Interfaces;

public class IntApp {
    public static void main(String[] args) {
        Printer p = new ConsolePrinter();
        p.print("Hello");
        p.println(", world!");
        p.println("Ещё строка");
    }
}
