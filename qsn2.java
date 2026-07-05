//  You are given an integer n. Return the integer formed by placing the digits of n in reverse order.

// (Striver)

public class qsn2 {
    public int reverseNumber(int n) {
        int reversed = 0;

        while ( n != 0) {
            int digit = n % 10;
            
            if (reversed > Integer.MAX_VALUE / 10 || reversed < Integer.MIN_VALUE / 10){
             return 0;
            
            }
            reversed = reversed * 10 + digit;
            n = n / 10;
        }
        return reversed;
    }
}

