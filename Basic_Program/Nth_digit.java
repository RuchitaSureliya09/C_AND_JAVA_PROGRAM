import java.util.Scanner;

public class Nth_digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter any number : ");
        int n = sc.nextInt();

        Nth_digit obj = new Nth_digit();
        int ans = obj.nthdigit(n);

        System.out.println("Output : "+ans);
    }

    int nthdigit(int n) {
        int num = 1;

        while (true) {
            int temp = num, digits = 0;

            while (temp > 0) {
                digits++;
                temp /= 10;
            }

            if (n <= digits) {
                int r = digits - n;
                while (r-- > 0)
                    num /= 10;

                return num % 10;
            }
            n -= digits;
            num++;
        }
    }
}