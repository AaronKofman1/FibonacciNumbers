import java.math.BigInteger;
import java.time.Duration;
import java.time.Instant;

public class Main {
    // Method 1: Recursive (Inefficient) Fibonacci Calculation
    public static long recursiveFibonacci(int n) {
        if (n <= 1) return n;
        return recursiveFibonacci(n - 1) + recursiveFibonacci(n - 2);
    }

    // Method 2: Dynamic Programming Fibonacci Calculation
    public static BigInteger dynamicProgrammingFibonacci(int n) {
        if (n <= 1) return BigInteger.valueOf(n);

        BigInteger[] fibArray = new BigInteger[n + 1];
        fibArray[0] = BigInteger.ZERO;
        fibArray[1] = BigInteger.ONE;

        for (int i = 2; i <= n; i++) {
            fibArray[i] = fibArray[i-1].add(fibArray[i-2]);
        }

        return fibArray[n];
    }

    // Method 3: Matrix Exponentiation Fibonacci Calculation (Optional Extra Credit)
    public static BigInteger matrixFibonacci(int n) {
        if (n <= 1) return BigInteger.valueOf(n);

        // Initial matrix
        BigInteger[][] matrix = {
                {BigInteger.ZERO, BigInteger.ONE},
                {BigInteger.ONE, BigInteger.ONE}
        };

        // Matrix power calculation using repeated squaring
        BigInteger[][] result = matrixPower(matrix, n);

        return result[0][1];
    }

    // Helper method for matrix power calculation
    private static BigInteger[][] matrixPower(BigInteger[][] base, int n) {
        if (n <= 1) return base;

        if (n % 2 == 0) {
            BigInteger[][] halfPower = matrixPower(base, n / 2);
            return multiplyMatrix(halfPower, halfPower);
        } else {
            BigInteger[][] halfPower = matrixPower(base, (n - 1) / 2);
            BigInteger[][] multipliedMatrix = multiplyMatrix(halfPower, halfPower);
            return multiplyMatrix(multipliedMatrix, base);
        }
    }

    // Matrix multiplication helper
    private static BigInteger[][] multiplyMatrix(BigInteger[][] a, BigInteger[][] b) {
        BigInteger[][] result = new BigInteger[2][2];

        result[0][0] = a[0][0].multiply(b[0][0]).add(a[0][1].multiply(b[1][0]));
        result[0][1] = a[0][0].multiply(b[0][1]).add(a[0][1].multiply(b[1][1]));
        result[1][0] = a[1][0].multiply(b[0][0]).add(a[1][1].multiply(b[1][0]));
        result[1][1] = a[1][0].multiply(b[0][1]).add(a[1][1].multiply(b[1][1]));

        return result;
    }

    public static void main(String[] args) {
        // n0 set to 48
        int n0 = 48;

        // Method 1: Recursive Fibonacci
        System.out.println("Method 1: Recursive Fibonacci");
        Instant start = Instant.now();
        long recursiveResult = recursiveFibonacci(n0);
        Instant end = Instant.now();
        long recursiveTime = Duration.between(start, end).toMillis();
        System.out.printf("F(%d) = %d\n", n0, recursiveResult);
        System.out.printf("Execution Time: %d milliseconds\n\n", recursiveTime);

        // Method 2: Dynamic Programming Fibonacci
        System.out.println("Method 2: Dynamic Programming Fibonacci");
        start = Instant.now();
        BigInteger dpResult = dynamicProgrammingFibonacci(n0);
        end = Instant.now();
        long dpTime = Duration.between(start, end).toMillis();
        System.out.printf("F(%d) = %s\n", n0, dpResult);
        System.out.printf("Execution Time: %d milliseconds\n\n", dpTime);

        // Large Number Calculation for Method 2
        int largeN = 10000;
        System.out.println("Method 2: Large Fibonacci Number Calculation");
        start = Instant.now();
        BigInteger largeDpResult = dynamicProgrammingFibonacci(largeN);
        end = Instant.now();
        long largeDpTime = Duration.between(start, end).toMillis();
        System.out.printf("F(%d) digit count: %d\n", largeN, largeDpResult.toString().length());
        System.out.printf("Execution Time: %d milliseconds\n\n", largeDpTime);

        // Optional Method 3: Matrix Exponentiation
        System.out.println("Method 3: Matrix Exponentiation Fibonacci");
        start = Instant.now();
        BigInteger matrixResult = matrixFibonacci(n0);
        end = Instant.now();
        long matrixTime = Duration.between(start, end).toMillis();
        System.out.printf("F(%d) = %s\n", n0, matrixResult);
        System.out.printf("Execution Time: %d milliseconds\n\n", matrixTime);

        // Verify Methods 2 and 3 return same result for a smaller n
        int verifyN = 50;
        BigInteger method2Result = dynamicProgrammingFibonacci(verifyN);
        BigInteger method3Result = matrixFibonacci(verifyN);
        System.out.println("Method Verification:");
        System.out.printf("Method 2 result: %s\n", method2Result);
        System.out.printf("Method 3 result: %s\n", method3Result);
        System.out.printf("Results Match: %b\n", method2Result.equals(method3Result));
    }
}
