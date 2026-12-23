/* Manon HARMANT
 * Mioty RALITERASON
 * HB
 * Octobre 2026
 */
package tpjeu;

import java.util.Scanner;

/**
 *
 * @author manon
 */
public class Joueur {

    private String pseudo; // pseudo du joueur
    private int nbreVides = 16; // La grille est composé de 16 cases qui sont toutes vides au début 
    private boolean medRouge;
    private boolean medVerte;
    private boolean medJaune;
    private boolean medBleue;
    private int[][] grille;
    private boolean humain; // Pour savoir si le joueur est un humain ou pas

    public Joueur(String pseudo) { // On crée une méthpde joueur avec comme paramètre le pseudo 
        this.pseudo = pseudo; // pseudo du joueur
        medBleue = false; // Au début de la partie le joueur n'a pas encore obtenu de médaille 
        medRouge = false;
        medJaune = false;
        medVerte = false;
        humain = true; // le joueur est un humain 
        grille = new int[4][4]; // On fait une grille de 4x4
    } // fin de la méthode joueur 

    public void afficher() {
        System.out.print(pseudo); // On affiche le pseudo en haut de la grille pour savoir a quel joueur elle appartient 
        System.out.print(" ");// Permet de retourner à la ligne avant la prochaine instruction
        for (int i = 0; i < grille.length; i++) { // Numéroter les colonnes  
            System.out.print("  " + (i + 1));
        }
        System.out.println("");
        for (int i = 0; i < grille.length * 4; i++) { // Met une séparation entre les lignes et les colonnes 
            System.out.print("-");
        }
        System.out.println("");// Permet de retourner à la ligne avant la prochaine instruction 
        for (int i = 0; i < grille.length; i++) {
            System.out.print((i + 1) + "|");
            for (int j = 0; j < grille[i].length; j++) { // Afficher les 0 dans chaque case du tableau 
                System.out.print(" " + grille[i][j] + "|"); // Affiche les numéros en face des cases 
            }
            System.out.println("");  // Permet de retourner à la ligne avant la prochaine instruction
            for (int k = 0; k < grille.length * 4; k++) { // Met les séparations de lignes entre chaque lignes 
                System.out.print("-");
            }
            System.out.println("");// Permet de retourner à la ligne avant la prochaine instruction
        }
        System.out.println("0 correspond à une case vide, 1 à un pion Rouge, 2 à un pion Vert, 3 à un pion Jaune et 4 à un pion Bleu");
    } // fin de la méthode afficher 

    public int choixCouleur(int[] tabCoul) {
        Scanner sc;
        sc = new Scanner(System.in);
        int a = tabCoul[0];
        int b = tabCoul[1];
        String[] couleurs = {"Rouge", "Vert", "Jaune", "Bleu"};
        String c1 = couleurs[a]; // On cherche dans la tableau la valeurs de a et on l'associe à une nouvelle variable 
        String c2 = couleurs[b];

        boolean valide; // On crée une nouvelle variable pour vérifié le choix de couleur de l'utilisateur 
        String pion; // nouvelle variable pour lire le choix du joueur 
        System.out.print(pseudo + " Quel pion choisissez-vous entre le " + c1 + " ou le " + c2 + " ? ");
        pion = sc.nextLine().trim(); // Demandez le choix du joueur, on rajoute trim() pour enlever les espaces lors de la saisie de la réponse 
        valide = pion.equalsIgnoreCase(c1) || pion.equalsIgnoreCase(c2); // On définit la conditions pour que valide soit vrai 

        while (!valide) { // Boucle pour redemander au joueur son choix si le précédent était invalide
            System.out.print("Mauvaise couleur. Vous devez choisir entre le " + c1 + " ou le " + c2 + " ? ");
            pion = sc.nextLine().trim();
            valide = pion.equalsIgnoreCase(c1) || pion.equalsIgnoreCase(c2); // on remet les conditions dans la boucle
        }
        System.out.println("Vous avez choisi le pion " + pion);
        int numeroPion;
        if (pion.equalsIgnoreCase(c1)) {
            numeroPion = a + 1;      // 1 = Rouge, 2 = Vert, 3 = Jaune, 4 = Bleu
        } else {
            numeroPion = b + 1;
        }
        return numeroPion;
    }// Fin de choixCouleur 

