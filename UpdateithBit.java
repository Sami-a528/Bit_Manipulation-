public class UpdateithBit {
    public static int PrintithBit(int n,int i) {
        int bitMask = 1<<i;
        return n | bitMask;
    }
    public static int PrintClearithBit(int n, int i) {
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    public static int PrintUpdateithBit(int n,int i,int newBit) {
        if(newBit==0){
            return PrintClearithBit(n, i);
        }else{
            return PrintithBit(n, i);
        }
    }
    public static void main(String[] args) {
        System.out.println(PrintUpdateithBit(10, 2, 1));
    }
}
