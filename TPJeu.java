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
    
    
    public static void main(String[] args) {
     Scanner sc; // On intinialise le scanner   
     sc = new Scanner(System.in); 
     Joueur joueur1,joueur2;
     System.out.println(" Joueur1 saisisez votre pseudo");
     String pseudo1=sc.nextLine();   // Pour pouvoir écrire le pseudo 
     joueur1=new Joueur(pseudo1); // On crée la varaible joueur 1 d'après la classe Joueur 
     joueur1.afficher(); // On affiche la grille du joueur 1 
     
     System.out.println(" Joueur2 saisisez votre pseudo");
     String pseudo2=sc.nextLine();   // On fait la meme chose pour le joueur 2 
     joueur2=new Joueur(pseudo2); 
     joueur2.afficher();
     
     Random rand;
     rand=new Random (); // variable qui permet de tirer au sort 
     int a= rand.nextInt(4); // Tirer au sort un numéro entre 0 et 3, on rajoute +1 pour que ça soit entre 1 et 4
     int b= rand.nextInt(4); // Pour avoir 2 couleurs 
     while (a==b){       // pour avoir 2 couleurs différentes 
         b=rand.nextInt(4);
         }
     int tab[]={a,b}; // On définit tab qu'on va utiliser en tant que variable d'entrée
     int coul= joueur1.choixCouleur(tab); // permet de définir coul qui est la valeur de sortie de la méthode et d'appeler la méthode 
     joueur1.placeCouleur(coul); // On appelle la méthode placeCouleur pour le joueur1
     joueur1.afficher(); // On réaffiche la grille avec le pion qu'il a placé 
     joueur1.verifAligne(); // On appelle la méthode qui permet de verifier si le joueur a fait un alignement 
    
    
    
    
    } // Fin du main 
      
    
    
    
    
     /*  
      for (int i = 0; i < 4; i++) { // On vide la grille 
        for (int j = 0; j < 4; j++) {
            grille[i][j] = 0; } }
     nbreVides = 16; // On remet les compteurs à 0 
     alignement=0;
     }
     
   // Faire la boucle de jeu   
  */
    
    
}
     
        
           


