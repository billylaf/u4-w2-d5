package lafdilibilal.entities;

import java.util.NoSuchElementException;

public class boardGames extends games {
    private int nPlayers;
    private int mediaPartita;

    public boardGames(long idGame, String titolo, int annoPubblicazione, double prezzo, int nPlayers, int mediaPartita) {
        super(idGame, titolo, annoPubblicazione, prezzo);

        if (nPlayers < 2 || nPlayers > 10) {
            throw new NoSuchElementException("ATTENZIONE!! i giocatori devono essere compresi da min 2 a max di 10");
        }
        this.nPlayers = nPlayers;
        this.mediaPartita = mediaPartita;
    }

    public int getNumeroGiocatori() {
        return nPlayers;
    }

    public void setNumeroGiocatori(int nPlayers) {
        if (nPlayers < 2 || nPlayers > 10) {
            throw new NoSuchElementException("ATTENZIONE!! i giocatori devono essere compresi da min 2 a max di 10");
        }
        this.nPlayers = nPlayers;
    }

    public int getMediaPartita() {
        return mediaPartita;
    }

    public void setMediaPartita(int mediaPartita) {
        this.mediaPartita = mediaPartita;
    }

    @Override
    public String toString() {
        return "boardGames{" +
                "nPlayers=" + nPlayers +
                ", mediaPartita=" + mediaPartita +
                '}';
    }
}