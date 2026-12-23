public static void main(String[] args) {
     Scanner sc; // On intinialise le scanner   
     sc = new Scanner(System.in); 
     
     Joueur joueur1,joueur2;
     System.out.println(" Joueur1 saisisez votre pseudo");
     String pseudo1=sc.nextLine();   // Pour pouvoir écrire le pseudo 
     joueur1=new Joueur(pseudo1); // On crée la varaible joueur 1 d'après la classe Joueur 
     joueur1.afficher(); // On affiche la grille du joueur 1 

Joueur vainqueur = null;
     while (vainqueur == null) { //tant qu'il n'y a pas de vainqueur le tour continue
     joueur1.tourJeu(joueur2);
     vainqueur = joueur1.desigVainqueur(joueur2);//on regarde si le joueur1 a gagné ou si le joueur2/adversaire a perdu
     joueur2.tourJeu(joueur1);
     vainqueur = joueur2.desigVainqueur(joueur1);//on regarde si le joueur2 a gagné ou si le joueur1/adversaire a perdu
     }
     System.out.println("Fin de la partie");
  joueur1.afficher();
  joueur2.afficher();