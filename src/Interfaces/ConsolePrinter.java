package Interfaces;

public class ConsolePrinter implements Printer{

    public static void main(String[] args) {
        System.out.println();
    }

    @Override
    public void print(String s) {
        System.out.print(s);
    }

}
