package fr.iutfbleau.projetIHM2020FI2.MP;

import org.mariadb.jdbc.*;
import java.sql.*;
import java.lang.Integer;
import javax.swing.*;
import java.awt.*;

public class ConnectionTest{
	public static void main(String[] args) {
		int totalVote = 0;
		String comp="";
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

  			PreparedStatement pst = cnx.prepareStatement("Select Compétiteur ,sum(Points)"+
  														" FROM Vote Group by Compétiteur"+
  														" Order by sum(Points) DESC;");
			ResultSet rs = pst.executeQuery();

			if(rs.next())
			{
				totalVote = Integer.parseInt(rs.getString(2));
				comp = rs.getString(1);
			}
			
			System.out.println("Top Country is:"+ comp +" with "+totalVote);
			rs.close();
            pst.close();
            cnx.close();
		
		}catch(SQLException e)
		{
			System.err.println(e);
		}


		JFrame page = new JFrame("Champion");
		GridLayout grid = new GridLayout(2,1);
		
		page.setSize(300,300);
		page.setLocation(200,200);
		page.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		JLabel compet = new JLabel(comp);
		page.add(compet);
		JLabel vote = new JLabel(Integer.toString(totalVote));
		page.add(vote);

	}
}