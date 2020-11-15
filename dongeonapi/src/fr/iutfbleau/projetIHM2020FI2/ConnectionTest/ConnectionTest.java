package fr.iutfbleau.projetIHM2020FI2.ConnectionTest;

import org.mariadb.jdbc.*;
import java.sql.*;
import javax.swing.*;
import java.awt.*;
import java.lang.Integer;

public class ConnectionTest {
    
	/** 
	 * @param args
	 */
	public static void main(String[] args) {
		try
		{
			Class.forName("org.mariadb.jdbc.Driver");
		} catch(ClassNotFoundException e)
		{
			System.err.println(e);
		}
		try{
			Connection cnx = DriverManager.getConnection(
  			"jdbc:mariadb://dwarves.iut-fbleau.fr/costasan",
  			"costasan", "DJdcDS21");

  			// PreparedStatement pst = cnx.prepareStatement("Select Compétiteur ,sum(Points)"+
  			// 											" FROM Vote Group by Compétiteur"+
  			// 											" Order by sum(Points) DESC;");
			// ResultSet rs = pst.executeQuery();

			
            cnx.close();
		
		}catch(SQLException e)
		{
			System.err.println(e);
		}
	}
}