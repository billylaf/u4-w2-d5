package lafdilibilal.entities;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class collezione {
    public List<games> elenco = new ArrayList<>();

    //1////////////////////////////////////////////////////////////////////////////
    public boolean aggiungi(games gioco) {
        for (games elemento : elenco) {
            if (elemento.getIdGame() == gioco.getIdGame()) {
                throw new IllegalArgumentException("!!ATTENZIONE!! ID gia presente nel DB, mettere un ID diverso");
            }
        }
        elenco.add(gioco);
        return true;
    }

    //2//////////////////////////////////////////////////////////////////////////////
    public games searchId(long idGame) {
        return elenco.stream()
                .filter(x -> x.getIdGame() == idGame)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("gioco non presente nel DB"));
    }
    //2//////////////////////////////////////////////////////////////////////////////

    public List<games> searchPrice(double maxPrice) {
        if (maxPrice < 0) {
            throw new IllegalArgumentException("ATTENZIONE!! il prezzo inserito deve essere obbligatoriarmente POSITIVO!");
        }
        return elenco.stream().filter(x -> x.getPrezzo() < maxPrice).collect(Collectors.toList());
    }
    //4//////////////////////////////////////////////////////////////////////////////

    public List<games> searchForPlayers(int nPlayers) {
        List<games> risultato = elenco.stream()
                .filter(x -> x instanceof boardGames && ((boardGames) x).getNumeroGiocatori() == nPlayers)
                .collect(Collectors.toList());

        if (risultato.isEmpty()) {
            throw new NoSuchElementException("nessun gioco trovato!!");
        }
        return risultato;
    }

    //5/////////////////////////////////////////////////////////////////////////////
    public void removeById(long idGame) {
        boolean removed = elenco.removeIf(x -> x.getIdGame() == idGame);
        if (!removed) {
            throw new NoSuchElementException("nessun gioco trovato!!");
        }
    }

    //6/////////////////////////////////////////////////////////////////////////////
    public void updateGame(long idGame, games newGame) {
        games oldGame = searchId(idGame);
        int index = elenco.indexOf(oldGame);
        elenco.set(index, newGame);
    }


    //7////////////////////////////////////////////////////////////////////////////
    public void viewStatics() {
        if (elenco.isEmpty()) {
            System.out.println("elenco giochi vuoto :(, aggiungi dei giochi!");
            return;
        }

        long nVideogames = elenco.stream()
                .filter(g -> g instanceof videoGames)
                .count();

        long nBoardgames = elenco.stream()
                .filter(g -> g instanceof boardGames)
                .count();

        games expensive = elenco.stream()
                .max(Comparator.comparingDouble(games::getPrezzo))
                .orElse(null);

        double medium = elenco.stream()
                .mapToDouble(games::getPrezzo)
                .average().orElse(0);

        System.out.println("///////////////// Statistiche elenco din giochi //////////////////////////");
        System.out.println("videogames: " + nVideogames);
        System.out.println("board games: " + nBoardgames);
        System.out.println("plus expensive: " + expensive);
        System.out.println("media price " + medium);
    }

    public List<games> getElenco() {
        return elenco;
    }
}

