import java.util.Scanner;
public class problemP {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        int X = sc.nextInt();
 
        int firstdigit = X / 1000;
 
        if (firstdigit % 2 == 0)
            System.out.println("EVEN");
        else
            System.out.println("ODD");
    }
}

