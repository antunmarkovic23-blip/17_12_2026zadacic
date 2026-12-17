import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite neki tekst:");

        String Unostekst = sc.nextLine();

        String[] rijeci = Unostekst.split(" ");

        String rezultat = "";
        for (int i = rijeci.length - 1; i >= 0; i--) {
            rezultat += rijeci[i] + " ";

            System.out.println(rezultat.trim());

        }
    }
}