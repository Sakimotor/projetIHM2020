package fr.iutfbleau.projetIHM2020FI2.MP;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.ToWork.*;
//import org.mariadb.jdbc.*;
import java.sql.*;

public class SaveGame {
    public SaveGame(DongeonCreator d,int id)
    {
		/* Creation de connection ansi que verification si on réussi a se connecter a la base de données.
		*
		*
        **/
		try
		{
			Class.forName("org.mariadb.jdbc.Driver");
		} catch(ClassNotFoundException e)
		{
            System.err.println(e);
            System.exit(-1);
        }
        try{
            Connection cnx = DriverManager.getConnection(
  			"jdbc:mariadb://dwarves.iut-fbleau.fr/costasan",
  			"costasan", "DJdcDS21");

  			PreparedStatement pst =cnx.prepareStatement(
				"SELECT * FROM Truc where IdGame=(?)");

            if(testIfEmpty(id,pst)){
                
            }
			
        }
        catch(SQLException e)
        {
            System.err.println(e);
            System.exit(-1);
        }
    }
    public boolean testIfEmpty(int id, PreparedStatement pst)
    {
        try{
            ResultSet rs = pst.executeQuery();
            if(rs.getString(2) != null) return true;
            else return false;
        }catch(SQLException e)
        {
            System.err.println(e);
            System.exit(-1);
        }
        return false;
    }
}
