package Day1_Oops_Concept;

public class reverse {
    public static void main(String[] args) {
        int n = 123;
        int rev = 0;

        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }

        System.out.println("Reverse = " + rev);
    }
}
