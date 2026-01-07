public class CountSetBits {
    public static int PrintCountSetBits(int n) {
        int count = 0;
        while (n>0) {
            if((n & 1) != 0){  //Check Our LSB
                count++;
            }
            n = n>>1;
        }
        return count;
    }
    public static void main(String[] args) {
       System.out.println(PrintCountSetBits(10)); 
    }
}
