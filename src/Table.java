public class Table {
    private static int id=0;
    private String etat;
    public Table(String etat){
        this.id++;
        this.etat=etat;
    }
    public int getId(){return this.id;}
    public String getEtat(){return this.etat;}
}
