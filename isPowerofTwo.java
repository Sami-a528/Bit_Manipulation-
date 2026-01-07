public class isPowerofTwo {
    public static boolean PrintisPowerofTwo(int n) {
        return (n & (n-1)) == 0;
    }
    public static void main(String[] args) {
        System.out.println(PrintisPowerofTwo(16));
    }
}
