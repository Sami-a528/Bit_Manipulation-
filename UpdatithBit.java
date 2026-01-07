public class UpdatithBit {
    public static int PrintClearithBit(int n, int i) {
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    public static int PrintUpdateithBit(int n, int i, int newBit) {
        n = PrintClearithBit(n, i);
        int bitMask = newBit<<i;
        return n | bitMask;
    }
    public static void main(String[] args) {
        System.out.println(PrintUpdateithBit(10, 2, 1));
    }
}
