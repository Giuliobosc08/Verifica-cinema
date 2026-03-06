import java.util.ArrayList;
import java.util.Scanner;

public class Docente {

    Scanner scanner = new Scanner(System.in);
    private String nome;
    private String cognome;
    private String materia;


    Docente(String nome, String cognome, String materia){
        this.nome = nome;
        this.cognome = cognome;
        this.materia = materia;

    }

    public String getNome(){
        return nome;
    }

    public void setNome(){
        System.out.println("inserisci il nome");
        nome = scanner.nextLine();
    }

    public String getCognome(){
        return cognome;
    }

    public void setCognome(){
        System.out.println("inserisci il cognome");
        cognome = scanner.nextLine();
    }

    public String getMateria(){
        return materia;
    }

    public void setMateria(){
        System.out.println("inserisci la materia insegnata");
        materia = scanner.nextLine();
    }

    public void metteVoti(){
        System.out.println("l'insegnante " + cognome + " ha messo dei voti");
    }

    public void prenota(){
        System.out.println("insrisci nome, titolo del film, e i posti richiesti");
        Prenotazione.prenotazioni.add(new Prenotazione(scanner.nextLine(), scanner.nextLine(), scanner.nextInt()));
    }
}