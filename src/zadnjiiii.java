import java.util.Scanner;

public class zadnjiiii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] r = sc.nextLine().split(" ");
        String novi = "";

        for (int i = 0; i < r.length; i++) {
            String obr = "";

            for (int j = r[i].length() - 1; j >= 0; j--)
                obr += r[i].charAt(j);

            if (r[i].equalsIgnoreCase(obr))
                System.out.println("Palindrom: " + r[i]);

            if ("aeiouAEIOU".indexOf(r[i].charAt(0)) >= 0)
                novi += "Java ";
            else novi += r[i] + " ";
        }

        System.out.println("Broj riječi: " + r.length);
        System.out.println(novi.trim());
    }
}