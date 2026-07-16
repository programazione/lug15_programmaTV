package esercizio;

import java.time.LocalDateTime;
import java.util.Scanner;

public class ProgrammaTV {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ProgrammaTVTest reg = new ProgrammaTVTest();

        System.out.println("Pianificazione Registrazione TV");

        
        System.out.print("Inserisci il numero del canale (es. 1 - 999): ");
        int canale = scanner.nextInt();
        reg.setCanale(canale);

        
        System.out.println("\nInserimento data e ora di inizio registrazione:");
        System.out.print("Anno (es. 2026): ");
        int anno = scanner.nextInt();
        
        System.out.print("Mese (1-12): ");
        int mese = scanner.nextInt();
        
        System.out.print("Giorno (1-31): ");
        int giorno = scanner.nextInt();
        
        System.out.print("Ora (0-23): ");
        int ora = scanner.nextInt();
        
        System.out.print("Minuto (0-59): ");
        int minuto = scanner.nextInt();

        // Tentativo di costruzione della data e ora con gestione degli errori di input
        try {
            LocalDateTime dataOraInserita = LocalDateTime.of(anno, mese, giorno, ora, minuto);
            reg.setDataOraInizio(dataOraInserita);
        } catch (java.time.DateTimeException e) {
            System.out.println("Errore: Data o orario non validi dal punto di vista del calendario! Impostata data/ora corrente.");
            reg.setDataOraInizio(LocalDateTime.now());
        }

        // Input Durata
        System.out.print("\nInserisci la durata della registrazione in minuti: ");
        int durata = scanner.nextInt();
        reg.setDurataMinuti(durata);

        
        scanner.close();

        
        reg.mostraDettagli();
    }
}