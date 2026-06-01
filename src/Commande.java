public class Commande {
    private int IdPlat;
    private int IdFacture;
    private int quntite;
    private String statut;
    private String type;
    private String accompagnement;
    public Commande(int IdFacture,int IdPlat,int quntite,String statut,String type,String accompagnement){
        this.quntite=quntite;
        this.statut=statut;
        this.type=type;
        this.IdPlat=IdPlat;
        this.IdFacture=IdFacture;
        this.accompagnement=accompagnement;
    }
    public int getIdFacture(){return this.IdFacture;}
    public int getIdPlat(){return this.IdPlat;}
    public int getQuntite(){return this.quntite;}
    public String getStatut(){return this.statut;}
    public String getType(){return this.type;}
    public String getAccom(){return this.accompagnement;}
}
