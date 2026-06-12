package lafdilibilal.entities;


import java.util.NoSuchElementException;

public class games {
    private long idGame;
    private String titolo;
    private int annoPubblicazione;
    private double prezzo;

    public games(long idGame, String titolo, int annoPubblicazione, double prezzo) {
        if (prezzo < 0) {
            throw new NoSuchElementException("ATTENZIONE!! prezzo inferiore a zero, inserire un prezzo superiore a zero");
        }
        this.idGame = idGame;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.prezzo = prezzo;
    }

    public long getIdGame() {
        return idGame;
    }

    public void setIdGame(long idGame) {
        this.idGame = idGame;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public int getAnnoPubblicazione() {
        return annoPubblicazione;
    }

    public void setAnnoPubblicazione(int annoPubblicazione) {
        this.annoPubblicazione = annoPubblicazione;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        if (prezzo < 0) {
            throw new NoSuchElementException("ATTENZIONE!! prezzo inferiore a zero, inserire un prezzo superiore a zero");
        }
        this.prezzo = prezzo;
    }

    @Override
    public String toString() {
        return "games{" +
                "\n idGame=" + idGame +
                "\n titolo='" + titolo + '\'' +
                "\n annoPubblicazione=" + annoPubblicazione +
                "\n prezzo=" + prezzo +
                '}';
    }
}
