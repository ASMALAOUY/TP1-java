import java.util.Scanner;

public class TP1 {

    // Méthode pour addition
    public static void addition(Scanner sc) {
        System.out.print("Entrez le premier nombre : ");
        int a = sc.nextInt();
        System.out.print("Entrez le deuxième nombre : ");
        int b = sc.nextInt();
        System.out.println("Résultat = " + (a + b));
    }

    // Méthode pour multiplication
    public static void multiplication(Scanner sc) {
        System.out.print("Entrez le premier nombre : ");
        int a = sc.nextInt();
        System.out.print("Entrez le deuxième nombre : ");
        int b = sc.nextInt();
        System.out.println("Résultat = " + (a * b));
    }

    // Méthode pour moyenne
    public static void moyenne(Scanner sc) {
        System.out.print("Combien de nombres ? ");
        int n = sc.nextInt();
        double somme = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Entrez le nombre " + i + " : ");
            somme += sc.nextDouble();
        }
        System.out.println("Moyenne = " + (somme / n));
    }

    // Méthode pour trouver le plus grand
    public static void max(Scanner sc) {
        System.out.print("Combien de nombres ? ");
        int n = sc.nextInt();
        int max = Integer.MIN_VALUE;
        for (int i = 1; i <= n; i++) {
            System.out.print("Entrez le nombre " + i + " : ");
            int x = sc.nextInt();
            if (x > max) max = x;
        }
        System.out.println("Le plus grand nombre est : " + max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            // Affichage du menu
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Addition");
            System.out.println("2. Multiplication");
            System.out.println("3. Moyenne");
            System.out.println("4. Trouver le plus grand");
            System.out.println("0. Quitter");
            System.out.print("Choisissez une option : ");

            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    addition(sc);
                    break;
                case 2:
                    multiplication(sc);
                    break;
                case 3:
                    moyenne(sc);
                    break;
                case 4:
                    max(sc);
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Option invalide !");
            }

        } while (choix != 0);

        sc.close();
    }
}
