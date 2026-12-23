/* Manon HARMANT
 * Mioty RALITERASON
 * HB
 * Septembre 2026
 */
package tpjeu;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author raliterason
 */
public class TPJeu {

    /**
     * @param args the command line arguments
     */
  
    public static void main(String[] args) {
     Scanner sc; // On intinialise le scanner   
     sc = new Scanner(System.in); 
     
     Joueur joueur1,joueur2;
     System.out.println(" Joueur1 saisisez votre pseudo");
     String pseudo1=sc.nextLine();   // Pour pouvoir écrire le pseudo 
     joueur1=new Joueur(pseudo1); // On crée la varaible joueur 1 d'après la classe Joueur 
     joueur1.afficher(); // On affiche la grille du joueur 1 
     
     String rep;
     do { 
        System.out.println("Jouer contre l'ordinateur ? (o/n)");
        rep = sc.nextLine().trim();//enlève les espaces
    } while (!rep.equalsIgnoreCase("o") && !rep.equalsIgnoreCase("n"));//poser la question tant que la reponse n'est pas o ou n
    boolean contreOrdi = rep.equalsIgnoreCase("o");

     if (contreOrdi) {
        joueur2 = new Joueur();
        } else {
     System.out.println(" Joueur2 saisisez votre pseudo");
     String pseudo2=sc.nextLine();   // On fait la meme chose pour le joueur 2 
     joueur2=new Joueur(pseudo2);
     }
     joueur2.afficher();// On affiche la grille du joueur 2
    
     Joueur vainqueur = null;
     while (vainqueur == null) { //tant qu'il n'y a pas de vainqueur le tour continue
       if (contreOrdi) {
            joueur1.tourJeuIA(joueur2);
        } else {  
       joueur1.tourJeu(joueur2);
       }
     vainqueur = joueur1.desigVainq(joueur2);//on regarde si le joueur1 a gagné ou si le joueur2/adversaire a perdu
     
     if (vainqueur == null) {//pour que la partie s'arrête quand un joueur gagne               
            if (contreOrdi) {
                joueur2.tourJeuIA(joueur1);
            } else {
                joueur2.tourJeu(joueur1);
            }
            vainqueur = joueur2.desigVainq(joueur1);
        }
    }
     
     System.out.println("Fin de la partie");
     joueur1.afficher();
     joueur2.afficher();

  
     

     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
    
    
    }
    
}
