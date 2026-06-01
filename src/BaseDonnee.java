import java.sql.*;
import java.util.*;

public class BaseDonnee {
    private static Connection conn;
    private static String url;
    public BaseDonnee(){
        try {
            url = "jdbc:sqlserver://localhost:1433;databaseName=Restaurant;encrypt=false";
            conn = DriverManager.getConnection(url, "restaurant", "restau123");
        }catch(Exception e){
            System.out.println("erreur de chargement"+e);
        }
    }
    //ajouter client
    public void ajouterClient(Client client){

        try{
            String sql="insert into Clients(IdClient,Nom,Adress,Numero_tel,Passworde) values(?,?,?,?,?) ";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setInt(1,client.getId());
            ps.setString(2,client.getNom());
            ps.setString(3,client.getAdresse());
            ps.setString(4,client.getNumero_tel());
            ps.setString(5,client.getPasswordClient());

            ps.executeUpdate();

        }catch(Exception e){
            System.out.println("erreur de requete jouter client"+e);
        }
    }
    //returner tous les clients
    public Vector<String[]> returnerClient(){
        Vector<String[]> cl=new Vector<>();
        try{
            String sql="select*from Clients ";
            PreparedStatement ps=conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();

            while(rs.next()){
            String[] client={rs.getString("Nom"),rs.getString("Adress"),rs.getString("Numero_tel"),rs.getString("Passworde"),rs.getString("IdClient")};
                cl.add(client);
            }

        }catch(Exception e){
            System.out.println("erreur de requete  retruner client"+e);
        }
        return cl;
    }
    //ajouter commande
    public void ajouterCommande(Commande commande){

        try{
            String sql="insert into Commandes(IdFacture,IdPlat,Quntite,Statut,Type,accompagnement) values(?,?,?,?,?,?) ";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setInt(1,commande.getIdFacture());
            ps.setInt(2,commande.getIdPlat());
            ps.setInt(3,commande.getQuntite());
            ps.setString(4,commande.getStatut());
            ps.setString(5,commande.getType());
            ps.setString(6,commande.getAccom());

            String sql1="update Plats set Stock=Stock-? where IdPlat=?";
            PreparedStatement ps1=conn.prepareStatement(sql1);
            ps1.setInt(1,commande.getQuntite());
            ps1.setInt(2,commande.getIdPlat());


            ps.executeUpdate();
            ps1.executeUpdate();

        }catch(Exception e){
            System.out.println("erreur de requete ajouter commande"+e);
        }
    }

     //supprimer  commande
    public void supprimercommande(int id){

        try{
            String sql1="delete from Commandes where IdFacture=?";
            String sql2="delete from Factures where IdFacture=?";
            PreparedStatement ps1=conn.prepareStatement(sql1);
            PreparedStatement ps2=conn.prepareStatement(sql2);

            ps1.setInt(1,id);
            ps2.setInt(1,id);
            ps1.executeUpdate();
            ps2.executeUpdate();

        }catch(Exception e){
            System.out.println("erreur de requete supprimer commande"+e);
        }
    }
      //returner les plats commandés
    public Vector<String[]> returnerPlatCommande(){
        Vector<String[]> login=new Vector<>();
        try{
            String sql="select*from Clients Cl inner join Factures Fa on Cl.IdClient=Fa.IdClient inner join Commandes Cm on Fa.IdFacture=Cm.IdFacture inner join Plats Pl on Cm.IdPlat=Pl.IdPlat";
            PreparedStatement ps=conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();

            while(rs.next()){
            String[] log={rs.getString("Nom"),rs.getString("Adress"),rs.getString("Nom_Plat"),Integer.toString(rs.getInt("Quntite")),rs.getString("Statut"),rs.getString("Type"),String.valueOf(rs.getString("Datee")),Double.toString(rs.getInt("Totale")),rs.getString("IdFacture"),rs.getString("accompagnement")};
                login.add(log);
            }

        }catch(Exception e){
            System.out.println("erreur de requete returner commande "+e);
        }
        return login;
    }


