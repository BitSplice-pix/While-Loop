
import java.util.Scanner;

public class Loop {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome");

        int num = 1;
        while (num <= 10) {
            System.out.print(num);
            num = num + 1;
        }

        int count = 500;
        while (count >= 200) {
            System.out.println(count);
            count -= 1;
        }
        int i = 0;
        while (i < 5) {
            int inp = input.nextInt();
            System.out.println("Number is: " + inp);
            i++;
        }
    }

}
