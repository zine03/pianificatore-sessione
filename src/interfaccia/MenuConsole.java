package interfaccia;

import logica.GestoreSessione;
import logica.GiornoPiano;
import modello.Esame;
import modello.GiornoSaltato;
import modello.Materiale;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MenuConsole {

    private final GestoreSessione gestore;
    private final Scanner scanner;

    public MenuConsole() {
        this.gestore = new GestoreSessione();
        this.scanner = new Scanner(System.in);
    }

    public void avvia() {
        System.out.println("=== PIANIFICATORE SESSIONE D'ESAME ===");
        boolean esegui = true;

        while (esegui) {
            if (gestore.getUtenteCorrente() == null) {
                esegui = menuAccesso();
            } else {
                menuPrincipale();
            }
        }
        System.out.println("Chiusura applicazione.");
    }

    private boolean menuAccesso() {
        System.out.println("\n1. Accedi");
        System.out.println("2. Registrati");
        System.out.println("0. Esci");
        System.out.print("Scelta: ");
        String scelta = scanner.nextLine().trim();

        try {
            switch (scelta) {
                case "1":
                    effettuaLogin();
                    break;
                case "2":
                    effettuaRegistrazione();
                    break;
                case "0":
                    return false;
                default:
                    System.out.println("Scelta non valida.");
            }
        } catch (Exception e) {
            System.out.println("Errore durante l'operazione: " + e.getMessage());
        }
        return true;
    }

    private void effettuaLogin() throws Exception {
        System.out.print("Matricola: ");
        String matricola = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        if (gestore.login(matricola, password)) {
            System.out.println("Benvenuto, " + gestore.getUtenteCorrente().getNome() + "!");
        } else {
            System.out.println("Credenziali non valide.");
        }
    }

    private void effettuaRegistrazione() throws Exception {
        System.out.print("Matricola: ");
        String matricola = scanner.nextLine().trim();
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();
        System.out.print("Cognome: ");
        String cognome = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        if (gestore.registraUtente(matricola, nome, cognome, password)) {
            System.out.println("Registrazione completata! Ora puoi effettuare il login.");
        } else {
            System.out.println("Registrazione non riuscita.");
        }
    }

    private void menuPrincipale() {
        System.out.println("\n--- MENU PRINCIPALE (" + gestore.getUtenteCorrente().getNome() +
                           " | Passo: " + gestore.getUtenteCorrente().getPasso() + ") ---");
        System.out.println("1. Aggiungi esame");
        System.out.println("2. Visualizza i miei esami");
        System.out.println("3. Segna esame come superato / Elimina esame");
        System.out.println("4. Registra giorno saltato o non disponibile");
        System.out.println("5. Visualizza giorni saltati");
        System.out.println("6. Gestione materiali e appunti (PDF/File)");
        System.out.println("7. Genera e visualizza piano di studio");
        System.out.println("8. Modifica il tuo passo di studio");
        System.out.println("9. Logout");
        System.out.print("Scelta: ");
        String scelta = scanner.nextLine().trim();

        try {
            switch (scelta) {
                case "1":
                    aggiungiEsame();
                    break;
                case "2":
                    mostraEsami();
                    break;
                case "3":
                    gestisciStatoEsame();
                    break;
                case "4":
                    aggiungiGiornoSaltato();
                    break;
                case "5":
                    mostraGiorniSaltati();
                    break;
                case "6":
                    menuMateriali();
                    break;
                case "7":
                    mostraPianoStudio();
                    break;
                case "8":
                    modificaPasso();
                    break;
                case "9":
                    gestore.logout();
                    System.out.println("Logout effettuato.");
                    break;
                default:
                    System.out.println("Scelta non valida.");
            }
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    private void aggiungiEsame() throws Exception {
        System.out.print("Nome corso: ");
        String nome = scanner.nextLine().trim();
        System.out.print("CFU: ");
        int cfu = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Difficolta (1-5): ");
        int difficolta = Integer.parseInt(scanner.nextLine().trim());
        if (difficolta < 1 || difficolta > 5) {
            System.out.println("La difficolta deve essere compresa tra 1 e 5.");
            return;
        }
        System.out.print("Data appello (YYYY-MM-DD): ");
        LocalDate data = LocalDate.parse(scanner.nextLine().trim());
        System.out.print("Giorni da riservare al ripasso finale: ");
        int ripasso = Integer.parseInt(scanner.nextLine().trim());

        if (gestore.aggiungiEsame(nome, cfu, difficolta, data, ripasso)) {
            System.out.println("Esame inserito correttamente.");
        }
    }

    private void mostraEsami() throws Exception {
        List<Esame> esami = gestore.getEsamiUtente();
        if (esami.isEmpty()) {
            System.out.println("Nessun esame registrato.");
            return;
        }
        System.out.println("\nI tuoi esami:");
        for (Esame e : esami) {
            System.out.println("[" + e.getId() + "] " + e);
        }
    }

    private void gestisciStatoEsame() throws Exception {
        mostraEsami();
        System.out.print("Inserisci ID esame (0 per annullare): ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        if (id == 0) return;

        System.out.print("1 = Segna SUPERATO | 2 = Elimina: ");
        String op = scanner.nextLine().trim();
        if ("1".equals(op)) {
            if (gestore.segnaEsameSuperato(id)) {
                System.out.println("Esame aggiornato a SUPERATO.");
            }
        } else if ("2".equals(op)) {
            if (gestore.eliminaEsame(id)) {
                System.out.println("Esame eliminato.");
            }
        }
    }

    private void aggiungiGiornoSaltato() throws Exception {
        System.out.print("Data (YYYY-MM-DD, invio per oggi): ");
        String inputData = scanner.nextLine().trim();
        LocalDate data = inputData.isEmpty() ? LocalDate.now() : LocalDate.parse(inputData);

        System.out.print("Tipo (1 = PROGRAMMATO, 2 = SALTATO): ");
        String sceltaTipo = scanner.nextLine().trim();
        String tipo = "1".equals(sceltaTipo) ? "PROGRAMMATO" : "SALTATO";

        System.out.print("Note (opzionale): ");
        String note = scanner.nextLine().trim();

        if (gestore.registraGiornoSaltato(data, tipo, note)) {
            System.out.println("Giorno registrato nel calendario.");
        }
    }

    private void mostraGiorniSaltati() throws Exception {
        List<GiornoSaltato> lista = gestore.getGiorniSaltati();
        if (lista.isEmpty()) {
            System.out.println("Nessun giorno saltato registrato.");
            return;
        }
        System.out.println("\nGiorni non disponibili:");
        for (GiornoSaltato g : lista) {
            System.out.println("- " + g.getData() + " [" + g.getTipo() + "] " + (g.getNote() != null ? g.getNote() : ""));
        }
    }

    private void menuMateriali() throws Exception {
        System.out.println("\n1. Carica un nuovo file (PDF/appunti) per un esame");
        System.out.println("2. Visualizza e apri materiali di un tuo esame");
        System.out.println("3. Cerca materiali condivisi per nome corso");
        System.out.print("Scelta: ");
        String scelta = scanner.nextLine().trim();

        if ("1".equals(scelta)) {
            mostraEsami();
            System.out.print("ID esame: ");
            int esameId = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Titolo materiale: ");
            String titolo = scanner.nextLine().trim();
            System.out.print("Percorso completo del file sul PC (es. /Users/tuonome/Desktop/appunti.pdf): ");
            String path = scanner.nextLine().trim().replace("'", "").replace("\"", "");
            System.out.print("Condividere con altri studenti? (s/n): ");
            boolean condiviso = "s".equalsIgnoreCase(scanner.nextLine().trim());

            if (gestore.caricaMateriale(esameId, titolo, path, condiviso)) {
                System.out.println("Materiale caricato e salvato!");
            } else {
                System.out.println("File non trovato al percorso indicato.");
            }
        } else if ("2".equals(scelta)) {
            mostraEsami();
            System.out.print("ID esame: ");
            int esameId = Integer.parseInt(scanner.nextLine().trim());
            List<Materiale> materiali = gestore.getMaterialiEsame(esameId);
            mostraEApriMateriali(materiali);
        } else if ("3".equals(scelta)) {
            System.out.print("Nome corso da cercare: ");
            String corso = scanner.nextLine().trim();
            List<Materiale> materiali = gestore.getMaterialiCondivisi(corso);
            mostraEApriMateriali(materiali);
        }
    }

    private void mostraEApriMateriali(List<Materiale> materiali) throws Exception {
        if (materiali.isEmpty()) {
            System.out.println("Nessun materiale trovato.");
            return;
        }
        for (int i = 0; i < materiali.size(); i++) {
            Materiale m = materiali.get(i);
            System.out.println((i + 1) + ". " + m.getTitolo() + " (" + m.getPath() + ")");
        }
        System.out.print("Numero del file da aprire (0 per tornare indietro): ");
        int idx = Integer.parseInt(scanner.nextLine().trim());
        if (idx > 0 && idx <= materiali.size()) {
            gestore.apriMateriale(materiali.get(idx - 1));
            System.out.println("Apertura file in corso...");
        }
    }

    private void mostraPianoStudio() throws Exception {
        List<GiornoPiano> piano = gestore.calcolaPianoStudio();
        if (piano.isEmpty()) {
            System.out.println("Nessun esame attivo da pianificare.");
            return;
        }
        System.out.println("\n=== PIANO DI STUDIO GIORNALIERO ===");
        for (GiornoPiano gp : piano) {
            System.out.println(gp);
        }
    }

    private void modificaPasso() throws Exception {
        System.out.println("Passo attuale: " + gestore.getUtenteCorrente().getPasso() + " (1.0 = standard, >1 = piu veloce, <1 = piu lento)");
        System.out.print("Nuovo passo (es. 0.8 oppure 1.2): ");
        double nuovoPasso = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
        if (gestore.aggiornaPasso(nuovoPasso)) {
            System.out.println("Passo aggiornato!");
        } else {
            System.out.println("Valore non valido.");
        }
    }
}