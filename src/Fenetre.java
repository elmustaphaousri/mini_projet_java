import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



public class Fenetre {
    private JFrame fenetre;
    //panel initial
   private JPanel panelInitial;
    private JLabel labeNom;
    private JTextField nom;
    private JLabel labePassword;
    private JPasswordField logpassword;
    private JButton login;
    private JButton crierCompte;
    //panel de ceationde compte
    private JPanel panelCompte;

    private JLabel labnom;
    private JTextField nomClient;

    private JLabel labadress;
    private JTextField adress;

    private JLabel labnumero_tel;
    private JTextField numero_tel;

    private JLabel labpasswode;
    private JPasswordField password;

    private JLabel labconfirm;
    private JPasswordField confirm;

    private JButton validecompte;

    private JPanel panelChef;
    private JPanel panelClient;
    private JPanel panelIcon;
    private JPanel panelDetail;
    private JPanel panelAjout;
    private JButton table;
    private ImageIcon tableIcon;
    private JButton menu;
    private ImageIcon men;
    private JButton client;
    private ImageIcon clien;
    private JButton commande;
    private ImageIcon command;
    private JButton livraison;
    private ImageIcon livraiso;
    private JButton ajout;
    private JButton btnAjoutTable;
    private BaseDonnee db;
    //les boutons de couche client
    private JButton menuclient;
    private JButton commandeclient;
    private JButton livraisonclient;
    //scrol de chef
    private JScrollPane tab;
    private int IdClient;
    //notification de statut de commande
    private final boolean[] statutCommande={true};
    private final boolean[] statutLivraison={true};
    public Fenetre(String chef,String passchef){
        //fenetre

        fenetre=new JFrame();
        fenetre.setLayout(null);
        fenetre.setSize(620,620);
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setLocationRelativeTo(new Box(0));
        //la base de donnée
        db=new BaseDonnee();
        //panel initial pour teste et creation des comptes********************************
        panelInitial=new JPanel();
        panelInitial.setLayout(null);
        panelInitial.setBounds(200,100,210,260);
        panelInitial.setBorder(BorderFactory.createLineBorder(Color.black,2));

        labeNom=new JLabel("Votre nom:");
        labeNom.setBounds(5,10,200,30);
        panelInitial.add(labeNom);

        nom=new JTextField();
        nom.setBounds(5,45,200,30);
        panelInitial.add(nom);

        labePassword=new JLabel("Mot de passe:");
        labePassword.setBounds(5,85,200,30);
        panelInitial.add(labePassword);

        logpassword=new JPasswordField();
        logpassword.setBounds(5,120,200,30);
        panelInitial.add(logpassword);

        login=new JButton("valider");
        login.setBounds(50,155,100,30);
        panelInitial.add(login);

        crierCompte=new JButton("crier votre compte");
        crierCompte.setBounds(5,195,200,30);
        panelInitial.add(crierCompte);

        //panel de creation des comptes*********************************************************

        panelCompte=new JPanel();
        panelCompte.setBorder((BorderFactory.createLineBorder(Color.black,2)));
        panelCompte.setLayout(null);
        panelCompte.setBounds(100,10,400,500);

        labnom=new JLabel("votre nom:");
        labnom.setBounds(120,10,200,30);
        panelCompte.add(labnom);

        nomClient=new JTextField();
        nomClient.setBounds(120,45,200,30);
        panelCompte.add(nomClient);

        labadress=new JLabel("votre adresse:");
        labadress.setBounds(120,95,200,30);
        panelCompte.add(labadress);

        adress=new JTextField();
        adress.setBounds(120,130,200,30);
        panelCompte.add(adress);

        labnumero_tel=new JLabel("votre numéro télphone:");
        labnumero_tel.setBounds(120,170,200,30);
        panelCompte.add(labnumero_tel);

        numero_tel=new JTextField();
        numero_tel.setBounds(120,205,200,30);
        panelCompte.add(numero_tel);


        labePassword=new JLabel("votre mot de pase:");
        labePassword.setBounds(120,240,200,30);
        panelCompte.add(labePassword);

        password=new JPasswordField();
        password.setBounds(120,275,200,30);
        panelCompte.add(password);

        labconfirm=new JLabel("confirmer mot de passe:");
        labconfirm.setBounds(120,315,200,30);
        panelCompte.add(labconfirm);

        confirm=new JPasswordField();
        confirm.setBounds(120,350,200,30);
        panelCompte.add(confirm);

        validecompte=new JButton("valide");
        validecompte.setBounds(120,390,200,30);
        panelCompte.add(validecompte);

        //evenement de bouton crier compte
        crierCompte.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
              fenetre.remove(panelInitial);
              fenetre.revalidate();
              fenetre.repaint();
              fenetre.add(panelCompte);
            }
        });
        //evenement de bouton valide compte
        validecompte.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               if(Arrays.equals(password.getPassword(),confirm.getPassword())&&!nomClient.getText().equals("")){

               Client client=new Client(nomClient.getText(),adress.getText(),numero_tel.getText(),new String(password.getPassword()));
                db.ajouterClient(client);

                 fenetre.remove(panelCompte);
                 fenetre.revalidate();
                 fenetre.repaint();
                 fenetre.add(panelInitial);
               }
               else{
                   JLabel erreur=new JLabel("erreur !");
                   erreur.setForeground(Color.red);
                   erreur.setBounds(160,440,200,30);
                   erreur.setForeground(Color.red);
                   panelCompte.add(erreur);
                   fenetre.repaint();
                   fenetre.add(panelCompte);
               }
            }
        });

        //panel de chef cuisine
        panelChef=new JPanel();
        panelChef.setLayout(null);
        panelChef.setBounds(5,5,610,610);

        //panel de client**********************************************************
        panelClient=new JPanel();
        panelClient.setLayout(null);
        panelClient.setBounds(5,5,610,610);


        ImageIcon im1=new ImageIcon("C:\\Users\\admin\\Desktop\\mini_projet_java\\src\\icons/menu-burger.png");
        Image reim1=im1.getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH);
        menuclient=new JButton(new ImageIcon(reim1));
        menuclient.setBounds(5,10,30,30);
        panelClient.add(menuclient);

        ImageIcon im2=new ImageIcon("C:\\Users\\admin\\Desktop\\mini_projet_java\\src\\icons/command.png");
        Image reim2=im2.getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH);
        commandeclient=new JButton(new ImageIcon(reim2));
        commandeclient.setBounds(5,50,30,30);
        panelClient.add(commandeclient);

        ImageIcon im3=new ImageIcon("C:\\Users\\admin\\Desktop\\mini_projet_java\\src\\icons/shipping-fast.png");
        Image reim3=im3.getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH);
        livraisonclient=new JButton(new ImageIcon(reim3));
        livraisonclient.setBounds(5,90,30,30);
        panelClient.add(livraisonclient);


        //panelIcon
        panelIcon=new JPanel();
        panelIcon.setLayout(null);
        panelIcon.setBounds(0,0,50,600);


        //panelDetail
        CardLayout cl=new CardLayout();

        panelDetail=new JPanel(cl);
        panelDetail.setBounds(90,60,500,510);


        //panelAjout
        panelAjout=new JPanel();
        panelAjout.setLayout(null);
        panelAjout.setBounds(50,0,550,70);
        ajout=new JButton("+ajouter plat");
        ajout.setBackground(Color.lightGray);
        ajout.setBounds(280,5,280,50);

        btnAjoutTable=new JButton("+ajouter table");
        btnAjoutTable.setBounds(5,5,270,50);

        panelAjout.add(btnAjoutTable);
        panelAjout.add(ajout);

        //tabe de restaurant
        tableIcon=new ImageIcon("C:\\Users\\admin\\Desktop\\mini_projet_java\\src\\icons/table-picnic.png");
        Image imgt=tableIcon.getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH);
        table=new JButton(new ImageIcon(imgt));
        table.setBackground(Color.white);
        table.setBounds(10,10,30,30);

        panelIcon.add(table);
        //menu
        men=new ImageIcon("C:\\Users\\admin\\Desktop\\mini_projet_java\\src\\icons/menu-burger.png");
        Image imgm=men.getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH);
        ImageIcon resizemen=new ImageIcon(imgm);
        menu=new JButton(resizemen);
        menu.setBackground(Color.white);
        menu.setBounds(10,50,30,30);
        panelIcon.add(menu);
        //client
        clien=new ImageIcon("C:\\Users\\admin\\Desktop\\mini_projet_java\\src\\icons/user.png");
        Image imgc=clien.getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH);
        client=new JButton(new ImageIcon(imgc));
        client.setBackground(Color.white);
        client.setBounds(10,90,30,30);
        panelIcon.add(client);
        //commande
        command=new ImageIcon("C:\\Users\\admin\\Desktop\\mini_projet_java\\src\\icons/command.png");
        Image imc=command.getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH);
        commande=new JButton(new ImageIcon(imc));
        commande.setBackground(Color.white);
        commande.setBounds(10,130,30,30);
        panelIcon.add(commande);
        //livraison
        livraiso=new ImageIcon("C:\\Users\\admin\\Desktop\\mini_projet_java\\src\\icons/shipping-fast.png");
        Image iml=livraiso.getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH);
        livraison=new JButton(new ImageIcon(iml));
        livraison.setBounds(10,170,30,30);
        livraison.setBackground(Color.white);
        panelIcon.add(livraison);
        //ajout des panels au panel principale
        panelChef.add(panelIcon);
        panelChef.add(panelDetail);
        panelChef.add(panelAjout);

        //évènement de de login

        login.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String nomentrer = new String(nom.getText());
                String passentrer = new String(logpassword.getPassword());


                if (chef.equals(nomentrer) && passchef.equals(passentrer)) {
                    fenetre.remove(panelInitial);
                    fenetre.revalidate();
                    fenetre.repaint();
                    fenetre.add(panelChef);

                }
                else if(!nomentrer.isEmpty()&&!passentrer.isEmpty()){
                    for(String[] client:db.returnerClient()){
                       if(client[3].equals(passentrer)&&client[0].equals(nomentrer)){
                           IdClient=Integer.parseInt(client[4]);
                           fenetre.remove(panelInitial);
                           fenetre.revalidate();
                           fenetre.repaint();
                           fenetre.add(panelClient);
                       }
                       else{
                           nom.setText("");
                           logpassword.setText("");
                           nom.setBorder(BorderFactory.createLineBorder(Color.red));
                           logpassword.setBorder(BorderFactory.createLineBorder(Color.red));

                       }
                    }
                }
                else{
                    nom.setText("");
                    logpassword.setText("");
                    nom.setBorder(BorderFactory.createLineBorder(Color.red));
                    logpassword.setBorder(BorderFactory.createLineBorder(Color.red));
                }

            }
        });


        // les évènement sur les bouton de panelchef*****************************************************************************

        //evenement sur table de restaurant

        table.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JPanel t=new JPanel(new GridLayout(db.returnerTable().size(),2));
                for(String[] table:db.returnerTable()){
                    JLabel lb=new JLabel("table n°:"+table[0]);

                    String[] choix={table[1],"libre","réservé"};
                    JComboBox co=new JComboBox(choix);
                    co.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent e) {
                            db.modifierTable(String.valueOf(co.getSelectedItem()),Integer.parseInt(table[0]));
                        }
                    });
                    t.add(lb);
                    t.add(co);
                }
                tab=new JScrollPane(t);
                tab.setBounds(5,5,490,500);
                panelDetail.add(tab,"table");
                cl.show(panelDetail,"table");

                panelDetail.revalidate();
                panelDetail.repaint();

            }
        });
        //evenement sur menu de chef
        menu.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                JPanel t=new JPanel(new GridLayout(db.returnerPlat().size(),3));
                for(String[] plat:db.returnerPlat()){
                    JLabel lb1=new JLabel(plat[1]);
                    JLabel lb2=new JLabel("prix:"+plat[2]);
                    JLabel lb3=new JLabel("stock"+plat[3]);
                    t.add(lb1);
                    t.add(lb2);
                    t.add(lb3);
                }
                tab=new JScrollPane(t);
                tab.setBounds(5,5,490,500);
                panelDetail.add(tab,"menu");
                cl.show(panelDetail,"menu");

                panelDetail.revalidate();
                panelDetail.repaint();

            }
        });

        //evenement sur client de chef
        client.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JPanel t = new JPanel(new GridLayout(db.returnerClient().size(), 3));
                for(String[] client:db.returnerClient()){
                JLabel lb1 = new JLabel(client[0]);
                JLabel lb2 = new JLabel(client[1]);
                JLabel lb3 = new JLabel(client[2]);

                t.add(lb1);
                t.add(lb2);
                t.add(lb3);

            }
                tab=new JScrollPane(t);
                tab.setBounds(5,5,490,500);
                panelDetail.add(tab,"client");
                cl.show(panelDetail,"client");

                panelDetail.revalidate();
                panelDetail.repaint();


            }
        });

        //evenement sur commande de chef
        commande.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JPanel t=new JPanel(new GridLayout(0,8));
                for(String[] commande:db.returnerPlatCommande()){
                    if(!commande[5].equals("livraison")){
                        JLabel lb1=new JLabel(commande[0]);
                        JLabel lb2=new JLabel(commande[1]);
                        JLabel lb3=new JLabel(commande[2]);
                        JLabel lb4=new JLabel("quantité:"+commande[3]);
                        String[] statut={commande[4],"confirmée","en préparation","prête","servie","annulée"};
                        JComboBox<String> combo=new JComboBox<>(statut);
                        combo.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                             db.modifierStatut(String.valueOf(combo.getSelectedItem()),Integer.parseInt(commande[8]));
                                statutCommande[0]=true;

                            }
                        });
                        JLabel lb6=new JLabel("date:"+commande[6]);
                        JLabel lb7=new JLabel("prix:"+commande[7]);
                        JLabel lb8=new JLabel("accompagnement:"+commande[9]);
                        t.add(lb1);
                        t.add(lb2);
                        t.add(lb3);
                        t.add(lb4);
                        t.add(combo);
                        t.add(lb6);
                        t.add(lb7);
                        t.add(lb8);
                    }
                }
                tab=new JScrollPane(t);
                tab.setBounds(5,5,490,500);
                panelDetail.add(tab,"commande");
                cl.show(panelDetail,"commande");

                panelDetail.revalidate();
                panelDetail.repaint();

            }
        });

        //evenement sur livraison de chef
        livraison.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JPanel t=new JPanel(new GridLayout(0,7));
                for(String[] commande:db.returnerPlatCommande()){
                    if(commande[5].equals("livraison")){
                        JLabel lb1=new JLabel(commande[0]);
                        JLabel lb2=new JLabel(commande[1]);
                        JLabel lb3=new JLabel(commande[2]);
                        JLabel lb4=new JLabel("quantité:"+commande[3]);

                        String[] statut={commande[4],"confirmée","en préparation","prête","livrée","annulée"};
                        JComboBox<String> combo=new JComboBox<>(statut);
                        combo.addActionListener(new ActionListener() {
                            public void actionPerformed(ActionEvent e) {
                                db.modifierStatut(String.valueOf(combo.getSelectedItem()),Integer.parseInt(commande[8]));
                                statutLivraison[0]=true;
                            }
                        });
                        //
                        JLabel lb6=new JLabel("date:"+commande[6]);
                        JLabel lb7=new JLabel("prix:"+commande[7]);
                        JLabel lb8=new JLabel("accompagnement:"+commande[9]);
                        t.add(lb1);
                        t.add(lb2);
                        t.add(lb3);
                        t.add(lb4);
                        t.add(combo);
                        t.add(lb6);
                        t.add(lb7);
                        t.add(lb8);
                    }
                }
                tab=new JScrollPane(t);
                tab.setBounds(5,5,490,500);
                panelDetail.add(tab,"livraison");
                cl.show(panelDetail,"livraison");

                panelDetail.revalidate();
                panelDetail.repaint();



            }
        });

        //évènement sur les boutons de client*********************************************

        CardLayout clclient=new CardLayout();
        JPanel container=new JPanel(clclient) ;


     login.addActionListener(new ActionListener() {
         public void actionPerformed(ActionEvent e) {
             //donner la table et indique qu'elle est réservée
             int numtable=db.table();
             db.modifierTable("réservé",numtable);
             //totole de client
             JLabel lbtotale=new JLabel("Totale:"+db.returnerTotale(nom.getText(),String.valueOf(logpassword.getPassword()))+" dh");
             lbtotale.setBounds(210,5,80,20);
             panelClient.add(lbtotale);

             Timer timer=new Timer(24*60*60*1000,e2-> {
                 LocalDate date = LocalDate.now();
                 String day = Integer.toString(date.getDayOfMonth());
                 db.supprimerPlatAteintDateFinale(day);

             });

             final String nom1=nom.getText();
             final String pass=String.valueOf(logpassword.getPassword());
             Timer tim=new Timer(1000,e1-> {

                 lbtotale.setText("Totale:"+db.returnerTotale(nom1,pass)+" dh");
             //ajout de menu dans container
             JPanel panmenu = new JPanel(new GridLayout(0, 5));
             panmenu.setBounds(50, 70, 500, 500);

             JButton btnm[] = new JButton[db.returnerPlat().size()];
              int i=0;
             for (String[] plat:db.returnerPlat()) {

                 btnm[i] = new JButton("commander");

                 JLabel nom_plat = new JLabel(plat[1]);

                 JLabel prix = new JLabel("prix:"+plat[2]);

                 JLabel stock = new JLabel("stock:"+plat[3]);

                 JLabel date_fin = new JLabel("date fin:"+plat[4]);


                 final int index = i;
                 btnm[i].addActionListener(new ActionListener() {
                     public void actionPerformed(ActionEvent e) {
                         JFrame fenetrecommande = new JFrame();
                         fenetrecommande.setSize(300, 300);
                         fenetrecommande.setLocationRelativeTo(new Box(2));

                         JPanel panfentrecommande = new JPanel(null);

                         String[] type = {"sur place", "en porter", "livraison"};

                         JLabel lbchoix = new JLabel("choisir le type de commande:");
                         lbchoix.setBounds(50, 5, 200, 30);

                         JComboBox comtype = new JComboBox(type);
                         comtype.setBounds(50, 40, 200, 30);

                         JLabel lbquantite = new JLabel("quantite:");
                         lbquantite.setBounds(50, 80, 200, 30);

                         JTextField quantite = new JTextField();
                         quantite.setBounds(50, 115, 200, 30);

                         JCheckBox accompagnement=new JCheckBox("avec accompagnement");
                         accompagnement.setBounds(50, 155, 200, 30);

                         JButton validecomm = new JButton("valider");
                         validecomm.setBounds(110, 185, 80, 30);

                         validecomm.addActionListener(new ActionListener() {
                             public void actionPerformed(ActionEvent e) {
                                 btnm[index].setText("commandé");

                          String temps;
                          LocalTime t_act=LocalTime.now();
                          temps=(t_act.getHour()+1)+":"+t_act.getMinute();

                          int totale=Integer.parseInt(plat[2])*Integer.parseInt(quantite.getText());;

                          Facture facture=new Facture(IdClient,temps,totale);
                          db.ajouterFacture(facture);

                          String accom="non";
                          if(accompagnement.isSelected()){
                              accom="oui";
                          }

                                 Commande commande=new Commande(facture.getId(),Integer.parseInt(plat[0]),Integer.parseInt(quantite.getText()),"en attente",String.valueOf(comtype.getSelectedItem()),accom);
                                 db.ajouterCommande(commande);

                                 panelClient.revalidate();
                                 panelClient.repaint();

                                 fenetrecommande.setVisible(false);
                             }
                         });

                         panfentrecommande.add(lbchoix);
                         panfentrecommande.add(comtype);
                         panfentrecommande.add(lbquantite);
                         panfentrecommande.add(quantite);
                         panfentrecommande.add(accompagnement);
                         panfentrecommande.add(validecomm);

                         fenetrecommande.add(panfentrecommande);
                         fenetrecommande.setVisible(true);
                     }
                 });

                 panmenu.add(nom_plat);
                 panmenu.add(prix);
                 panmenu.add(stock);
                 panmenu.add(date_fin);
                 panmenu.add(btnm[i]);

             i++;
             }
             JScrollPane scpanm = new JScrollPane(panmenu);
             scpanm.setBounds(50, 70, 500, 500);

             container.add(scpanm, "menu");



        //ajout de commande dans container
             JPanel pancommande=new JPanel(new GridLayout(0,6));
             pancommande.setBounds(50,70,500,500);

             JButton btnc[]=new JButton[db.returnerClientActuel(nom1,pass).size()];
             int j=0;

             for(String[] client:db.returnerClientActuel(nom1,pass)){

                 if(!client[4].equals("livraison")){
                     final int id=j;
                     btnc[j]=new JButton("annuler");

                     JLabel lc1=new JLabel("Quantite:"+client[2]);

                     JLabel lc2=new JLabel(client[3]);

                     JLabel lc3=new JLabel("  Date:"+client[5]);

                     JLabel lc4=new JLabel("Totale:"+client[6]+" dh");

                     JLabel lc5=new JLabel("Table:"+numtable);


                     while(statutCommande[0]){
                         JOptionPane.showMessageDialog(null,"votre commande est "+client[3]);
                         statutCommande[0]=false;
                     }

                     if(client[3].equals("en attente")){
                         btnc[j].addActionListener(new ActionListener() {
                             public void actionPerformed(ActionEvent e) {
                                 //totole de client

                                 btnc[id].setText("annulé");

                                 db.supprimercommande(Integer.parseInt(client[7]));

                             }
                         });
                     }

                     pancommande.add(lc1);
                     pancommande.add(lc2);
                     pancommande.add(lc3);
                     pancommande.add(lc4);
                     pancommande.add(lc5);
                     pancommande.add(btnc[j]);
                     j++;

                 }
             }

             JScrollPane scpanc=new JScrollPane(pancommande);
             scpanc.setBounds(50,70,500,500);
             container.add(scpanc,"commande");



        //ajout de livraison dans container

        JPanel panlivraison=new JPanel(new GridLayout(0,5));
        panlivraison.setBounds(50,70,500,500);

        JButton btnl[]=new JButton[db.returnerClientActuel(nom1,pass).size()];
        int k=0;
        for(String[] client:db.returnerClientActuel(nom1,pass)){
            if(client[4].equals("livraison")){
                final int id=k;
                btnl[k]=new JButton("annuler");

                JLabel ll1=new JLabel("Quantite:"+client[2]);

                JLabel ll2=new JLabel(client[3]);

                JLabel ll3=new JLabel("Date:"+client[5]);

                JLabel ll4=new JLabel("Totale:"+client[6]+"dh");

                while(statutLivraison[0]){
                    JOptionPane.showMessageDialog(null,"votre commande est "+client[3]);
                    statutLivraison[0]=false;
                }

              if(client[3].equals("en attente")) {
                  btnl[k].addActionListener(new ActionListener() {
                      public void actionPerformed(ActionEvent e) {
                          btnl[id].setText("annulé");

                          db.supprimercommande(Integer.parseInt(client[7]));

                      }
                  });
              }

                panlivraison.add(ll1);
                panlivraison.add(ll2);
                panlivraison.add(ll3);
                panlivraison.add(ll4);
                panlivraison.add(btnl[k]);
                k++;
            }
        }

        JScrollPane scpanl=new JScrollPane(panlivraison);
        scpanl.setBounds(50,70,500,500);
        container.add(scpanl,"livraison");

            panelClient.add(container);


        });

        tim.start();

         }

     });


        //évènement de menuclient
        menuclient.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                container.setBounds(50,70,500,500);
                clclient.show(container,"menu");
                panelClient.revalidate();
                panelClient.repaint();
            }
        });
        //évènement de commandeclient
        commandeclient.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                container.setBounds(50,70,500,500);
                clclient.show(container,"commande");
                panelClient.revalidate();
                panelClient.repaint();
            }
        });
        //évènement de livraison client
        livraisonclient.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                container.setBounds(50,70,500,500);
                clclient.show(container,"livraison");
                panelClient.revalidate();
                panelClient.repaint();
            }
        });


        //évènement sur ajout de plat
        ajout.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame fenetreajoutplat=new JFrame();
                fenetreajoutplat.setSize(300,320);
                fenetreajoutplat.setLayout(null);
                fenetreajoutplat.setLocationRelativeTo(new Box(0));

                JPanel panelplat=new JPanel();
                panelplat.setLayout(null);
                panelplat.setBounds(0,0,300,300);

                JLabel lbplat=new JLabel("nom de plat:");
                lbplat.setBounds(50,10,200,30);
                panelplat.add(lbplat);

                JTextField nom_plat=new JTextField();
                nom_plat.setBounds(50,45,200,30);
                panelplat.add(nom_plat);

                JLabel lbprix=new JLabel("prix de plat (dh):");
                lbprix.setBounds(50,85,200,30);
                panelplat.add(lbprix);

                JTextField prix=new JTextField();
                prix.setBounds(50,120,200,30);
                panelplat.add(prix);

                JLabel lbstock=new JLabel("quantité(stock):");
                lbstock.setBounds(50,160,200,30);
                panelplat.add(lbstock);

                JTextField stock=new JTextField();
                stock.setBounds(50,195,200,30);
                panelplat.add(stock);

                JButton valide_plat=new JButton("valide");
                valide_plat.setBounds(50,235,200,30);
                panelplat.add(valide_plat);

                fenetreajoutplat.add(panelplat);
                fenetreajoutplat.setVisible(true);


                // évènement sur valide_plat
                valide_plat.addActionListener(new ActionListener() {

                    public void actionPerformed(ActionEvent e) {
                        LocalDate date_actuelle=LocalDate.now();
                        Plat plat=new Plat(nom_plat.getText(),Integer.parseInt(prix.getText()),Integer.parseInt(stock.getText()),String.valueOf(date_actuelle.getDayOfMonth()+3));
                        db.ajouterPlat(plat);

                        fenetreajoutplat.setVisible(false);
                    }
                });
            }
        });

        //évènement sur btnAjoutTable
        btnAjoutTable.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFrame fenetretable=new JFrame();
                fenetretable.setSize(200,200);
                fenetretable.setLocationRelativeTo(new Box(1));

                JPanel pantable=new JPanel(null);
                pantable.setBounds(0,0,200,200);

                JLabel etat=new JLabel("choisir l'etat de la table");
                etat.setBounds(0,0,200,30);

                String[] choix={"réservé","libre"};

                JComboBox com=new JComboBox(choix);
                com.setBounds(0,35,180,30);

                JButton validetable=new JButton("valide");
                validetable.setBounds(0,70,200,30);

                validetable.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                         Table tab=new Table(String.valueOf(com.getSelectedItem()));
                               db.ajouterTable(tab);


                        fenetretable.setVisible(false);
                    }
                });

                pantable.add(etat);
                pantable.add(com);
                pantable.add(validetable);
                fenetretable.add(pantable);
                fenetretable.setVisible(true);
            }
        });

        //méttre la fenetre visible

        fenetre.add(panelInitial);
        fenetre.setVisible(true);

    }

}
