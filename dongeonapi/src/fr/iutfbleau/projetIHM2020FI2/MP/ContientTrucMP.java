package fr.iutfbleau.projetIHM2020FI2.MP;

import java.sql.*;
import java.util.Iterator;
import fr.iutfbleau.projetIHM2020FI2.API.*;
import java.util.*;

public class ContientTrucMP implements ContientTrucs {
    //Creation des variables qui vont être utilisé dans la plupart des fonctions
    private Connection cnx = null;
    private Set<Truc> contenu;

    public ContientTrucMP()
    {
        try
		{
			Class.forName("org.mariadb.jdbc.Driver");
		} catch(ClassNotFoundException e)
		{
            System.err.println(e);
            System.exit(-1);
        }
        try{
            this.cnx = DriverManager.getConnection(              //on met la variable qui sert de connection vers la base de données dans la variable global pour
  			"jdbc:mariadb://dwarves.iut-fbleau.fr/costasan",     // l'utiliser quand on le souhaite.
              "costasan", "DJdcDS21");
        }catch(SQLException e)
        {
            System.err.println(e);
            System.exit(-1);
        }
    }
    @Override
    public Iterator<Truc> getTrucs() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean addTruc(Truc t) {
        try
        {
            PreparedStatement pst = cnx.prepareStatement("INSERT INTO ITEMHOLDER (valeur) VALUES (?)");

        }catch(SQLException e)
        {
            System.err.println(e);
            System.exit(-1);
        }
        return false;
    }

    @Override
    public boolean removeTruc(Truc t) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean containsTruc(Truc t) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public int combienTrucs() {
        // TODO Auto-generated method stub
        return 0;
    }
    
}
