import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // === SCELTA TIPO DI EVENTO ===
            System.out.print("Vuoi creare (1) Evento o (2) Concerto? ");
            int scelta = Integer.parseInt(scanner.nextLine());

            System.out.print("Inserisci il titolo: ");
            String titolo = scanner.nextLine();

            System.out.print("Inserisci la data (formato dd/MM/yyyy): ");
            LocalDate data = LocalDate.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));

            System.out.print("Inserisci il numero di posti totali: ");
            int postiTotali = Integer.parseInt(scanner.nextLine());

            Evento evento;

            if (scelta == 1) {
                // === CREAZIONE EVENTO ===
                evento = new Evento(titolo, data, postiTotali);
            } else {
                // === CREAZIONE CONCERTO ===
                System.out.print("Inserisci l’orario (HH:mm): ");
                LocalTime ora = LocalTime.parse(scanner.nextLine(), DateTimeFormatter.ofPattern("HH:mm"));

                System.out.print("Inserisci il prezzo: ");
                BigDecimal prezzo = new BigDecimal(scanner.nextLine());

                evento = new Concerto(titolo, data, postiTotali, ora, prezzo);
            }

            System.out.println("Creato: " + evento);

            // === PRENOTAZIONI ===
            System.out.print("Quante prenotazioni vuoi fare? ");
            int prenotazioni = Integer.parseInt(scanner.nextLine());
            for (int i = 0; i < prenotazioni; i++) {
                evento.prenota();
            }

            System.out.println("Posti prenotati: " + evento.getPostiPrenotati());
            System.out.println("Posti disponibili: " + (evento.getPostiTotali() - evento.getPostiPrenotati()));

            // === DISDETTE ===
            System.out.print("Vuoi disdire delle prenotazioni? (si/no): ");
            String risposta = scanner.nextLine();

            if (risposta.equalsIgnoreCase("si")) {
                System.out.print("Quante prenotazioni vuoi disdire? ");
                int disdette = Integer.parseInt(scanner.nextLine());
                for (int i = 0; i < disdette; i++) {
                    evento.disdici();
                }
            }

            System.out.println("Posti prenotati: " + evento.getPostiPrenotati());
            System.out.println("Posti disponibili: " + (evento.getPostiTotali() - evento.getPostiPrenotati()));

            // === BONUS: TEST PROGRAMMA EVENTI ===
            System.out.println("\n--- TEST PROGRAMMA EVENTI ---");
            ProgrammaEventi programma = new ProgrammaEventi("Calendario Eventi");
            programma.aggiungiEvento(evento);

            System.out.println("Numero eventi nel programma: " + programma.numeroEventi());
            System.out.println("\nEventi ordinati:\n" + programma);

        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }

        scanner.close();
    }
}
