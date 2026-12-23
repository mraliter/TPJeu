/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tpjeu;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author raliterason
 */
public class Joueur {

    private String pseudo;// pseudo du joueur
    private String ordinateur;
    private int nbreVides = 16; // La grille est composée de 16 cases qui sont toutes vides au début 
    private boolean medRouge;//indique si le joueur possède une médaille ou non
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
        String c1 = couleurs[a-1]; // On cherche dans la tableau la valeur de a et on l'associe à une nouvelle variable 
        String c2 = couleurs[b-1];//on met -1 pour que l'indice soit 0 à 3 comme

        boolean valide; // On crée une nouvelle variable pour vérifié le choix de couleur de l'utilisateur 
        String pion; // nouvelle variable pour lire le choix du joueur 
        System.out.print(pseudo + " Quel pion choisissez-vous entre le " + c1 + " ou le " + c2 + " ? ");
        pion = sc.nextLine().trim(); // Demandez le choix du joueur, on rajoute trim() pour enlever les espaces lors de la saisie de la réponse 
        valide = pion.equalsIgnoreCase(c1) || pion.equalsIgnoreCase(c2); // On définit la condition pour que valide soit vrai 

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

    public int[] placeCouleur(int coul) {
        Scanner sc;
        sc = new Scanner(System.in);

        int ligne; // Variable pour demander sur quelle ligne le joueur veut mettre son pion
        int colonne; // Variable pour demander sur quelle colonne le joueur veut mettre son pion
        boolean caseValide; // On crée une nouvelle variable pour vérifié le choix de case de l'utilisateur
        System.out.print(pseudo + ", quelle ligne choississez vous entre 1 et 4 ? ");
        ligne = sc.nextInt(); // Pour que l'utilisateur puisse saisir sa réponse 
        System.out.print("Quelle colonne choississez vous entre 1 et 4 ? ");
        colonne = sc.nextInt();// Pour que l'utilisateur puisse saisir sa réponse 
        caseValide = ligne >= 1 && ligne <= 4 && colonne >= 1 && colonne <= 4 && grille[ligne-1][colonne-1] == 0;  // On définit la conditions pour que valide soit vrai, que ligne et colonne soit entre 1 et 4 

        while (!caseValide) { // Boucle pour redemander au joueur son choix si le précédent était invalide 
            System.out.println("Cette case n'existe pas.");
            System.out.print("Quelle ligne choississez vous entre 1 et 4 ? ");
            ligne = sc.nextInt();
            System.out.print("Quelle colonne choississez vous entre 1 et 4 ? ");
            colonne = sc.nextInt();
            caseValide = ligne >= 1 && ligne <= 4 && colonne >= 1 && colonne <= 4 && grille[ligne - 1][colonne - 1] == 0; // on remet les conditions dans la boucle
        }

        System.out.println("Vous placez votre pion en ligne " + ligne + ", colonne " + colonne);

        int numeroPion = coul;
        // 1 = Rouge, 2 = Vert, 3 = Jaune, 4 = Bleu
        grille[ligne - 1][colonne - 1] = numeroPion;
        nbreVides = nbreVides - 1;
        
     return new int[]{ligne,colonne};//pour retourner les coordonnées du pion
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
                    if (i == j) { // Pareil pour la diagonale qui descend
                        nbDiag1++;
                    }
                    if (i + j == 3) { // Pour  la diagonale qui monte  les cases i et j respecte  i + j == 3
                        nbDiag2++;
                    }
                }
                if (grille[j][i] == coul) { //pour les colonnes 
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
        }
            return alignement;
        }// Fin verifAligne
 
 


    public void videGrille() {
    for (int i = 0; i < 4; i++) { // On vide la grille 
        for (int j = 0; j < 4; j++) {
            grille[i][j] = 0; } }
     nbreVides = 16; // On remet les compteurs à 0 
    } // fin vide grille 

    public void tourJeu(Joueur adv){
   
     Joueur joueur1 = this;
     Random rand;
     rand=new Random (); // variable qui permet de tirer au sort 
     int a= rand.nextInt(4)+1; // Tirer au sort un numéro entre 0 et 3, on rajoute +1 pour que ça soit entre 1 et 4
     int b= rand.nextInt(4)+1; // Pour avoir 2 couleurs 
   
     int tab[]={a,b}; // On définit tab qu'on va utiliser en tant que variable d'entrée
     int coul= joueur1.choixCouleur(tab); // permet de définir coul qui est la valeur de sortie de la méthode et d'appeler la méthode 
     
     int[] coord = joueur1.placeCouleur(coul); // On appelle la méthode placeCouleur pour le joueur1 et on stocke ses coordonnées
     joueur1.afficher(); // On réaffiche la grille avec le pion qu'il a placé 
     if (joueur1.verifAligne(coord)){ // On appelle la méthode qui permet de verifier si le joueur a fait un alignement 
        joueur1.videGrille();
     }
     
     int couladv;
         if (tab[0] == coul) {//si la couleur est la même que la première couleur tirée
        couladv = tab[1];//la couleur du pion de l'adversaire est la deuxième couleur tirée
    } else {
        couladv = tab[0];//la couleur du pion de l'adversaire est la première couleur tirée
    }
    coord = adv.placeCouleur(couladv);
    adv.afficher();//on affiche la grille de l'adversaire
    if (adv.verifAligne(coord)) {
        adv.videGrille();
    }

    }
    
    public int verifTermine(){
     if (medRouge && medVerte && medJaune && medBleue){ //si le joueur a gagné
    return 2;
     }
     if (nbreVides==0){ //si le joueur a perdu
         return 1;
     }
     return 0; //la partie n'est pas terminée
  }//fin verifTermine
 
 public Joueur desigVainq(Joueur adv) {
    int resJoueur = this.verifTermine(); //stocke le résultat du joueur selon verifTermine
    int resAdv = adv.verifTermine(); //stocke le resultat de l'adversaire selon verifTermine
    if (resJoueur == 2 || resAdv == 1) {
        return this; // le joueur a perdu ou l'adversaire a gagné
    }
    if (resAdv == 2 || resJoueur == 1) {
        return adv; // l'adversaire a gagné ou le joueur a perdu
    }
    return null; // la partie n'est pas terminée
 } //fin desigVainqueur
 
 
 //Pour l'ordinateur
 public Joueur(){
    this.pseudo = "ordinateur";
    medBleue = false; // Au début de la partie l'odrinateur n'a pas encore obtenu de médaille 
    medRouge = false;
    medJaune = false;
    medVerte = false;
    humain = false; // l'ordinateur n'est pas un humain 
    grille = new int[4][4]; // On fait une grille de 4x4
    } // fin du constructeur ordinateur 
 
 
 public int choixCouleurIA(int[] tabCoul, Joueur adv){
        int a = tabCoul[0];
        int b = tabCoul[1];
        int coulIA1 = choixIntelligent(a, adv);//valeur obtenue par la première couleur avec choixIntelligent
        int coulIA2 = choixIntelligent(b, adv);//valeur obtenue par la deuxième couleur avec choixIntelligent

    if (coulIA1 >= coulIA2) {
        return a;
    }
    return b;

 }//fin choixCouleurIA
 
 
 //méthode supplémentaire pour simplifier choixCouleurIA
 private int choixIntelligent(int coul, Joueur adv) { //méthode supplémentaire évaluant le choix le plus intelligent pour choixCouleurIA
    int coulIA = 0; //plus la valeur est elevéen plus la couleur est intéressante
    
    if (coul == 1) {
      if(medRouge){ 
       coulIA = coulIA - 5;//j'ai déjà la médaille donc pas besoin de jouer cette couleur     
      } else {
       coulIA = coulIA + 1;//je n'ai pas encore la médaille
      }
      if (adv.medRouge==false) {
       coulIA = coulIA + 1;//l'adversaire n'a pas encore la médaille donc il en a besoin
      }
    }
    
    if (coul == 2) {
      if(medVerte){
        coulIA = coulIA - 5;//j'ai déjà la médaille donc pas besoin de jouer cette couleur  
      } else {
        coulIA = coulIA + 1;//je n'ai pas encore la médaille
      }
      if (adv.medVerte==false) {
        coulIA = coulIA + 1;//l'adversaire n'a pas encore la médaille donc il en a besoin
      }
    }
    
    if (coul == 3) {
      if(medJaune){
       coulIA = coulIA - 5;//j'ai déjà la médaille donc pas besoin de jouer cette couleur     
      } else {
       coulIA = coulIA + 1;//je n'ai pas encore la médaille
      }
      if (adv.medJaune==false) {
       coulIA = coulIA + 1;//l'adversaire n'a pas encore la médaille donc il en a besoin
      }
    }
    
    if (coul == 4) {
      if(medBleue){
       coulIA = coulIA - 5;//j'ai déjà la médaille donc pas besoin de jouer cette couleur     
      } else {
       coulIA = coulIA + 1;//je n'ai pas encore la médaille
      }
      if (adv.medBleue==false) {
       coulIA = coulIA + 1;//l'adversaire n'a pas encore la médaille donc il en a besoin
      }
    }
    
    return coulIA;
    
   }//fin choixIntelligent
 
 
