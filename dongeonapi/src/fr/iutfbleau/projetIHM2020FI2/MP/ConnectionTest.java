package fr.iutfbleau.projetIHM2020FI2.MP;

import org.mariadb.jdbc.*;
import java.sql.*;
import java.lang.Integer;
import javax.swing.*;
import java.awt.*;

public class ConnectionTest{
	public static boolean testIfEmpty(PreparedStatement pst)
    {
        try{
            ResultSet rs = pst.executeQuery();
            if(!rs.next()) return true;
            else return false;
        }catch(SQLException e)
        {
            System.err.println(e);
            System.exit(-1);
        }
        return false;
    }
	public static void main(String[] args) {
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

  			PreparedStatement pst = cnx.prepareStatement(
				"SELECT * FROM Truc where IdGame=(?)");

			pst.setInt(1,1);
			if(testIfEmpty(pst))
			{
				System.out.println("empty");
			}
			pst = cnx.prepareStatement("INSERT INTO Truc(`IdGame`, `IdType`, `Description`) Values(?,?,?)");
			pst.setInt(1,1);
			pst.setInt(2,1);
			pst.setString(3,"This is some form of alcohol");
			pst.executeQuery();
        }
        catch(SQLException e)
        {
            System.err.println(e);
            System.exit(-1);
        }
	}
	
}