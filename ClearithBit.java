public class ClearithBit {
    public static int PrintClearithBit(int n, int i) {
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    public static void main(String[] args) {
        System.out.println(PrintClearithBit(10, 1));
    }
}
