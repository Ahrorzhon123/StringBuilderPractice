import java.util.Scanner;
public class task5 {
    public static void main(String[] args){
        StringBuilder str = new StringBuilder();
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter the word to reverse: ");
        str.append(sc.nextLine());


        System.out.println("Original: " + str);
        System.out.println("Reversed: " + str.reverse());

    }
}
