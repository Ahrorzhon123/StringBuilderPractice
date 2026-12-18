import java.util.Scanner;
public class task6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StringBuilder str = new StringBuilder();

        System.out.println("Enter the positive number: ");
        int n = sc.nextInt();

        if (n <= -1){
            System.out.println("Invallid number is negative");
            return;
        }

        for (int i = 1; i <= n; i++){
            str.append(i);

            if (i < n){
                str.append(", ");
            }
        }

        System.out.println("Result: " + str.toString());
    }
}
