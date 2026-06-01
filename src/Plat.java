public class Plat {
    private static int id=0;
    private String nom_plat;
    private int prix;
    private int stock;
    private String date_fin;
    public Plat(String nom_plat,int prix,int stock,String date_fin){
        this.nom_plat=nom_plat;
        this.prix=prix;
        this.stock=stock;
        this.date_fin=date_fin;
        this.id++;
    }
    public String getNom_plat(){return this.nom_plat;}
    public int getPrix(){return this.prix;}
    public int getStock(){return this.stock;}
    public String getDate_fin(){return this.date_fin;}
    public int getId(){return this.id;}
}
