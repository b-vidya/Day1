import java.util.*;

class PrimeNumbers{
    public static void main(String args[]){
     Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("Not a Prime Number");
        } 
        else {
            boolean isPrime = true;

            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;   // stop checking once divisor is found
                }
            }

            if (isPrime)
                System.out.println("Prime Number");
            else
                System.out.println("Not a Prime Number");
        }

        sc.close();
    }
}