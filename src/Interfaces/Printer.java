package Interfaces;

public interface Printer {

    void print(String s);

    default void println(String s){ print(s+"\n"); }
}
