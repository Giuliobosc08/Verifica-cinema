import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Proiezione> proiezioni = new ArrayList<>();

        Studente studente = new Studente("giulio", "boschetti", "4D");
        Docente docente = new Docente("Marco", "Rossi", "matematica");

        proiezioni.add(new Proiezione(123, "top gun", 100));
        proiezioni.add(new Proiezione(456, "sonic", 50));

        System.out.println("proiezioni disponibili");
        for(Proiezione proiezione: proiezioni){
            System.out.println(proiezione.toString());
        }

        studente.prenota();
        docente.prenota();

        for(Prenotazione prenotazione: Prenotazione.prenotazioni){
            System.out.println(prenotazione.toString());
        }
    }
}