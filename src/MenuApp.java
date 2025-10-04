import java.util.Scanner;

public class MenuApp {

    // Méthode pour l’addition
    public static int addition(int a, int b) {
        return a + b;
    }

    // Méthode pour la multiplication
    public static int multiplication(int a, int b) {
        return a * b;
    }

    // Méthode pour la moyenne avec varargs
    public static double moyenne(int... valeurs) {
        int total = 0;
        for (int v : valeurs) {
            total += v;
        }
        return (double) total / valeurs.length;
    }

    // Méthode pour trouver le maximum avec varargs
    public static int maximum(int... valeurs) {
        int max = valeurs[0];
        for (int v : valeurs) {
            if (v > max) {
                max = v;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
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
                    System.out.print("Entrez deux entiers : ");
                    int a1 = sc.nextInt();
                    int b1 = sc.nextInt();
                    System.out.println("Résultat : " + addition(a1, b1));
                    pause(sc);
                    break;

                case 2:
                    System.out.print("Entrez deux entiers : ");
                    int a2 = sc.nextInt();
                    int b2 = sc.nextInt();
                    System.out.println("Résultat : " + multiplication(a2, b2));
                    pause(sc);
                    break;

                case 3:
                    System.out.print("Combien de valeurs ? ");
                    int n = sc.nextInt();
                    if (n <= 0) {
                        System.out.println("Nombre de valeurs invalide !");
                        break;
                    }
                    int[] valeurs = new int[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print("Valeur " + (i + 1) + " : ");
                        valeurs[i] = sc.nextInt();
                    }
                    System.out.println("Moyenne : " + moyenne(valeurs));
                    pause(sc);
                    break;

                case 4:
                    System.out.print("Combien de nombres ? ");
                    int m = sc.nextInt();
                    if (m <= 0) {
                        System.out.println("Nombre invalide !");
                        break;
                    }
                    int[] entiers = new int[m];
                    for (int i = 0; i < m; i++) {
                        System.out.print("Nombre " + (i + 1) + " : ");
                        entiers[i] = sc.nextInt();
                    }
                    System.out.println("Maximum : " + maximum(entiers));
                    pause(sc);
                    break;

                case 0:
                    System.out.println("Fin du programme.");
                    break;

                default:
                    System.out.println("Option invalide !");
                    pause(sc);
            }

        } while (choix != 0);

        sc.close();
    }

    // Méthode pour mettre en pause (attente touche Entrée)
    public static void pause(Scanner sc) {
        System.out.println("Appuyez sur Entrée pour continuer...");
        sc.nextLine(); // vider la ligne précédente
        sc.nextLine(); // attendre appui sur Entrée
    }
}
