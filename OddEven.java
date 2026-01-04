import java.util.Scanner;

public class OddEven {
    public static void main(String[] args) {
        System.out.println("Enter your Number");
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        if(N%2==0){
            System.out.println("Number is Even");
        }else{
            System.out.println("number is Odd");
        }
        sc.close();
    }
}
