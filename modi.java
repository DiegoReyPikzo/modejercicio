import java.util.Scanner;
public class modi {
    public static void main(String[] args) {
        int num = 0; //I Defined a variable num for the input number
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to know if it's pair or impar: ");
        int num = sc.nextInt();

        if num % 2 == 0 { // This checks if the number is even
            System.out.println("The number is pair");
        } else {
            System.out.println("The number is impar");
    }   sc.close();
}