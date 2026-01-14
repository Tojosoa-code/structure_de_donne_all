import java.time.Duration;
import MUSIC_PLAYER.Morceau;
import MUSIC_PLAYER.ListeLecture;


public class MainMusicPlayer {
    public static void main(String[] args) {
        // Créer une liste de lecture
        ListeLecture maPlaylist = new ListeLecture();

        // Créer des morceaux
        Morceau m1 = new Morceau("Bohemian Rhapsody", Duration.ofMinutes(5).plusSeconds(55), "Queen");
        Morceau m2 = new Morceau("Stairway to Heaven", Duration.ofMinutes(8).plusSeconds(2), "Led Zeppelin");
        Morceau m3 = new Morceau("Hotel California", Duration.ofMinutes(6).plusSeconds(30), "Eagles");
        Morceau m4 = new Morceau("Imagine", Duration.ofMinutes(3).plusSeconds(3), "John Lennon");
        Morceau m5 = new Morceau("Smells Like Teen Spirit", Duration.ofMinutes(5).plusSeconds(1), "Nirvana");

        // Ajouter les morceaux à la playlist
        maPlaylist.ajouterMorceau(m1);
        maPlaylist.ajouterMorceau(m2);
        maPlaylist.ajouterMorceau(m3);
        maPlaylist.ajouterMorceau(m4);
        maPlaylist.ajouterMorceau(m5);

        // Afficher la liste
        maPlaylist.afficherListeLecture();

        // Commencer la lecture
        System.out.println("\n--- Commencer la lecture ---");
        maPlaylist.commencerLecture();

        // Naviguer dans la playlist
        System.out.println("\n--- Jouer le suivant ---");
        maPlaylist.jouerSuivant();
        maPlaylist.jouerSuivant();

        // Afficher la liste avec le morceau en cours
        maPlaylist.afficherListeLecture();

        // Jouer le précédent
        System.out.println("\n--- Jouer le précédent ---");
        maPlaylist.jouerPrecedent();

        // Afficher le morceau en cours
        maPlaylist.afficherMorceauEnCours();

        // Calculer la durée totale
        Duration duree = maPlaylist.dureeTotal();
        System.out.println("\nDurée totale : " + duree.toMinutes() + " minutes");

        // Supprimer un morceau
        System.out.println("\n--- Supprimer un morceau ---");
        maPlaylist.supprimerMorceau(m3);
        maPlaylist.afficherListeLecture();
    }
}
