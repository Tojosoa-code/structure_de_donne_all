package READING;

import LISTE_DOUBLE_LINK_CIRCULAIRE.MyDoublyCircularLinkedList;

public class CircularReadingList {

    private static class Book {
        String title;
        String author;
        int pages;
        boolean isRead;

        Book(String title, String author, int pages) {
            this.title = title;
            this.author = author;
            this.pages = pages;
            this.isRead = false;
        }

        @Override
        public String toString() {
            String status = isRead ? "✓" : "○";
            return String.format("[%s] %s by %s (%d pages)",
                    status, title, author, pages);
        }
    }

    private MyDoublyCircularLinkedList<Book> readingList;
    private int currentIndex;

    public CircularReadingList() {
        this.readingList = new MyDoublyCircularLinkedList<>();
        this.currentIndex = 0;
    }

    /**
     * Ajoute un livre à la liste de lecture
     */
    public void addBook(String title, String author, int pages) {
        Book book = new Book(title, author, pages);
        readingList.addLast(book);
        System.out.println("✓ Livre ajouté : " + title);
    }

    /**
     * Affiche tous les livres de la liste
     */
    public void displayAllBooks() {
        if (readingList.isEmpty()) {
            System.out.println("📚 Aucun livre dans la liste de lecture");
            return;
        }

        System.out.println("\n📚 LISTE DE LECTURE (" + readingList.size() + " livres)");
        System.out.println("═".repeat(60));

        for (int i = 0; i < readingList.size(); i++) {
            Book book = readingList.get(i);
            String marker = (i == currentIndex) ? "➤ " : "  ";
            System.out.println(marker + (i + 1) + ". " + book);
        }
        System.out.println("═".repeat(60) + "\n");
    }

    /**
     * Lit le livre actuel
     */
    public void readCurrentBook() {
        if (readingList.isEmpty()) {
            System.out.println("❌ Aucun livre à lire !");
            return;
        }

        Book currentBook = readingList.get(currentIndex);
        if (currentBook.isRead) {
            System.out.println("ℹ️  Vous avez déjà lu : " + currentBook.title);
        } else {
            currentBook.isRead = true;
            System.out.println("📖 Lecture terminée : " + currentBook.title);
            System.out.println("   " + currentBook.pages + " pages lues !");
        }
    }

    /**
     * Passe au livre suivant
     */
    public void nextBook() {
        if (readingList.isEmpty()) {
            System.out.println("❌ Aucun livre dans la liste !");
            return;
        }

        currentIndex = (currentIndex + 1) % readingList.size();
        Book nextBook = readingList.get(currentIndex);
        System.out.println("➡️  Livre suivant : " + nextBook.title);
    }

    /**
     * Revient au livre précédent
     */
    public void previousBook() {
        if (readingList.isEmpty()) {
            System.out.println("❌ Aucun livre dans la liste !");
            return;
        }

        currentIndex = (currentIndex - 1 + readingList.size()) % readingList.size();
        Book prevBook = readingList.get(currentIndex);
        System.out.println("⬅️  Livre précédent : " + prevBook.title);
    }

    /**
     * Affiche le livre actuel
     */
    public void displayCurrentBook() {
        if (readingList.isEmpty()) {
            System.out.println("❌ Aucun livre dans la liste !");
            return;
        }

        Book current = readingList.get(currentIndex);
        System.out.println("\n📖 LIVRE ACTUEL");
        System.out.println("═".repeat(50));
        System.out.println("   Titre : " + current.title);
        System.out.println("   Auteur : " + current.author);
        System.out.println("   Pages : " + current.pages);
        System.out.println("   Statut : " + (current.isRead ? "Lu ✓" : "Non lu ○"));
        System.out.println("═".repeat(50) + "\n");
    }

    /**
     * Supprime le livre actuel et passe au suivant
     */
    public void removeCurrentBook() {
        if (readingList.isEmpty()) {
            System.out.println("❌ Aucun livre à supprimer !");
            return;
        }

        Book removed = readingList.get(currentIndex);
        readingList.removeAt(currentIndex);
        System.out.println("🗑️  Livre supprimé : " + removed.title);

        if (!readingList.isEmpty()) {
            currentIndex = currentIndex % readingList.size();
        } else {
            currentIndex = 0;
        }
    }

    /**
     * Affiche les statistiques de lecture
     */
    public void displayStats() {
        if (readingList.isEmpty()) {
            System.out.println("📊 Aucune statistique disponible");
            return;
        }

        int totalBooks = readingList.size();
        int readBooks = 0;
        int totalPages = 0;
        int readPages = 0;

        for (int i = 0; i < totalBooks; i++) {
            Book book = readingList.get(i);
            totalPages += book.pages;
            if (book.isRead) {
                readBooks++;
                readPages += book.pages;
            }
        }

        System.out.println("\n📊 STATISTIQUES DE LECTURE");
        System.out.println("═".repeat(40));
        System.out.println("   Livres lus : " + readBooks + "/" + totalBooks);
        System.out.println("   Pages lues : " + readPages + "/" + totalPages);
        System.out.printf("   Progression : %.1f%%\n",
                (totalBooks > 0 ? (readBooks * 100.0 / totalBooks) : 0));
        System.out.println("═".repeat(40) + "\n");
    }

    /**
     * Fait tourner la liste de k positions
     */
    public void rotateList(int k) {
        if (readingList.isEmpty()) return;
        readingList.rotate(k);
        currentIndex = 0; // Réinitialiser l'index actuel
        System.out.println("🔄 Liste tournée de " + k + " positions");
    }

    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════╗");
        System.out.println("║    📚 LISTE DE LECTURE CIRCULAIRE 📚     ║");
        System.out.println("╚═══════════════════════════════════════════╝\n");

        CircularReadingList myList = new CircularReadingList();

        // Ajouter des livres
        System.out.println("--- Ajout des livres ---");
        myList.addBook("1984", "George Orwell", 328);
        myList.addBook("Le Petit Prince", "Antoine de Saint-Exupéry", 96);
        myList.addBook("Harry Potter à l'école des sorciers", "J.K. Rowling", 320);
        myList.addBook("L'Étranger", "Albert Camus", 159);
        myList.addBook("Le Seigneur des Anneaux", "J.R.R. Tolkien", 1178);

        myList.displayAllBooks();

        // Naviguer et lire
        System.out.println("\n--- Navigation et lecture ---");
        myList.displayCurrentBook();
        myList.readCurrentBook();

        myList.nextBook();
        myList.displayCurrentBook();
        myList.readCurrentBook();

        myList.nextBook();
        myList.nextBook();
        myList.displayCurrentBook();
        myList.readCurrentBook();

        myList.displayAllBooks();
        myList.displayStats();

        // Navigation circulaire
        System.out.println("\n--- Test de la circularité ---");
        System.out.println("Position actuelle : " +
                myList.readingList.get(myList.currentIndex).title);

        myList.nextBook();
        myList.nextBook();
        System.out.println("Après 2 × suivant");

        myList.previousBook();
        myList.previousBook();
        myList.previousBook();
        System.out.println("Après 3 × précédent (navigation circulaire)");

        myList.displayAllBooks();

        // Rotation
        System.out.println("\n--- Test de rotation ---");
        myList.rotateList(2);
        myList.displayAllBooks();

        // Suppression
        System.out.println("\n--- Suppression ---");
        myList.removeCurrentBook();
        myList.displayAllBooks();
        myList.displayStats();

        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║           📖 FIN DU PROGRAMME 📖         ║");
        System.out.println("╚═══════════════════════════════════════════╝");
    }
}