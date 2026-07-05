//  You are given an integer n. You need to check if the number is prime or not. Return true if it is a prime number, otherwise return false.

// A prime number is a number which has no divisors except 1 and itself.

 public class qsn6 { 
    public static boolean isPrime(int n) {
        if (n <= 1)
            return false;

        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0 ) {
                count++;
            }
        }
        //Agar sirf 2 he devisors hain ( 1 aur khud voo number)

        return count == 2;
    }
 }