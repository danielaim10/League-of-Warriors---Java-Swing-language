package org.example.entities;

//import org.example.entities.Credentials;

import java.util.ArrayList;
import java.util.TreeSet;

public class Account extends Credentials {
    private Information information;
    private ArrayList<Character> characters;
    private int nrgamesPlayed;

    public Account(Information information) {
        this.information = information;
        this.characters = new ArrayList<>();
        this.nrgamesPlayed = 0;
    }

    // clasa interna Information

    class Information {
        private Credentials credentials;
        private TreeSet<String> favoriteGames;
        private String name;
        private String country;

        public Information(Credentials credentials, String name, String country) {
            this.credentials = credentials;
            this.name = name;
            this.country = country;
            this.favoriteGames = new TreeSet<>();
        }

        public Credentials getCredentials() {
            return credentials;
        }

        public void addFavoriteGame(String game) {
            favoriteGames.add(game);
        }

        public TreeSet<String> getFavoriteGames() {
            return favoriteGames;
        }
    }

    public Information getInformation() {
        return information;
    }

    public void addCharacter(Character character) {
        characters.add(character);
    }

    public ArrayList<Character> getCharacters() {
        return characters;
    }

    public void incrementGamesPlayed() {
        nrgamesPlayed++;
    }

    public int getGamesPlayed() {
        return nrgamesPlayed;
    }
}
