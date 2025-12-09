public class PrimeNumbersInRange {

    public static void main(String args[]) {
        int lowerLimit = 10;
        int upperLimit = 50;

        System.out.println("Prime numbers between " + lowerLimit + " and " + upperLimit + ":");
        for (int i = lowerLimit; i <= upperLimit; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}
