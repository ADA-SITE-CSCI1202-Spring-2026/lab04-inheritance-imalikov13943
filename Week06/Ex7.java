package Week06;

public class Ex7 {
    public static void main(String[] args) {
        int a = 5;
        int b = 7;
        int minResult = MathDemo.min(a, b);
        int maxResult = MathDemo.max(a, b);
        int[] numbers = {a, b};
        int sumResult = MathDemo.sum(numbers);
        System.out.println("The minimum of " + a + " and " + b + " is " + minResult);
        System.out.println("The maximum of " + a + " and " + b + " is " + maxResult);
        System.out.println("The sum of " + a + " and " + b + " is " + sumResult);
    }
    
class MathDemo {
    
    public static boolean areEqual(String s1, String s2) {
        return s1.equals(s2);
    }
        public static int min(int a, int b) {
            return Math.min(a, b);
        }
        
        public static int max(int a, int b) {
            return Math.max(a, b);
        }
        
        public static int sum(int[] args) {
            int sum = 0;
            for (int i : args) {
                sum += i;
            }
            return sum;
        }
    }
}
    
/*The advantage of defining these methods as static is that they can be called without needing to create an instance of the MathDemo class.
 */