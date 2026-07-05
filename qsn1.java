// You are given an integer n. You need to return the number of digits in the number.

// The number will have no leading zeroes, except when the number is 0 itself.

// Count all Digits of a Number (STRIVER)

public class qsn1 {
    public int countDigit(int n) {
        // n zero hoga 
        if (n == 0)
            return 1;

        // n negative hua tho ? 
        int count = 0;
        int num = Math.abs(n);

        while (num > 0) {
            num = num / 10; // last digit 
            count++;
        }

        return count;

    }
}
