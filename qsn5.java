// You are given an integer n. You need to check whether it is an armstrong number or not. Return true if it is an armstrong number, otherwise return false.

// An armstrong number is a number which is equal to the sum of the digits of the number, raised to the power of the number of digits.

public class qsn5 {
    public static boolean isArmstrong(int n) {
        int original = n;
        int sum = 0;

    // 1. Number of digits calculate karna
    String s = Integer.toString(n);
    int digits = s.length();

    // 2. Har digit ki power nikal kar sum karna
    int temp = n;
    while (temp > 0){
        int digit = temp % 10;
        sum += Math.pow(digit, digits);
        temp /=10;
    }
    // 3. Original number se compare karna
    return sum == original;
    }
}