public class Client {
    private static int id=0;
    private String nom;
    private String adresse;
    private String numero_tel;
    private String passworde;
    public Client(String nom,String adresse,String numero_tel,String passworde){
        this.nom=nom;
        this.adresse=adresse;
        this.numero_tel=numero_tel;
        this.passworde=passworde;
        this.id++;
    }
    public int getId(){return this.id;}
    public String getNom(){return this.nom;}
    public String getAdresse(){return this.adresse;}
    public String getNumero_tel(){return this.numero_tel;}
    public String getPasswordClient(){return this.passworde;}

}
