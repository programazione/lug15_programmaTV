package esercizio;

import java.time.LocalDateTime;

public class ProgrammaTVTest {
   
    private int canale;
    private LocalDateTime dataOraInizio;
    private int durataMinuti;

   
    public int getCanale() {
        return canale;
    }

    public void setCanale(int canale) {
        
        if (canale >= 1 && canale <= 999) {
            this.canale = canale;
        } else {
            System.out.println("Errore: Canale non valido! Impostato canale di default (1).");
            this.canale = 1; 
        }
    }

    public LocalDateTime getDataOraInizio() {
        return dataOraInizio;
    }

    public void setDataOraInizio(LocalDateTime dataOraInizio) {
        // Validazione: la registrazione non può essere programmata nel passato
        if (dataOraInizio != null && dataOraInizio.isAfter(LocalDateTime.now())) {
            this.dataOraInizio = dataOraInizio;
        } else {
            System.out.println("Errore: La data/ora inserita è nel passato! Impostata data/ora corrente.");
            this.dataOraInizio = LocalDateTime.now();
        }
    }

    public int getDurataMinuti() {
        return durataMinuti;
    }

    public void setDurataMinuti(int durataMinuti) {
        // Validazione: la durata deve essere un valore positivo
        if (durataMinuti > 0) {
            this.durataMinuti = durataMinuti;
        } else {
            System.out.println("Errore: La durata deve essere maggiore di 0 minuti! Impostata durata di default (30 min).");
            this.durataMinuti = 30;
        }
    }

   
    public void mostraDettagli() {
        System.out.println("\n--- DETTAGLI REGISTRAZIONE PIANIFICATA ---");
        System.out.println("Canale TV: " + canale);
        if (dataOraInizio != null) {
            System.out.printf("Data e Ora di inizio: %02d/%02d/%d %02d:%02d\n", 
                dataOraInizio.getDayOfMonth(), 
                dataOraInizio.getMonthValue(), 
                dataOraInizio.getYear(), 
                dataOraInizio.getHour(), 
                dataOraInizio.getMinute()
            );
            // Calcolo del fine registrazione per feedback all'utente
            LocalDateTime dataOraFine = dataOraInizio.plusMinutes(durataMinuti);
            System.out.printf("Data e Ora di fine:   %02d/%02d/%d %02d:%02d\n", 
                dataOraFine.getDayOfMonth(), 
                dataOraFine.getMonthValue(), 
                dataOraFine.getYear(), 
                dataOraFine.getHour(), 
                dataOraFine.getMinute()
            );
        }
        System.out.println("Durata: " + durataMinuti + " minuti");
        System.out.println("------------------------------------------");
    }
}