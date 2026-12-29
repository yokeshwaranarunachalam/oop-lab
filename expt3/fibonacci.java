/*Name: YOKESHWARAN A, Reg.no: 2117250020528*/
import java.util.Scanner;
public class fibonacci {

    static int callCount = 0;

    public static int fib(int k) {

        callCount++;

        if (k == 0) {
            return 0;
        }

        if (k == 1) {
            return 1;
        }

        return fib(k - 1) + fib(k - 2);
    }

    public static void main(String[] args) {

        Scanner S = new Scanner(System.in);

        System.out.print("Enter number of terms: ");

        if (!S.hasNextInt()) {
            System.out.println("Invalid input");
            S.close();
            return;
        }

        int n = S.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
            S.close();
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.print(fib(i) + (i == n - 1 ? "" : " "));
        }

        System.out.println();
        callCount = 0;

        int nthValue = fib(n);

        System.out.println("Fibonacci value = " + nthValue);

        System.out.println("Function Calls = " + callCount);

        S.close();
        System.out.println("----------------------------");
    	System.out.println("Name: YOKESHWARAN A");
    	System.out.println("Reg. no: 2117250020528");
    	System.out.println("----------------------------");
    }
    
}