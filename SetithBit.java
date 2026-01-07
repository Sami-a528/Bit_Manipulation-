public class SetithBit {
    public static int PrintithBit(int n,int i) {
        int bitMask = 1<<i;
        return n | bitMask;
    }
    public static void main(String[] args) {
       System.out.println(PrintithBit(10, 2)); 
    }
}
