public class OddorEven {
    public static void PrintOddorEv(int n) {
        int bitmarks = 1;
        if((n & bitmarks) == 0){
            System.out.println("Even Number");
        }else{
            System.out.println("Odd Number");
        }
    }
    public static void main(String[] args) {
        PrintOddorEv(3);
        PrintOddorEv(8);
        PrintOddorEv(25);
    }
}
