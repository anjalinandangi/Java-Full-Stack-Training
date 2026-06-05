package Day1_Oops_Concept;

public class Sum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4};

        int sum = 0;

        for (int i : arr) {
            sum += i;
        }

        System.out.println("Sum = " + sum);
    }
}