public int[] placeCouleurIA(int coul){
 int meilleureLigne = 1; //coordonnées de la meilleure place au départ
 int meilleureColonne = 1;
 int meilleurScore = 0; //la valeur du score doit être la plus petite possible
 boolean premiereTrouvee = false;   // aucune place libre vue au départ

 
 for (int i = 0; i < 4; i++) { //on parcourt la grille 
        for (int j = 0; j < 4; j++) {
            if (grille[i][j] == 0) { //si la case est libre
               int placeIA = placeIntelligent(coul, i, j);//valeur obtenue par cette place avec placeIntelligent
               
               if (!premiereTrouvee || placeIA > meilleurScore) {//si je n’ai encore rien trouvé, ou si cette place est meilleure que la meilleure actuelle
                    meilleurScore = placeIA;
                    meilleureLigne = i + 1;
                    meilleureColonne = j + 1;
                    premiereTrouvee = true; //on mémorise la place
                }
            }       
        }
 }   
    grille[meilleureLigne - 1][meilleureColonne - 1] = coul; // on écrit la couleur dans la case
    nbreVides = nbreVides - 1;  // il y a une case vide de moins
    return new int[] {meilleureLigne, meilleureColonne};
 
}//fin placeCouleurIA

        
//méthode supplémentaire pour simplifier PlaceCouleurIA      
private int placeIntelligent(int coul, int i, int j) {
 int placeIA = 0;
 int memeCoul;//compte le nombre de pions de la même couleur
 int autreCoul;//compte le nombre de pions d'une autre couleur
    
    //i=ligne, j=colonne, k=compteur/nuero de la case
    //pour la ligne
    memeCoul = 0;
    autreCoul = 0;
    for (int k = 0; k < 4; k++) {//on se déplace sur chaque case de la ligne
        if (grille[i][k] == coul) {//si c'est la couleur que je pose
            memeCoul++;
        } else if (grille[i][k] != 0) {//si un pion d'une autre couleur(pas vide)
            autreCoul++;
        }
    }
    if (autreCoul == 0) { //si la ligne n'est pas bloquée
        if (memeCoul == 3) { //si j'ai 3 pions de cette couleur
            placeIA = placeIA + 10; // le pion complète l'alignement donc c'est intéressant
        }
        else {
            placeIA = placeIA + 2 * memeCoul; // plus il y a de pions de ma couleur, mieux c'est
        } 
    }
    
    //pour la colonne
    memeCoul = 0;
    autreCoul = 0;
    for (int k = 0; k < 4; k++) {//on se déplace sur chaque case de la colonne
        if (grille[k][j] == coul) {//si c'est la couleur que je pose
            memeCoul++;
    } else if (grille[k][j] != 0) {//si un pion d'une autre couleur(pas vide)
            autreCoul++;   
        }
    }
    if (autreCoul == 0) { //si la ligne n'est pas bloquée
        if (memeCoul == 3) { //si j'ai 3 pions de cette couleur
            placeIA = placeIA + 10; // le pion complète l'alignement
        }
        else {
            placeIA = placeIA + 2 * memeCoul; // plus il y a de pions de ma couleur, mieux c'est
        }
    }
    
    //pour la diagonale vers le bas
    if (i == j) {//il faut que le numéro de la ligne et de la colonne soit le même car c'est la diagonale
        memeCoul = 0;
        autreCoul = 0;
        for (int k = 0; k < 4; k++) {//on se déplace sur chaque case de la colonne
            if (grille[k][k] == coul) {//si c'est la couleur que je pose
                memeCoul++; 
            }
            else if (grille[k][k] != 0) {//si un pion d'une autre couleur(pas vide)
                autreCoul++;
            }
        }
        if (autreCoul == 0) { //si la ligne n'est pas bloquée
            if (memeCoul == 3) { //si j'ai 3 pions de cette couleur
                placeIA = placeIA + 10; // le pion complète l'alignement
            }
            else { placeIA = placeIA + 2 * memeCoul; // plus il y a de pions de ma couleur, mieux c'est
            }
        }
    }
    
    //pour la diagonale vers le haut
    if (i + j == 3) {
        memeCoul = 0;
        autreCoul = 0;
        for (int k = 0; k < 4; k++) {//on se déplace sur chaque case de la colonne
            if (grille[k][3 - k] == coul) {//si c'est la couleur que je pose
                memeCoul++;
            } 
            else if (grille[k][3 - k] != 0) {//si un pion d'une autre couleur(pas vide)
                autreCoul++;
            } 
        }
        if (autreCoul == 0) { //si la ligne n'est pas bloquée
            if (memeCoul == 3) { //si j'ai 3 pions de cette couleur
                placeIA = placeIA + 10; // le pion complète l'alignement
            } 
            else { placeIA = placeIA + 2 * memeCoul; // plus il y a de pions de ma couleur, mieux c'est

            }
        }
    }
    return placeIA;
    
}//fin placeIntelligent