    //ajouter plat
    public void ajouterPlat(Plat plat){

        try{
            String sql="insert into Plats(IdPlat,Nom_plat,Prix,Stock,Date_fin) values(?,?,?,?,?) ";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setInt(1,plat.getId());
            ps.setString(2,plat.getNom_plat());
            ps.setInt(3,plat.getPrix());
            ps.setInt(4,plat.getStock());
            ps.setString(5,plat.getDate_fin());
            ps.executeUpdate();

        }catch(Exception e){
            System.out.println("erreur de requete ajouter plat"+e);
        }
    }
    //returner les plats
    public List<String[]> returnerPlat(){
        List<String[]> list_plat=new ArrayList<>();
        try{
            String sql="select*from Plats";
            PreparedStatement ps=conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                String[] plat={rs.getString("IdPlat"),rs.getString("Nom_plat"),rs.getString("Prix"),rs.getString("Stock"),rs.getString("Date_fin")};
                 list_plat.add(plat);
            }

        }catch(Exception e){
            System.out.println("erreur de requete returner plat"+e);
        }
        return list_plat;
    }
    //ajouter facture
    public void ajouterFacture(Facture facture){

        try{
            String sql="insert into Factures(IdFacture,IdClient,Datee,Totale) values(?,?,?,?) ";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setInt(1,facture.getId());
            ps.setInt(2,facture.getIdClient());
            ps.setString(3,facture.getDate());
            ps.setInt(4,facture.getTotale());
            ps.executeUpdate();

        }catch(Exception e){
            System.out.println("erreur de requete ajouter facture"+e);
        }
    }

     //ajouter table
    public void ajouterTable(Table table){

        try{
            String sql="insert into Tables(IdTable,Etat) values(?,?) ";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setInt(1,table.getId());
            ps.setString(2,table.getEtat());
            ps.executeUpdate();

        }catch(Exception e){
            System.out.println("erreur de requete ajouter table"+e);
        }
    }

    //returner tables
     public List<String[]> returnerTable(){
        List<String[]> table=new ArrayList<>();
        try{
            String sql="select*from Tables";
            PreparedStatement ps=conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
            String[] tabl={Integer.toString(rs.getInt("IdTable")),rs.getString("Etat")};
            table.add(tabl);
            }

        }catch(Exception e){
            System.out.println("erreur de requete returner table"+e);
        }
        return table;
    }
    //modifier etat de la table
    public void modifierTable(String etat,int id){

        try{
            String sql="update Tables set Etat=? where IdTable=?";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setString(1,etat);
            ps.setInt(2,id);
            ps.executeUpdate();

        }catch(Exception e){
            System.out.println("erreur de requete modifier table "+e);
        }
    }
     //returner client actuel
    public List<String[]> returnerClientActuel(String nom,String passworde){
        List<String[]> login=new ArrayList<>();
        try{
            String sql="select*from Clients Cl inner join Factures Fa on Cl.IdClient=Fa.IdClient inner join Commandes Cm on Fa.IdFacture=Cm.IdFacture inner join Plats pl on Cm.IdPlat=pl.IdPlat  where Nom=? and Passworde=?";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setString(1,nom);
            ps.setString(2,passworde);
            ResultSet rs=ps.executeQuery();

           while(rs.next()) {

               String[] log = {rs.getString("Passworde"),Integer.toString(rs.getInt("IdClient")), Integer.toString(rs.getInt("Quntite")), rs.getString("Statut"), rs.getString("Type"), rs.getString("Datee"), Double.toString(rs.getInt("Totale")),rs.getString("IdFacture")};
               login.add(log);
           }

        }catch(Exception e){
            System.out.println("erreur de requete returner client actuel"+e);
        }
        return login;
    }
//retourne totale
    public int returnerTotale(String nom,String pass){
        int totale=0;
        try{
           String sql="select sum(Totale) sum from Clients Cl inner join Factures Fa on Cl.IdClient=Fa.IdClient  where Nom=? and Passworde=? group by Cl.IdClient";
           PreparedStatement ps= conn.prepareStatement(sql);

           ps.setString(1,nom);
            ps.setString(2,pass);
            ResultSet rs= ps.executeQuery();
          while(rs.next()) {
              totale = rs.getInt("sum");
          }

        }catch(Exception e){
            System.out.println("erreur dans returnerTotale"+e);
        }
        return totale;
    }
    //modifier statut de la commande
    public void modifierStatut(String statut,int id){

        try{
            String sql="update Commandes set Statut=? where IdFacture=?";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setString(1,statut);
            ps.setInt(2,id);
            ps.executeUpdate();

        }catch(Exception e){
            System.out.println("erreur de requete modifier table "+e);
        }
    }
    //supprimer plat à la date finale
    public void supprimerPlatAteintDateFinale(String date){

        try{
            String sql="delete from Plats where Date_fin=?";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setString(1,date);
            ps.executeUpdate();

        }catch(Exception e){
            System.out.println("erreur de requete modifier table "+e);
        }
    }
    //retourner une table libre
    public int table(){

      final int[] numero={0};


        try{
            String sql="select min(IdTable) num from Tables where Etat='libre'";
            PreparedStatement ps=conn.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
              numero[0]=rs.getInt("num");
            }

        }catch(Exception e){
            System.out.println("erreur de requete numero de table "+e);
        }
        int nume=numero[0];

        return nume;
    }



}

