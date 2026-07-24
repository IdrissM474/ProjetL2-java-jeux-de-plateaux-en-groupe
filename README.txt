

Nous avons travailler ( Idriss MAKHLOUF et  Yann NEGAA ) sur le projet le Desert Interdit.

1 - Les parties du sujet traitées

Au niveau des parties du sujet traité, nous estimons avoir implémenter et tester la totalité des parties 8.1, 8.2, 8.3 et 8.4.

Pour la partie 8.5, nous avons implémenter et tester : 
    - Le tirage des cartes tempêtes sous forme d'une pile de carte ( Stack ) qui de plus se remélange automatiquement une fois toute les cartes tempêtes épuisées.
    - Un tas pour les cartes équipements les classes et attributs sont bien définie dans le Jeu mais il n'est pas possible de tirer des cartes equipements au cours de la partie.
    - Le rôle de l'archéologue ( la totalité )
    - Le rôle de l'alpiniste ( la totalité )
    - Le rôle de l'explorateur ( peut se déplacer en diagonale hors utilisation de blaster car non implémenter )
    - Le role de porteuse d'eau ( démarre avec 6 portions d'eau au lieu de 5 ) conformément au règles de la partie 8.3


2 - Nos choix d'architecture

Au niveau de l'architecture, nous avons décidé de suivre une architecture MVC le plus fidèlement possible en nous appuyant sur le patron de conception Observateur / Observable vue en cours. Pour ce faire, nous avons décider de diviser notre projets en 5 packages : 
    - Package Modèle : contient les données à afficher et l'état interne du jeu :
                            -> Desert
                            -> Jeu
                            -> différentes Case ( Tuile, OeilTempete, Engrenage, Tunnel, Oasis, Mirage, Pisten IdLigne, IdColonne, Crash )
                            -> les cartes tempêtes ( CarteTempête, CarVentSouffle, CarteVagueChaleur, CarteDechaine )
                            -> les pieces de la machines
                            -> plusieurs type énumérés ( Dir, Difficulte, PieceMachine, Role, TypeCase, TypeEquipement, TypeStatut ) 
                            -> la classes Observale 
                            -> interface Observer

    - Package Vue : contient les classes permettant l'interface graphique
                            -> VueModele ( fenêtre principale qui contient toute les autres vue )
                            -> VueDesert ( rendu graphique de la classe Desert + représentation des joueurs )
                            -> VueJoueurs / VueJoueur ( états en temp réel des joueurs )
                            -> VueCommande ( boutton d'actions, de deplacement )
                            -> VueAcceuil ( ecran d'acceuil pour entrer les données avant de commencer une partie )
                            -> VueInfo ( informationns en temp réel de la partie )
                            -> VueBack ( fond d'une fenêtre graphique généralement une image au format .png )

    - Package Controleur : contient la logique des actions effectué par l'utilisateur
                            -> Controleur ( gère la logique des actions : deplcer, ramasser, utiliser, desabler, fin de tour )
                            -> ControleurAcceuil ( au lancement d'une partie, n'est pas très utile mais est surtout implémenter pour respecter le plus possible le modèle MVC )

                            -> Le type enum ModeAction
    - Package Images : contient les images nécessaire à l'interface graphique ( toutes les images sont au format .png )

    - Package Test : contient l'ensemble des tests effectué sur nos classes du modèle


    -- Hiérarchie des classes du Modèle

La classe abstraite " Case " est la classe mère de toutes les autres sous classe représentant des cases ( engrenage, oasis, tunnel, oeilTempete ). La classe " Case " nous permet de centraliser les attributs communs et méthodes abstraite nous permettant d'utiliser les liaisons dynamiques
    - La classe " Tuile " implémente le comportement commun de toutes les cases accessibles ( gestion du niveau de sable, des pieces ... ). Le reste des classes ( Piste, Engrenage, Tunnel ... ) hérite de la classe " Tuile " est définisse leur propre comportement ( couleur, effet, fonctionnalité ... )
    - la classe abstraite " CarteTempete " est la classe mère qui est utiliser   




3 - Les problèmes qui sont présents et que vous n'avez pas éliminer

Au niveau des problème toujours présent, nous avons :
    - le dimensionnage de certain JPanel ( par exemple VueMachine ou VueConsole ) qui ne se fait pas dynamiquement en fonction de la taille de l'écran mais à partir de valeur statique contrairement à VueDessert.
    - le fait qu'une piece du Jeu puisse se trouver dans l'oeil de la tempête en fonction des coordonnées de ces indices ligne et indice colonne. La piece peut théoriquement se retrouver sur cette case. Ce cas reste tous de même rare et sans conséquence grace car l'Oeil se déplace au fil de la partie.
    - CarteEquipement non jouable : la pile cartes équipements est bien initialiser et mélanger mais inutile en partie car non accessible
    - Role de l'explorateur incomplet : l'utilisation du blaster n'est pas implémentée.
     


4 - Les morceaux de code écrits à plusieurs ou empruntés ailleurs

Au niveau du code écrit, nous n'avons emprunté ou copier de code à aucune personne, nous nous somme juste contenté de débattre avec certain de nos camarades sur l'affichage graphique, leurs fonctionnalités ou leurs règles de jeu ( car le polycopié contredit parfois les règle officiel du jeu ).

L'ensemble des images.png nous permettant de réaliser l'affichage graphique ont été des images générées à l'intelligence artificielle ( le générateur d'image Nano Banana de Gemini ).Nous avons cherchez un style de jeu de plateau 2D avec un style qui se rapproche du pixel art 

De plus, nous avons utiliser l'intelligence artificielle ainsi qu'Oracle pour la compréhension et la prise en main de la bibliothèque Graphics 2D et certain type de JPanel / JFrame ( comme les JComboBox ou JScrollBar ).

Le seul morceau de code emprunté est la partie de code sur la gestion de l'emplacements de différents joueurs sur une même case ( généré par Gemini ) voici l'extrait emprunté : 
                " ArrayList<Joueur> surCase = new ArrayList<>();
                for (Joueur joueur : joueurs) {
                    if (joueur.getCase().getX() == i &&
                            joueur.getCase().getY() == j) {
                        surCase.add(joueur);
                    }
                }

                if (surCase.isEmpty()){
                    continue;
                }

                int x = j * TAILLE + (getWidth() - desert.SIZE * TAILLE) / 2;
                int y = i * TAILLE + (getHeight() - desert.SIZE * TAILLE) / 2;

                int centreX = x + TAILLE / 2;
                int centreY = y + TAILLE / 2;

                int rayon = TAILLE / 7;
                int distance = TAILLE / 4;

                for (int k = 0; k < surCase.size(); k++) {
                    int dx;
                    int dy;
                    Joueur joueur = surCase.get(k);

                    double angle = 2 * PI * k / surCase.size();

                    if( surCase.size() == 1 ){
                        dx = 0;
                        dy = 0;
                    } else {
                        dx = (int) (Math.cos(angle) * distance);
                        dy = (int) (Math.sin(angle) * distance);
                    }
                    int X = centreX + dx - rayon;
                    int Y = centreY + dy - rayon;

                    g.setColor( joueur.getRole().getColor() );
                    g.fillOval( X, Y, 2 * rayon, 2 * rayon );

                    Color contour = new Color( 0, 0, 0 );
                    if( surCase.get( k ).equals( this.ctrl.getCurrentJoueur() ) ){
                        contour = new Color( 255, 0, 0 );
                    }
                    g.setColor( contour );
                    g.drawOval(X, Y, 2 * rayon, 2 * rayon );

                } "
Cependant, nous avons modifié le code initialement généré par Gemini et estimons avoir compris le code.









