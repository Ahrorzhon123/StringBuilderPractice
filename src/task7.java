import java.util.Scanner;
public class task7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        System.out.println("Enter the sentence: ");
        sb.append(sc.nextLine());


       for (int i = 0; i < sb.length(); i++){
           if (sb.charAt(i) == ' ' ){
               sb.deleteCharAt(i);
               i--;
           }
       }

        System.out.println("Result: " + sb);

    }
}
