package java_core_hw_2;

public class Switch {
    public static void main(String[] args) {
        String dayOfWeek = "Wednesday";

        switch (dayOfWeek) {
            case "Monday":
                System.out.println("This is the first day of week!");
                break;
            case "Thursday":
                System.out.println("This is the second day of week!");
                break;
            case "Wednesday":
                System.out.println("The third day of week!");
                break;
            default:
                System.out.println("Entered day of week is incorrect!");
        }
    }
}
