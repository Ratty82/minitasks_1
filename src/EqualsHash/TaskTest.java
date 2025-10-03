package EqualsHash;

public class TaskTest {
    public static void main() {
        Task task1 = new Task(1,"a");
        Task task2 = new Task(1,"b");

        boolean result = task1.equals(task2);

        int hash1 = task1.hashCode();
        int hash2 = task2.hashCode();

        System.out.println("Result equals: " + result);
        System.out.println("Result hash1: " + hash1);
        System.out.println("Result hash2: " + hash2);
    }

}
