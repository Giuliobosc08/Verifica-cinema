import java.util.ArrayList;
import java.util.Scanner;

public class Prenotazione {
    static ArrayList<Prenotazione> prenotazioni = new ArrayList<>();

    Scanner scanner = new Scanner(System.in);
    private String nome;
    private String titoloProiezione;
    private int postiRischiesti;

     Prenotazione(String nome, String titoloProiezione, int postiRischiesti){
        this.nome = nome;
        this.titoloProiezione = titoloProiezione;
        this.postiRischiesti = postiRischiesti;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(){
        System.out.println("inserisci il nome");
        nome = scanner.nextLine();
    }

    public String getTitoloProiezione(){
        return titoloProiezione;
    }

    public void setTitoloProiezione(){
        System.out.println("inserisci il titolo della proiezione");
        titoloProiezione = scanner.nextLine();
    }

    public int getPostiRischiesti(){
        return postiRischiesti;
    }

    public void setPostiRischiesti(){
        System.out.println("inserisci i posti richiesti");
        postiRischiesti = scanner.nextInt();
    }

    public String toString(){
        return "nome: "+nome+ "\ntitolo: "+titoloProiezione+ "\nposti riciesti: "+postiRischiesti;
    }
}
