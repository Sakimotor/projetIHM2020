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
        int pieceOfJoueur = 0;
        for(int i = 0; i < 10 ; i++)
        {
            if(d.getJoueur().getPiece() == d.getPieceOfDungeon(i))
            {
                pieceOfJoueur = i;
            }
        }
        
		try
		{
			Class.forName("org.mariadb.jdbc.Driver");
		} catch(ClassNotFoundException e)
		{
            System.err.println(e);
            System.out.println("getting to bdd");
            System.exit(-1);
        }
        try{
            Connection cnx = DriverManager.getConnection(
  			"jdbc:mariadb://dwarves.iut-fbleau.fr/costasan",
  			"costasan", "DJdcDS21");

  			PreparedStatement pst = cnx.prepareStatement(
                "UPDATE `Joueur` SET `WhereAmI` = ? WHERE `Joueur`.`IdGame` = ?"
            );
            pst.setInt(2,id);
            pst.setInt(1,pieceOfJoueur);
            pst.executeQuery();

            pst =cnx.prepareStatement(
                "SELECT * FROM Truc where IdGame=(?)");
            pst.setInt(1, id);

            if(testIfEmpty(id,pst)){
                pst = cnx.prepareStatement(
                    "INSERT INTO `Truc`(`IdGame`, `IdType`, `Description`, `FromWhere`) VALUES (?,?,?,)"
                );
            }else{
                pst = cnx.prepareStatement(
                    "DELETE FROM `Truc` WHERE IdGame = ?"
                );
                pst.setInt(1,id);
                pst = cnx.prepareStatement(
                    ""
                );
            }
        }
        catch(SQLException e)
        {
            System.err.println(e);
            System.out.println("One of the query");
            System.exit(-1);
        }
    }
    public boolean testIfEmpty(int id, PreparedStatement pst)
    {
        try{
            ResultSet rs = pst.executeQuery();
            if(!rs.isBeforeFirst()) return true;
            else return false;
        }catch(SQLException e)
        {
            System.err.println(e);
            System.out.println("Is empty");
            System.exit(-1);
        }
        return false;
    }
}
