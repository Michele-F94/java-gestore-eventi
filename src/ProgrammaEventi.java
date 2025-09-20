import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProgrammaEventi {
    private String titolo;
    private List<Evento> eventi;

    // Costruttore
    public ProgrammaEventi(String titolo) {
        this.titolo = titolo;
        this.eventi = new ArrayList<>();
    }

    // Aggiungi un evento
    public void aggiungiEvento(Evento evento) {
        eventi.add(evento);
    }

    // Restituisce gli eventi in una certa data
    public List<Evento> eventiInData(LocalDate data) {
        return eventi.stream()
                .filter(e -> e.getData().equals(data))
                .collect(Collectors.toList());
    }

    // Conta quanti eventi ci sono
    public int numeroEventi() {
        return eventi.size();
    }

    // Svuota tutti gli eventi
    public void svuotaEventi() {
        eventi.clear();
    }

    // Restituisce titolo + lista eventi ordinati per data
    public String programmaOrdinato() {
        return titolo + "\n" +
                eventi.stream()
                        .sorted((e1, e2) -> e1.getData().compareTo(e2.getData()))
                        .map(Evento::toString)
                        .collect(Collectors.joining("\n"));
    }
    

    @Override
    public String toString() {
        return programmaOrdinato();
    }
}

