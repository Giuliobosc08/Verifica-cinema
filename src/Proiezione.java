import java.util.Scanner;

public class Proiezione {

    Scanner scanner = new Scanner(System.in);
    private int codice;
    private String titolo;
    private int maxPosti;

    Proiezione(int codice, String titolo, int maxPosti){
        this.codice = codice;
        this.titolo = titolo;
        this.maxPosti = maxPosti;
    }

    public int getCodice(){
        return codice;
    }

    public void setCodice(){
        System.out.println("inserisci il codice della proiezione");
        codice = scanner.nextInt();
    }

    public String getTitolo(){
        return titolo;
    }

    public void setTitolo(){
        System.out.println("inserisci il titolo del film");
        titolo = scanner.nextLine();
    }

    public int getMaxPosti(){
        return maxPosti;
    }

    public void setMaxPosti(){
        System.out.println("inserisci il numero massimo di posti");
        maxPosti = scanner.nextInt();
    }

    public String toString(){
        return "codice: "+codice+"\ntitolo: "+titolo+"\nnumero massimo di posti: "+maxPosti;
    }
}