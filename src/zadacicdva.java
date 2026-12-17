import java.util.Scanner;

public class zadacicdva {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Unesite duljinu niza cijelih brojeva: ");
        int n = sc.nextInt();

        int[] poljebrojevi = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Unesite " + (i + 1) + ". broj: ");
            poljebrojevi[i] = sc.nextInt();
        }

        int najmanjibroj = poljebrojevi[0];
        int najvecibroj = poljebrojevi[0];

        for (int i = 0; i < n; i++) {

            if (poljebrojevi[i] < najmanjibroj) {
                najmanjibroj = poljebrojevi[i];
            }

            if (poljebrojevi[i] > najvecibroj) {
                najvecibroj = poljebrojevi[i];
            }
        }

        System.out.println("Najmanji broj u nizu brojeva je broj: " + najmanjibroj);
        System.out.println("Najveci broj u nizu brojeva je broj: " + najvecibroj);

    }
}