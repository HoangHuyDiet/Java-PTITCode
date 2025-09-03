import java.util.*;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

       if (a > 0 && b > 0) { System.out.print(2*(a+b));
        System.out.print(" ");
        System.out.print(a*b);}
        else {
            System.out.print(0);
        }
    }
}
