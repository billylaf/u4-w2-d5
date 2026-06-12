package lafdilibilal.entities;

public class videoGames extends games {
    private String platform;
    private double durataGioco;
    private Genere genere;

    public videoGames(long idGame, String titolo, int annoPubblicazione, double prezzo, String platform, double durataGioco, Genere genere) {
        super(idGame, titolo, annoPubblicazione, prezzo);

        this.platform = platform;
        this.durataGioco = durataGioco;
        this.genere = genere;
    }

    public String getPiattaforma() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public double getDurataGioco() {
        return durataGioco;
    }

    public void setDurataGioco(double durataGioco) {
        this.durataGioco = durataGioco;
    }

    public Genere getGenere() {
        return genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    @Override
    public String toString() {
        return "videoGames{" +
                "platform='" + platform + '\'' +
                ", durataGioco=" + durataGioco +
                ", genere=" + genere +
                '}';
    }

    public enum Genere {
        azione, rpg, fps, sport, simulazione, rp
    }


}