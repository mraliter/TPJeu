/* Manon HARMANT
 * Mioty RALITERASON
 * HB
 * Septembre 2026
 */
package tpjeu;

import java.util.Scanner;
import java.util.Random;

/**
 *
 * @author manon
 */
public class TPJeu {

    /**
     * @param grille
     */
    public static void afficher(int[][] grille){ // methode qui permet d'afficher la grille de jeu 
        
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
            System.out.print((i+1) + "|");
            for (int j = 0; j < grille[i].length; j++) { // Afficher les 0 dans chaque case du tableau 
                System.out.print(" "+ grille[i][j]+ "|"); // Affiche les numéros en face des cases 
            }
            System.out.println("");  // Permet de retourner à la ligne avant la prochaine instruction
            for (int k = 0; k < grille.length * 4; k++) { // Met les séparations de lignes entre chaque lignes 
                System.out.print("-");
            }
            System.out.println("");// Permet de retourner à la ligne avant la prochaine instruction
         }
     }

     
    
    public static void main(String[] args) {
        String pseudo; // pseudo du joueur 
        int[][] grille = new int[4][4]; //la grille du joueur
        boolean medRouge;
        boolean medVerte;
        boolean medJaune;
        boolean medBleue;
        int nbreVides = 16; // cases vides au début de la partie 
        Scanner sc; 
        
      sc = new Scanner(System.in); // Enregistrer le pseudo 
     System.out.println("Saisisez votre pseudo");
      pseudo=sc.nextLine();   // Pour pouvoir écrire le pseudo 
      afficher(grille); // On appelle la méthode afficher pour afficher la grille initiale  
      
      Random rand;
      rand=new Random (); // variable qui permet de tirer au sort 
      String[] couleurs = {"Rouge", "Vert", "Jaune", "Bleu"};
      int a= rand.nextInt(4); // Tirer au sort un numéro entre 0 et 3, on rajoute +1 pour que ça soit entre 1 et 4
      int b= rand.nextInt(4); // Pour avoir 2 couleurs 
      while (a==b){       // pour avoir 2 couleurs différentes 
         b=rand.nextInt(4);
         }
      String c1=couleurs[a]; // On cherche dans la tableau la valeurs de a et on l'associe à une nouvelle variable 
      String c2=couleurs[b];
      
     boolean valide ; // On crée une nouvelle variable pour vérifié le choix de couleur de l'utilisateur 
     String pion ; // nouvelle variable pour lire le choix du joueur 
     System.out.print(pseudo + " Quel pion choisissez-vous entre le " + c1 + " ou le " + c2 + " ? ");
     pion=sc.nextLine().trim(); // Demandez le choix du joueur, on rajoute trim() pour enlever les espaces lors de la saisie de la réponse 
     valide = pion.equalsIgnoreCase(c1) || pion.equalsIgnoreCase(c2); // On définit la conditions pour que valide soit vrai 

      while (!valide){ // Boucle pour redemander au joueur son choix si le précédent était invalide
         System.out.print("Mauvaise couleur. Vous devez choisir entre le " + c1 + " ou le " + c2 + " ? ");
         pion = sc.nextLine().trim();  
         valide = pion.equalsIgnoreCase(c1) || pion.equalsIgnoreCase(c2); // on remet les conditions dans la boucle
       }
     System.out.println("Vous avez choisi le pion "+ pion );
      
     int ligne; // Variable pour demander sur quelle ligne le joueur veut mettre son pion
     int colonne; // Variable pour demander sur quelle colonne le joueur veut mettre son pion
     boolean caseValide; // On crée une nouvelle variable pour vérifié le choix de case de l'utilisateur

     System.out.print("Quelle ligne choississez vous entre 1 et 4 ? ");
     ligne = sc.nextInt(); // Pour que l'utilisateur puisse saisir sa réponse 
     System.out.print("Quelle colonne choississez vous entre 1 et 4 ? ");
     colonne = sc.nextInt();// Pour que l'utilisateur puisse saisir sa réponse 
     caseValide = ligne >= 1 && ligne <= 4 && colonne >= 1 && colonne <= 4 ;  // On définit la conditions pour que valide soit vrai, que ligne et colonne soit entre 1 et 4 

     while (!caseValide) { // Boucle pour redemander au joueur son choix si le précédent était invalide 
      System.out.println("Cette case n'existe pas.");
     System.out.print("Quelle ligne choississez vous entre 1 et 4 ? ");
     ligne = sc.nextInt();
     System.out.print("Quelle colonne choississez vous entre 1 et 4 ? ");
     colonne = sc.nextInt();
     caseValide = ligne >= 1 && ligne <= 4 && colonne >= 1 && colonne <= 4  ; // on remet les conditions dans la boucle
            }

      System.out.println("Vous placez votre pion en ligne " + ligne + ", colonne " + colonne);    
        
     int numeroPion;
     if (pion.equalsIgnoreCase(c1)) {
         numeroPion = a + 1;      // 1 = Rouge, 2 = Vert, 3 = Jaune, 4 = Bleu
         } 
     else {
          numeroPion = b + 1; }
     grille[ligne - 1][colonne - 1] = numeroPion;
     nbreVides = nbreVides- 1;
     afficher(grille);
    int alignement = 0; // Pour savoir de quel couleur est l'alignement 
     
     int nbDiag1 = 0; 
     int nbDiag2 = 0; 

for (int i = 0; i < 4; i++) { // on fait une boucle pour pouvoir parcourir le tableau
    int nbLigne = 0;
    int nbColonne = 0;

    for (int j = 0; j < 4; j++) { // ligne i : on parcourt les colonnes j
        
        if (grille[i][j] == numeroPion) {
            nbLigne++; // On ajoute 1 à nblignes car on va s'en servir pour vérfier que les 4 numéros sont égo 
            if (i == j) {
                nbDiag1++;
            }
            if (i + j == 3) { // Pour  la diagonale qui monte  les cases i et j respecte  i + j == 3
                nbDiag2++;
            }
        }

        if (grille[j][i] == numeroPion) { 
            nbColonne++;
        }
        }

    if (nbLigne == 4 || nbColonne == 4) {
        alignement  = numeroPion;
    }
     }

     if (nbDiag1 == 4 || nbDiag2 == 4) {
       alignement = numeroPion;
       }
       
       if (alignement == 1) {
       medRouge = true;}
      if (alignement == 2) {
     medVerte = true;
     }
     if (alignement  == 3) {
     medJaune = true;
     } 
     if (alignement == 4) {
     medBleue = true;
     }
     if(alignement!=0){
         System.out.println("Bravo " + pseudo + ", vous avez obtenu la médaille " + couleurs[alignement - 1] + " !");
      for (int i = 0; i < 4; i++) { // On vide la grille 
        for (int j = 0; j < 4; j++) {
            grille[i][j] = 0;
        }
      }
     nbreVides = 16; // On remet les compteurs à 0 
     alignement=0;
     }
     
   // Faire la boucle de jeu   
    
    
    
    }



}
     
        
           


