import java.util.ArrayList;
import java.util.Scanner;

public class Studente {
    Scanner scanner = new Scanner(System.in);
    private String nome;
    private String cognome;

    private String classe;

    Studente(String nome, String cognome, String classe){
        this.nome = nome;
        this.cognome = cognome;
        this.classe = classe;
    }

    public String getNome(){
        return nome;
    }

    public String getCognome(){
        return cognome;
    }

    public String getClasse(){
        return classe;
    }

    public void setNome(){
        System.out.println("inserisci il nome");
        nome = scanner.nextLine();
    }

    public void setCognome(){
        System.out.println("inserisci il cognome");
        cognome = scanner.nextLine();
    }

    public void setClasse(){
        System.out.println("di che classe e' lo studente");
        classe = scanner.nextLine();
    }

    public void prendeVoti(){
        System.out.println("lo studente" + cognome + "ha preso dei voti");
    }

    public void prenota(){
        System.out.println("insrisci nome, titolo del film, e i posti richiesti");
        Prenotazione.prenotazioni.add(new Prenotazione(scanner.nextLine(), scanner.nextLine(), scanner.nextInt()));
    }
}