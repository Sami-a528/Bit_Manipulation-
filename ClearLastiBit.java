public class ClearLastiBit {
    public static int PrintClearLastiBit(int n, int i) {
        int bitMask = ((~0)<<i);
        return n & bitMask;
    }
    public static void main(String[] args) {
       System.out.println(PrintClearLastiBit(15, 2)); 
    }
}