public void tourJeuIA(Joueur adv) {
    String[] couleurs = {"Rouge", "Vert", "Jaune", "Bleu"};
    Random rand = new Random();//initialisation de la variable qui permet de tirer au sort
    
    int a= rand.nextInt(4)+1; // Tirer au sort un numéro entre 0 et 3, on rajoute +1 pour que ça soit entre 1 et 4
     int b= rand.nextInt(4)+1; // Pour avoir 2 couleurs 
     int[] tabCoul={a,b}; // On définit tab qu'on va utiliser en tant que variable d'entrée
  
     
   int pion1;//premier pion choisi
    if (this.humain) {//si le joueour est l'humain
        pion1 = this.choixCouleur(tabCoul);
    } else {//si c'est l'ordinateur
        pion1 = this.choixCouleurIA(tabCoul, adv);
        System.out.println("L'ordinateur a choisi le pion " + couleurs[pion1 - 1] + " (" + pion1 + ")");

    }
    int pion2;//deuxième pion choisi
    if (tabCoul[0] == pion1) {//s'il avait choisi le premier pion tiré 
        pion2 = tabCoul[1];//il récupère le 2e pion tiré
    } else {
        pion2 = tabCoul[0];//il récupère le 1er pion tiré
    }
    
    int[] coord;//coordonnées du pion à placer
    if (this.humain) {
        coord = this.placeCouleur(pion1);
    } else {
        coord = this.placeCouleurIA(pion1);
        System.out.println("L'ordinateur place son pion en ligne " + coord[0] + ", colonne " + coord[1]);    
    }
    
    this.afficher();//on affiche la grille du this
    if (this.verifAligne(coord)) {
        this.videGrille();
    }
    
    if (adv.humain) {//si l'adersaire est humain
        coord = adv.placeCouleur(pion2);
    } else {
        System.out.println("L'ordinateur pose le pion " + couleurs[pion2 - 1] + " (" + pion2 + ")");
        coord = adv.placeCouleurIA(pion2);
        System.out.println("L'ordinateur place son pion en ligne " + coord[0] + ", colonne " + coord[1]);
    }
    
    adv.afficher();//on afffiche la grille de l'adversaire
    if (adv.verifAligne(coord)) {
        adv.videGrille();
    }
}//fin tourJeuIA

}//fin de la classe
