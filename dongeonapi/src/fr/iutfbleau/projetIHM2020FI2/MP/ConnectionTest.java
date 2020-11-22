package fr.iutfbleau.projetIHM2020FI2.MP;

import org.mariadb.jdbc.*;
import java.sql.*;
import java.lang.Integer;
import javax.swing.*;
import java.awt.*;

public class ConnectionTest{
	public static void main(String[] args) {
		Connection cnx;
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
            cnx = DriverManager.getConnection(              	
  			"jdbc:mariadb://dwarves.iut-fbleau.fr/costasan",     
              "costasan", "DJdcDS21");
        }catch(SQLException e)
        {
            System.err.println(e);
            System.exit(-1);
        }
	}
}