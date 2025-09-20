import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Evento {

    // === ATTRIBUTI PRIVATI ===
    private String titolo;
    private LocalDate data;
    private int postiTotali;
    private int postiPrenotati;

    // === COSTRUTTORE ( Controlla che la data non sia nel passato,Controlla che i posti totali siano maggiori di zero,Inizializza i posti prenotati a 0)===
    public Evento(String titolo, LocalDate data, int postiTotali) {
        if (data.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La data non può essere nel passato.");
        }
        if (postiTotali <= 0) {
            throw new IllegalArgumentException("Il numero di posti totali deve essere positivo.");
        }

        this.titolo = titolo;
        this.data = data;
        this.postiTotali = postiTotali;
        this.postiPrenotati = 0;
    }

    // === GETTER E SETTER (GET SOLO IN LETTURA ,SET ANCHE IN SCRITTURA)===
    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        if (data.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Non puoi inserire una data passata.");
        }
        this.data = data;
    }

    public int getPostiTotali() {
        return postiTotali;
    }

    public int getPostiPrenotati() {
        return postiPrenotati;
    }

    // === METODO: PRENOTA ===
    public void prenota() {
        if (data.isBefore(LocalDate.now())) {
            throw new IllegalStateException("Evento già passato. Impossibile prenotare.");
        }
        if (postiPrenotati >= postiTotali) {
            throw new IllegalStateException("Posti esauriti.");
        }
        postiPrenotati++;//AUMENTA DI 1 I POSTI PRENOTATI
    }

    // === METODO: DISDICI ===
    public void disdici() {
        if (data.isBefore(LocalDate.now())) {
            throw new IllegalStateException("Evento già passato. Impossibile disdire.");
        }
        if (postiPrenotati <= 0) {
            throw new IllegalStateException("Nessuna prenotazione da disdire.");
        }
        postiPrenotati--;//DIMINUISCE DI 1 I POSTI PRENOTATI IN CASO DI DISDETTA
    }

    // === METODO toString() ===
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");//DATA FORMATTATA
        return formatter.format(data) + " - " + titolo;
    }
}


