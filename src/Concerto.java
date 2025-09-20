import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Concerto extends Evento {

    // === ATTRIBUTI AGGIUNTIVI ===
    private LocalTime ora;
    private BigDecimal prezzo;

    // === COSTRUTTORE ===
    public Concerto(String titolo, LocalDate data, int postiTotali, LocalTime ora, BigDecimal prezzo) {
        super(titolo, data, postiTotali); // CHIAMA IL COSTRUTTORE DELLA SUPERCLASSE PADRE(IN QUESTO CASO Evento)
        this.ora = ora;
        this.prezzo = prezzo;
    }

    // === GETTER E SETTER ===
    public LocalTime getOra() {
        return ora;
    }

    public void setOra(LocalTime ora) {
        this.ora = ora;
    }

    public BigDecimal getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(BigDecimal prezzo) {
        this.prezzo = prezzo;
    }

    // === METODO PER OTTENERE DATA E ORA FORMATTATA===
    public String getDataOraFormattata() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
        return getData().format(dateFormatter) + " " + ora.format(timeFormatter);
    }

    // === METODO PER PREZZO FINALE FORMATTATO ===
    public String getPrezzoFormattato() {
        DecimalFormat df = new DecimalFormat("###,##0.00€");
        return df.format(prezzo);
    }

    // === OVERRIDE DI STRINGHE===
    @Override
    public String toString() {
        return getDataOraFormattata() + " - " + getTitolo() + " - " + getPrezzoFormattato();
    }
}


