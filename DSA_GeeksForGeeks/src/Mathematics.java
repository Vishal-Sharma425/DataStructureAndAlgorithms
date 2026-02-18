public class Mathematics {
   public static void main(String[] args) {
        //countingDigits of a given number
        int number = 4884;
        int counts = countingNumbers(number);
        System.out.println("Number : " + number);
        System.out.println("counts : " + counts);

        //method call for palindrome check
        boolean isPal = isPalindrome(number);
        if (isPal) System.out.println("Number is palindrome");
        else System.out.println("Number is not palindrome");

        //method call for factorial of a given number
        int factNumber = 5;
        int fact = factorial(factNumber);
        System.out.println("Factorial of " + factNumber + " is : " + fact);

        //naive method call for trailing zeros in factorial
        //here data overflowing problem can be occurred
        int countOfZerosNaive = naiveMethodTrailingZerosInfactorial(factorial(factNumber));
        System.out.println("countOfZeros by Naive Method : " + countOfZerosNaive);

        //efficient method call for trailing zeros in factorial
        //data overflowing problem is solved in this method
        int countOfZerosEfficient = efficientMethodTrailingZerosInfactorial(factNumber);
        System.out.println("countOfZeros by Efficient Method : " + countOfZerosEfficient);

        //method call to find out the HCF of two numbers
        int hcf = hcf(2, 3);
        System.out.println("Hcf of the numbers : " + hcf);

        //Naive method call to find LCM of two numbers
        int lcm = lcmNaive(24 , 18);
        System.out.println("lcm by naive method : "+lcm);

        //Efficient method call to find LCM to two numbers
        int lcmEfficient = efficientLcm(24,18);
        System.out.println("lcm by efficient method : "+lcmEfficient);

        //Naive method call to find if a number is prime
        int numToFindIsPrime = 23;
        boolean isPrime = isPrime(numToFindIsPrime);
        if (isPrime) System.out.println(numToFindIsPrime +" is Prime");
        else System.out.println(numToFindIsPrime +" is not Prime");

    }

    static int countingNumbers(int num) {
        int count = 0;
        while (num > 0) {

            num = num / 10;
            count++;
        }

        return count;
    }

    static boolean isPalindrome(int num) {
        int reverse = 0;
        int copy = num;
        while (num > 0) {
            reverse = reverse * 10 + num % 10;
            num = num / 10;
        }

        return (reverse == copy);
    }

    static int factorial(int num) {
        int fact = 1;
        int i;
        for (i = 2; i <= num; i++) {

            fact = fact * i;
        }


        return fact;
    }

    static int naiveMethodTrailingZerosInfactorial(int x) {
        int res = 0;
        while (x != 0) {
            if (x % 10 == 0)
                res++;
            x /= 10;
        }
        return res;
    }

    static int efficientMethodTrailingZerosInfactorial(int x) {
        int res = 0;
        for (int i = 5; i <= x; i = i * 5) {
            res = res + x / i;
        }

        return res;
    }

    static int hcf(int a, int b) {
        while (a != b) {
            if (a > b)
                a = a - b;
            else
                b = b - a;
        }
        return a;
    }
    static int lcmNaive(int a , int b){
        int res = Math.max(a,b);
        while (true){
            if (res % a == 0 && res % b == 0)
                return res;
            res++;
        }
    }

    static int efficientLcm(int a, int b) {
        return (a * b) / hcf(a, b);
    }

    static boolean isPrime(int num) {
        if (num == 1) return false;
        for (int i = 2; i < num; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }
}
