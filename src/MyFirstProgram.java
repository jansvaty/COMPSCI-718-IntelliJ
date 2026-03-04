public class MyFirstProgram {
    public void start() {
        System.out.println("Hello JohnnySparrow88");
    }

    // All Java programs begin with the method: main().
    public static void main(String[] args) {
        MyFirstProgram p = new MyFirstProgram();
        p.start();
        System.out.println(48);
        System.out.println(48+57);
        System.out.println("\"What's up Jan\"");
        System.out.println("Let's test the double quotation mark on \"hello\"");

        final int DAYS_IN_A_WEEK = 7;
        final int WEEKS_IN_A_YEAR = 52;

        System.out.println(DAYS_IN_A_WEEK + WEEKS_IN_A_YEAR);

        int a = 8;
        double b = 6;
        double c = a;
        double num1 = 1.25;

        System.out.println(a / b);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}