    public int placeCouleur(int coul) {
        Scanner sc;
        sc = new Scanner(System.in);

        int ligne; // Variable pour demander sur quelle ligne le joueur veut mettre son pion
        int colonne; // Variable pour demander sur quelle colonne le joueur veut mettre son pion
        boolean caseValide; // On crée une nouvelle variable pour vérifié le choix de case de l'utilisateur
        System.out.print(pseudo + "Quelle ligne choississez vous entre 1 et 4 ? ");
        ligne = sc.nextInt(); // Pour que l'utilisateur puisse saisir sa réponse 
        System.out.print("Quelle colonne choississez vous entre 1 et 4 ? ");
        colonne = sc.nextInt();// Pour que l'utilisateur puisse saisir sa réponse 
        caseValide = ligne >= 1 && ligne <= 4 && colonne >= 1 && colonne <= 4 && grille[ligne][colonne] != 0;  // On définit la conditions pour que valide soit vrai, que ligne et colonne soit entre 1 et 4 

        while (!caseValide) { // Boucle pour redemander au joueur son choix si le précédent était invalide 
            System.out.println("Cette case n'existe pas.");
            System.out.print("Quelle ligne choississez vous entre 1 et 4 ? ");
            ligne = sc.nextInt();
            System.out.print("Quelle colonne choississez vous entre 1 et 4 ? ");
            colonne = sc.nextInt();
            caseValide = ligne >= 1 && ligne <= 4 && colonne >= 1 && colonne <= 4 && grille[ligne - 1][colonne - 1] != 0; // on remet les conditions dans la boucle
        }

        System.out.println("Vous placez votre pion en ligne " + ligne + ", colonne " + colonne);

        int numeroPion = coul;
        // 1 = Rouge, 2 = Vert, 3 = Jaune, 4 = Bleu
        grille[ligne - 1][colonne - 1] = numeroPion;
        nbreVides = nbreVides - 1;
        return coul;
    }// Fin place Couleur  

    public boolean verifAligne(int[] tabCoord) {
        String[] couleurs = {"Rouge", "Vert", "Jaune", "Bleu"}; // Je remets mon tableau pour pouvoir afficher la couleur de la médaille 
        int coul = grille[tabCoord[0] - 1][tabCoord[1] - 1];// Pour éviter de changer la variable je redéfinis coul 
        boolean alignement = false; // Pour savoir de quel couleur est l'alignement 

        int nbDiag1 = 0;
        int nbDiag2 = 0;

        for (int i = 0; i < 4; i++) { // On fait une boucle avec deux variables pour parcourir tout le tableau 
            int nbLigne = 0;
            int nbColonne = 0;
            for (int j = 0; j < 4; j++) { // i correspond aux lignes et j aux colonnes 
                if (grille[i][j] == coul) { // On vérifie s'il y a un pion dans la première case 
                    nbLigne++; // On ajoute +1 au nbLigne à chaque fois que la case est égale à coul
                    if (i == j) { // Pareil pour la diagonales qui descend
                        nbDiag1++;
                    }
                    if (i + j == 3) { // Pour  la diagonale qui monte  les cases i et j respecte  i + j == 3
                        nbDiag2++;
                    }
                }
                if (grille[j][i] == coul) { // On fait pour les colonnes 
                    nbColonne++;
                }
            }
            if (nbLigne == 4 || nbColonne == 4) { // Si nbLigne==4 ça veut dire que les 4 cases de la ligne sont identiques 
                alignement = true;
                if (coul == 1) { // Si il y a alignement on attribue les médailles selon la couleur de l'alignement 
                    medRouge = true;
                }
                if (coul == 2) {
                    medVerte = true;
                }
                if (coul == 3) {
                    medJaune = true;
                }
                if (coul == 4) {
                    medBleue = true;
                }
            }// Il y a donc un alignement si les conditions sont respecter 

            if (nbDiag1 == 4 || nbDiag2 == 4) { // Même chose pour les diagonales 
                alignement = true;
                if (coul == 1) { // On le remet dans l'autre boucle if, sinon on attribuerait pas les médailles pour les diagonales 
                    medRouge = true;
                }
                if (coul == 2) {
                    medVerte = true;
                }
                if (coul == 3) {
                    medJaune = true;
                }
                if (coul == 4) {
                    medBleue = true;
                }
            }
            if (alignement) {
                System.out.println("Bravo " + pseudo + ", vous avez obtenu la médaille " + couleurs[coul - 1] + " !");
                System.out.println("Vous devez maintenant  obtenir les médailles que vous n'avez toujours pas");
            }
            return alignement;
        }// Fin verifAligne
 
 


    public void videGrille() {

    } // fin vide grille 

}//fin de la classe

