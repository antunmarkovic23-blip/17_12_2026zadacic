import java.util.Scanner;

public class oib {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String oib = sc.nextLine();
        int x = 10;

        if (oib.length() == 11) {
            for (int i = 0; i < 10; i++) {
                x = (x + oib.charAt(i) - '0') % 10;
                if (x == 0) x = 10;
                x = (x * 2) % 11;
            }

            if (11 - x == oib.charAt(10) - '0' || (x == 1 && oib.charAt(10) == '0'))
                System.out.println("OIB je valjan.");
            else
                System.out.println("OIB nije valjan.");
        } else
            System.out.println("OIB nije valjan.");
    }
}