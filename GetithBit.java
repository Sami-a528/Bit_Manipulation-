public class GetithBit {
    public static int PrintithBit(int n,int i) {
        int bitMask = 1<<i;
        if((n & bitMask)==0){
            return 0;
        }else{
            return 1;
        }
    }
    public static void main(String[] args) {
        System.out.println(PrintithBit(10, 4));
    }
}
