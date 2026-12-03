import java.util.Scanner;

public class Palindrome_str {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter String : ");
        String str = sc.next() + '\0';

        int len=0;
        while (str.charAt(len)!='\0')
            len++;
            
        int l=0,r=len-1,ispal=1;
        while (l<r) {
            if(str.charAt(l++)!=str.charAt(r--)){
                ispal=0;
                break;
            }
        }

        if(ispal==1)
            System.out.println("Palindrome String");
        else
            System.out.println("Not Palindrome String");
    }
}
