package GAME;

import java.util.Random;
import LC.MyCircularLinkedList;

public class BottleGame {
    private MyCircularLinkedList<String> players;
    private Random random;

    public BottleGame() {
        this.players = new MyCircularLinkedList<>();
        this.random = new Random();
    }

    public void addPlayer(String name) {
        players.add(name);
    }

    public void spin() {
        if (players.isEmpty()) {
            System.out.println("Plus personne pour jouer !");
            return;
        }

        // 1. Calculer un nombre de rotations aléatoires
        int rotations = random.nextInt(players.size() * 2) + players.size();

        System.out.println("\nLa bouteille tourne " + rotations + " fois...");

        players.rotate(rotations);

        String eliminated = players.getFirst();

        System.out.println("La bouteille s'arrête sur : **" + eliminated + "**");
        System.out.println(eliminated + " est éliminé(e) et quitte le jeu !");

        players.removeAt(0);
    }

    public static void main(String[] args) {
        BottleGame game = new BottleGame();

        // Ajout des joueurs
        game.addPlayer("Tojosoa");
        game.addPlayer("Anissa");
        game.addPlayer("Rodilland");
        game.addPlayer("Sandra");
        game.addPlayer("Tsiory");

        System.out.println("=== LISTE DES JOUEURS ===");
        game.players.display();

        System.out.println("=== DÉBUT DU JEU DE LA BOUTEILLE ===");

        // On joue jusqu'à ce qu'il ne reste qu'un gagnant ou plus personne
        while (game.players.size() > 1) {
            game.spin();
            System.out.println("-- Les joueurs restants --");
            game.players.display();

            try { Thread.sleep(1500); } catch (InterruptedException e) {}
        }

        if (game.players.size() == 1) {
            System.out.println("\nLE GAGNANT FINAL EST : " + game.players.getFirst());
        }
    }
}