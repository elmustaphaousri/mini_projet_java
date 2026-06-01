public class Facture {
    private static int id=0;
    private int IdClient;
    private String date;
    private int totale;
    public Facture(int IdClient,String date,int totale){
        this.date=date;
        this.totale=totale;
        this.id++;
        this.IdClient=IdClient;
    }
    public int getIdClient(){return this.IdClient;}
    public int getId(){return this.id;}
    public String getDate(){return this.date;}
    public int getTotale(){return this.totale;}
}
