package MUSIC_PLAYER;

import java.time.Duration;

public class Morceau {
    private String title;
    private Duration duree;
    private String artist_name;

    // Constructeur
    public Morceau(String title, Duration duree, String artist_name) {
        this.title = title;
        this.duree = duree;
        this.artist_name = artist_name;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public Duration getDuree() {
        return duree;
    }

    public String getArtist_name() {
        return artist_name;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDuree(Duration duree) {
        this.duree = duree;
    }

    public void setArtist_name(String artist_name) {
        this.artist_name = artist_name;
    }

    @Override
    public String toString() {
        long minutes = duree.toMinutes();
        long secondes = duree.toSecondsPart();
        return String.format("%s - %s (%d:%02d)", artist_name, title, minutes, secondes);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Morceau morceau = (Morceau) obj;
        return title.equals(morceau.title) &&
                artist_name.equals(morceau.artist_name);
    }
}