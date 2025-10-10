package java_core_hw_1;

public class variables {
    public static void main(String[] args) {
        System.out.println("Variables");
        int a = 20;
        int b = 10;
        int c = a - b;
        b = a + c;
        int d = b / c * 3;
        //Чому 5.5 не можна вказати тип float?
        double e = 5.5;
        //Як вгадати тип, який буде після обчислення?
        double g = d + e;


        System.out.println(c);
        System.out.println(b);
        System.out.println(d);
        System.out.println(e);
        System.out.println(g);
    }
}
