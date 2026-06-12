package lafdilibilal;

import lafdilibilal.entities.boardGames;
import lafdilibilal.entities.collezione;
import lafdilibilal.entities.games;
import lafdilibilal.entities.videoGames;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {
        collezione collezione = new collezione();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("\n///////////////////////////// MENU ///////////////////////////////////");

            System.out.println("1) aggiungi videogame");

            System.out.println("2) aggiungi board game");

            System.out.println("3) cerca per ID");

            System.out.println("4) cerca per prezzo");

            System.out.println("5) cerca per numero players");

            System.out.println("6) elimina per ID");

            System.out.println("7) aggiorna elemento per ID");

            System.out.println("8) statistiche");

            System.out.println("0) esci");

            System.out.print("inserire numero del menu: ");

            int scelta;

            try {
                scelta = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("!ATTENZIONE! devi inserire un numero");
                scanner.nextLine();
                continue;
            }

            try {
                switch (scelta) {
                    case 1: {
                        System.out.print("inserire ID: ");
                        long id = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("inserire titolo: ");
                        String titolo = scanner.nextLine();

                        System.out.print("inserire anno: ");
                        int anno = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("inserire prezzo: ");
                        double prezzo = scanner.nextDouble();
                        scanner.nextLine();

                        System.out.print("inserire piattaforma (pc,playstation, xbox, nintento switch, mobile): ");
                        String piattaforma = scanner.nextLine();

                        System.out.print("durata gameplay: ");
                        double durata = scanner.nextDouble();
                        scanner.nextLine();

                        System.out.print("Genere (azione, rpg, fps, sport, simulazione, rp): ");
                        videoGames.Genere genere = videoGames.Genere.valueOf(scanner.nextLine());


                        videoGames videoGame = new videoGames(id, titolo, anno, prezzo, piattaforma, durata, genere);
                        collezione.aggiungi(videoGame);

                        System.out.println("!videogame aggiunto!");
                        break;
                    }

                    case 2: {
                        System.out.print("inserire ID: ");
                        long id = scanner.nextLong();
                        scanner.nextLine();

                        System.out.print("inserire titolo: ");
                        String titolo = scanner.nextLine();

                        System.out.print("inserire anno: ");
                        int anno = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("inserire prezzo: ");
                        double prezzo = scanner.nextDouble();
                        scanner.nextLine();

                        System.out.print("inserire numero player (2-10): ");
                        int numGiocatori = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("durata partita: ");
                        int durataPartita = scanner.nextInt();
                        scanner.nextLine();

                        boardGames boardGames = new boardGames(id, titolo, anno, prezzo, numGiocatori, durataPartita);
                        collezione.aggiungi(boardGames);

                        System.out.println("!board game aggiunto!");
                        break;
                    }

                    case 3: {
                        System.out.print("inserire ID: ");
                        long id = scanner.nextLong();
                        scanner.nextLine();

                        games searched = collezione.searchId(id);
                        System.out.println(searched);
                        break;
                    }

                    case 4: {
                        System.out.print("inserire il prezzo massimo: ");
                        double maxPrice = scanner.nextDouble();
                        scanner.nextLine();

                        List<games> result = collezione.searchPrice(maxPrice);
                        for (games g : result) {
                            System.out.println(g);
                        }
                        break;
                    }

                    case 5: {
                        System.out.print("inserire il numero players: ");
                        int num = scanner.nextInt();
                        scanner.nextLine();

                        List<games> result = collezione.searchForPlayers(num);
                        for (games g : result) {
                            System.out.println(g);
                        }
                        break;
                    }

                    case 6: {
                        System.out.print("inserire ID del game da eliminare: ");
                        long id = scanner.nextLong();
                        scanner.nextLine();

                        collezione.removeById(id);
                        System.out.println("!game rimosso!");
                        break;
                    }

                    case 7: {
                        System.out.print("inserire ID del game da aggiornare: ");
                        long id = scanner.nextLong();
                        scanner.nextLine();

                        games esistente = collezione.searchId(id);

                        if (esistente instanceof videoGames) {
                            System.out.print("inseire nuovo titolo: ");
                            String titolo = scanner.nextLine();

                            System.out.print("inseire nuovo anno: ");
                            int anno = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("inseire nuovo prezzo: ");
                            double prezzo = scanner.nextDouble();
                            scanner.nextLine();

                            System.out.print("inserire nuova piattaforma: ");
                            String platform = scanner.nextLine();

                            System.out.print("inserire nuova durata: ");
                            double durata = scanner.nextDouble();
                            scanner.nextLine();

                            System.out.print("inseire nuovo genere (azione, rpg, fps, sport, simulazione, rp): ");
                            videoGames.Genere genere = videoGames.Genere.valueOf(scanner.nextLine());

                            videoGames newGame = new videoGames(id, titolo, anno, prezzo, platform, durata, genere);
                            collezione.updateGame(id, newGame);

                        } else if (esistente instanceof boardGames) {
                            System.out.print("inserire muovo titolo: ");
                            String titolo = scanner.nextLine();

                            System.out.print("inserire muovo anno: ");
                            int anno = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("inserire muovo prezzo: ");
                            double prezzo = scanner.nextDouble();
                            scanner.nextLine();

                            System.out.print("inserire muovo numero giocatori (2-10): ");
                            int nPlayers = scanner.nextInt();
                            scanner.nextLine();

                            System.out.print("inserire nuova durata partita: ");
                            int durataPartita = scanner.nextInt();
                            scanner.nextLine();

                            boardGames newGame = new boardGames(id, titolo, anno, prezzo, nPlayers, durataPartita);
                            collezione.updateGame(id, newGame);
                        }
                        System.out.println("elemento aggiornato !");
                        break;
                    }

                    case 8: {
                        collezione.viewStatics();
                        break;
                    }

                    case 0: {
                        running = false;
                        System.out.println("!!SPEGNIMENTO PROGRAMMA!!");
                        break;
                    }

                    default:
                        System.out.println("INPUT NON VALIDO");
                }

            } catch (IllegalArgumentException | NoSuchElementException errore) {
                System.out.println("ATTENZIONE " + errore.getMessage());
            }
        }
    }
}