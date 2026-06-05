import java.util.Scanner;

public class SumOfPentagons {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int result = 0;
        while (s.hasNextInt()) {
            int n = s.nextInt();
            if (n < 0) {
                if (result == 0) {
                    System.out.println(0);
                    break;
                } else {
                    System.out.println(result);
                    break;
                }
            } 
            result += calc(n);
        }
        s.close();
    }

    private static int calc(int n) {
        return (int) Math.round((3*(Math.pow(n,2)) - n)/2);
    }
}