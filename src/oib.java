import java.util.Scanner;

public class oib {
    public static void main(String[] args) {
//
        Scanner sc = new Scanner(System.in);

        System.out.print("Unesite OIB: ");
        String oib = sc.nextLine();

        int x = 10;
        boolean valjan = true;

        if (oib.length() == 11) {

            for (int i = 0; i < 11; i++) {
                if (oib.charAt(i) < '0' || oib.charAt(i) > '9')
                    valjan = false;
            }

            for (int i = 0; i < 10 && valjan; i++) {
                x = (x + oib.charAt(i) - '0') % 10;
                if (x == 0) x = 10;
                x = (x * 2) % 11;
            }

            if (valjan && (11 - x) % 10 == oib.charAt(10) - '0')
                System.out.println("OIB je valjan.");
            else
                System.out.println("OIB nije valjan.");

        } else {
            System.out.println("OIB nije valjan.");
        }
    }
}