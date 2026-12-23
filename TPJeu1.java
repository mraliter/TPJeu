/* Manon HARMANT
 * Mioty RALITERASON
 * HB
 * Septembre 2026
 */
package tpjeu;

public class TPJeu {

    public static void main(String[] args) {
        String pseudo; // pseudo du joueur
        int nbreVides = 16; // La grille est composée de 16 cases qui sont toutes vides au début
        boolean medRouge; // indique si le joueur possède une médaille ou non
        boolean medVerte;
        boolean medJaune;
        boolean medBleue;
        int[][] grille = new int[4][4];

        System.out.println("Saisissez votre pseudo");

        System.out.print(" "); // Permet de retourner à la ligne avant la prochaine instruction
        for (int i = 0; i < grille.length; i++) { // Numéroter les colonnes
            System.out.print("  " + (i + 1));
        }
        System.out.println("");
        for (int i = 0; i < grille.length * 4; i++) { // Met une séparation entre les lignes et les colonnes
            System.out.print("-");
        }
        System.out.println(""); // Permet de retourner à la ligne avant la prochaine instruction
        for (int i = 0; i < grille.length; i++) {
            System.out.print((i + 1) + "|");
            for (int j = 0; j < grille[i].length; j++) { // Afficher les 0 dans chaque case du tableau
                System.out.print(" " + grille[i][j] + "|"); // Affiche les numéros en face des cases
            }
            System.out.println(""); // Permet de retourner à la ligne avant la prochaine instruction
            for (int k = 0; k < grille.length * 4; k++) { // Met les séparations de lignes entre chaque lignes
                System.out.print("-");
            }
            System.out.println(""); // Permet de retourner à la ligne avant la prochaine instruction
        }
    }
}
