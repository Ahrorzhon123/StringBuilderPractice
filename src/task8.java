import java.util.Scanner;
public class task8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        System.out.println("Enter text with numbers: ");
        sb.append(sc.nextLine());

        for (int i = 0; i < sb.length(); i++){
            char c = sb.charAt(i);
            if (c  >= '0' && c <= '9'){
                sb.setCharAt(i, '*');
            }
        }
        System.out.println("Result: " + sb);
    }
}
