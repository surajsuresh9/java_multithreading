package multithreading.sequential;

public class SequentialDataExecution {
    public static void main(String[] args) {
        demo1();
        System.out.println("--------");
        demo2();
    }

    private static void demo1() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Demo1: " + i);
        }
    }

    private static void demo2() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Demo1: " + i);
        }
    }
}
