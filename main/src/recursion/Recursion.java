package recursion;

public class Recursion {
    public static void main(String[] args) {
        countdown(10);
    }
    public static void countdown(int number){
        if (number < 1){
            return;
        }

        System.out.print(number + " ");

        countdown(number - 1);
    }
}
