// package fr.iutfbleau.projetIHM2020FI2.MP;

// import fr.iutfbleau.projetIHM2020FI2.API.*;
// import java.util.*;
// import java.sql.*;
// /**
// * Cette classe va communiquer avec la BD du jeu pour le modèle persistant 
// * <ul>Elle permet 
// * <li> - de récupérer les trucs, les passages et les pièces sauvegardés dans la BD</li>
// * <li> - de sauvegarder les trucs, les passages et les pièces du jeu dans la BD</li>
// * </ul>
// */
// public class InteractionBD {
// 	/**
// 	* Liste des Pièces du jeu avec leurs id de la BD
// 	*/
// 	private TwoWayHashMap<Piece, Integer> listePiece;

// 	/**
// 	* Liste des Trucs du jeu avec leurs id de la BD
// 	*/
// 	private TwoWayHashMap<Truc, Integer> listeTruc;

// 	/**
// 	* Liste des Passages du jeu avec leurs id de la BD
// 	*/
// 	private TwoWayHashMap<Passage, Integer> listePassage;

// 	/**
// 	* Constructeur de la classe.
// 	* La méthode va créer les trucs, les passages et les pièces du jeu depuis
// 	* les informations stockées dans la BD
// 	*/
// 	public InteractionBD() {
// 		listePiece = new TwoWayHashMap<Piece, Integer>();
// 		listeTruc = new TwoWayHashMap<Truc, Integer>();
// 		listePassage = new TwoWayHashMap<Passage, Integer>();
// 		getTrucs();
// 		getPieces();
// 		getPassages();
// 	}
// 	/**
// 	* Récupère les trucs stockées dans la BD
// 	*/
// 	private void getTrucs() {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc");
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						//Rajoute des trucs en fonctions du nombre de tuples stockés dans la BD
// 						while(rs.next()){
// 							TypeTruc type;
// 							System.out.println("getTrucs : "+rs.getInt(1));
// 							if(rs.getString(2).equals("ALCOOL")) {
// 								type=TypeTruc.ALCOOL;
// 							}else if(rs.getString(2).equals("EAU")) {
// 								type=TypeTruc.EAU;
// 							}else if(rs.getString(2).equals("GOODIES")){
// 								type=TypeTruc.GOODIES;
// 							}else{
// 								type=TypeTruc.CLE;
// 							}

// 							listeTruc.add(new TrucP(type,rs.getString(3)), rs.getInt(1));
// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}		
// 	}

// 	/**
// 	* Récupère les passages stockées dans la BD
// 	*/
// 	private void getPassages() {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Passage");
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						//Rajoute des passages en fonctions du nombre de tuples stockés dans la BD
// 						while(rs.next()){
// 							System.out.println("getPassages : "+rs.getInt(1));
// 							listePassage.add(new PassageP(this), rs.getInt(1));
// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}		
// 	}

// 	/**
// 	* Récupère les pièces stockées dans la BD
// 	*/
// 	private void getPieces() {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Pieces");
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						//Rajoute des pièces en fonctions du nombre de tuples stockés dans la BD
// 						while(rs.next()){
// 							System.out.println("getPieces : "+rs.getInt(1));
// 							listePiece.add(new PieceP(this), rs.getInt(1));
// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}		
// 	}

// 	/**
// 	* permet de récupérer la pièce du joueur
// 	* @return la pièce où se trouve le joueur
// 	*/
// 	public Piece getPieceJoueur() {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Pieces WHERE joueur=1");
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						rs.next();
// 						System.out.println("getJoueurPiece : "+rs.getInt(1));
// 						return listePiece.getBackward(rs.getInt(1));
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}
// 		return null;
// 	}

// 	/**
// 	* permet de récupérer le nombre de trucs dans la pièce p
// 	* @param p Piece
// 	* @return le nombre de trucs qu'il y a dans une pièce
// 	*/
// 	public int getCombienTrucs(Piece p ) {
// 		int compteur=0;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc where piece = (?)");
// 					try {
// 						pst.setInt(1,listePiece.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						while(rs.next()){
// 							compteur++;
// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		System.out.println("getCombienTrucs : "+ compteur);
// 		return compteur;

// 	}

// 	/**
// 	* permet de récupérer les trucs de l'inventaire du joueur
// 	* @return une liste des trucs de l'inventaire du joueur
// 	*/
// 	public LinkedHashSet<Truc> getTrucsInventaire() {
// 		LinkedHashSet<Truc> contenu = new LinkedHashSet<Truc>(); 
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc where piece IS NULL");
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						while(rs.next()){
// 							System.out.println("getTrucsInventaire : "+ rs.getInt(1));
// 							contenu.add(listeTruc.getBackward(rs.getInt(1)));
// 						}
// 						cnx.close();
// 						return contenu;
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return null;	
// 	}

// 	/**
// 	* permet de récupérer les trucs d'une pièce
// 	* @param p pièce dans lesquels les trucs sont récupérés.
// 	* @return une liste des trucs de la pièce p
// 	*/
// 	public LinkedHashSet<Truc> getTrucsPiece(Piece p) {
// 		LinkedHashSet<Truc> contenu = new LinkedHashSet<Truc>(); 
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc where piece = (?)");
// 					try {
// 						pst.setInt(1,listePiece.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						while(rs.next()){
// 							System.out.println("getTrucsPiece: "+ rs.getInt(1));
// 							System.out.println(listeTruc.getBackward(rs.getInt(1)).getDescription());
// 							contenu.add(listeTruc.getBackward(rs.getInt(1)));
// 						}
// 						cnx.close();
// 						return contenu;
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return null;	
// 	}

// 	/**
// 	* Rajoute le truc t à la pièce p en insérant un nouveau tuple dans la table Truc de la BD
// 	* @param t Truc rajouté à p
// 	* @param p Pièce où t est rajouté
// 	* @return vrai s'il fallait rajouté le truc à la piècee et faux sinon
// 	*/
// 	public boolean addTrucPiece(Truc t, Piece p) {
// 		boolean test = true;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc where id=(?) AND Piece = (?)");
// 					try {
						
// 						pst.setInt(1,listeTruc.getForward(t));
// 						pst.setInt(2,listePiece.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						//Si le truc existe déjà dans la pièce, on return false, sinon on rajoute un nouveau truc dans la pièce
// 						if(rs.next()) {
// 							test=false;
// 						}else {
// 							int id = 1;
// 							try {
// 								//Pour déterminer un id unique pour le nouveau truc, 
// 								//Oon a une boucle qui rajoute +1 à id lorsque 
// 								// l'id correspond déjà à un autre truc.
// 								// On test ensuite si cet id est unique, s'il ne l'ai pas on recommence l'opération
// 								boolean idUnique=false;
// 								while(idUnique==false) {
// 								pst.close();
// 								pst = cnx.prepareStatement("Select * from Truc");
// 								try {
// 									rs = pst.executeQuery();
// 									while(rs.next()) {
// 										if(id==rs.getInt(1)) {
// 											id++;
// 										}
// 									}

// 								}catch(SQLException s) {
// 										cnx.close();
// 										System.err.println(s);
// 										System.exit(2);	
// 								}	
// 								rs.close();
// 								idUnique=true;
// 								try {
// 									rs = pst.executeQuery();
// 									while(rs.next()) {
// 										if(id==rs.getInt(1)) {
// 											idUnique=false;
// 										}
// 									}

// 								}catch(SQLException s) {
// 										cnx.close();
// 										System.err.println(s);
// 										System.exit(2);	
// 								}


// 								}
// 									try {
// 										//On insère le nouveau truc dans la BD avec un id, son type, sa description et la pièce dans lequel il se trouve
// 										pst.close();
// 										pst = cnx.prepareStatement("Insert into Truc values (?,?,?,?)");
// 										pst.setInt(1,id);
// 										String type;
// 										if(t.getTypeTruc()==TypeTruc.ALCOOL) {
// 											type="ALCOOL";
											
// 										}else if(t.getTypeTruc()==TypeTruc.EAU) {
// 											type="EAU";
// 										}else if(t.getTypeTruc()==TypeTruc.GOODIES){
// 											type="GOODIES";
// 										}else{
// 											type="CLE";
// 										}
// 										pst.setString(2,type);
// 										pst.setString(3,t.getDescription());
// 										pst.setInt(4, listePiece.getForward(p));

// 										try {

// 											pst.executeQuery();
// 											//Recréation des trucs existants
// 											getTrucs();
	

// 										}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 										}
									

// 								}catch(SQLException s) {
// 									cnx.close();
// 									System.err.println(s);
// 									System.exit(2);	
// 								}

// 							}catch(SQLException s) {
// 								cnx.close();
// 								System.err.println(s);
// 								System.exit(2);	
// 							}						
// 						}

	


// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;		
// 	}

// 	/**
// 	* Rajoute le truc t à l'inventaire en insérant un nouveau tuple dans la table Truc de la BD
// 	* @param t Truc rajouté à l'inventaire
// 	* @param p Pièce où t est rajouté
// 	* @return vrai s'il fallait rajouté le truc à la piècee et faux sinon
// 	*/
// 	public boolean addTrucInventaire(Truc t) {
// 		boolean test = true;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc where id=(?) AND piece is NULL");
// 					try {
						
// 						pst.setInt(1,listeTruc.getForward(t));
// 						ResultSet rs = pst.executeQuery();
// 						//Si le truc existe déjà dans l'inventaire, on return false, sinon on rajoute un nouveau truc dans la pièce
// 						if(rs.next()) {
// 							test=false;
// 						}else {
// 							int id = 1;
// 								//Pour déterminer un id unique pour le nouveau truc, 
// 								//On a une boucle qui rajoute +1 à id lorsque 
// 								// l'id correspond déjà à un autre truc.
// 								// On test ensuite si cet id est unique, s'il ne l'ai pas on recommence l'opération
// 							try {
// 								boolean idUnique=false;
// 								while(idUnique==false) {
// 								pst.close();
// 								pst = cnx.prepareStatement("Select * from Truc");
// 								try {
// 									rs = pst.executeQuery();
// 									while(rs.next()) {
// 										if(id==rs.getInt(1)) {
// 											id++;
// 										}
// 									}

// 								}catch(SQLException s) {
// 										cnx.close();
// 										System.err.println(s);
// 										System.exit(2);	
// 								}	
// 								rs.close();
// 								idUnique=true;
// 								try {
// 									rs = pst.executeQuery();
// 									while(rs.next()) {
// 										if(id==rs.getInt(1)) {
// 											idUnique=false;
// 										}
// 									}

// 								}catch(SQLException s) {
// 										cnx.close();
// 										System.err.println(s);
// 										System.exit(2);	
// 								}


// 								}
// 									try {
// 										//On insère le nouveau truc dans la BD avec un id, son type, sa description et la pièce qui est NULL (ceci correspond à l'inventaire)
// 										pst.close();
// 										pst = cnx.prepareStatement("Insert into Truc values (?,?,?,NULL)");
// 										pst.setInt(1,id);
// 										String type;
// 										if(t.getTypeTruc()==TypeTruc.ALCOOL) {
// 											type="ALCOOL";
											
// 										}else if(t.getTypeTruc()==TypeTruc.EAU) {
// 											type="EAU";
// 										}else if(t.getTypeTruc()==TypeTruc.GOODIES){
// 											type="GOODIES";
// 										}else{
// 											type="CLE";
// 										}
// 										pst.setString(2,type);
// 										pst.setString(3,t.getDescription());

// 										try {

// 											pst.executeQuery();
// 											//Recréation des trucs existants
// 											getTrucs();
	

// 										}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 										}
									

// 								}catch(SQLException s) {
// 									cnx.close();
// 									System.err.println(s);
// 									System.exit(2);	
// 								}

// 							}catch(SQLException s) {
// 								cnx.close();
// 								System.err.println(s);
// 								System.exit(2);	
// 							}							
// 						}

	


// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;		
// 	}

// 	/**
// 	* Enlève le truc t de la pièce p en supprimant le truc de la BD
// 	* @param t Truc enlevé de la p
// 	* @param p Pièce où t est supprimé
// 	* @return vrai s'il fallait supprimé le truc de la pièce et faux sinon
// 	*/
// 	public boolean removeTrucPiece(Truc t, Piece p) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc where id=(?) AND Piece = (?)");
// 					try {
						
// 						pst.setInt(1,listeTruc.getForward(t));
// 						pst.setInt(2,listePiece.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						//Si le truc existe dans la pièce, on return true et on supprime le truc de la BD, sinon on renvoie false
// 						if(rs.next()) {
// 							test=true;
// 							try {
// 								pst.close();
// 								pst = cnx.prepareStatement(
// 							  "DELETE FROM Truc WHERE id = (?)");
// 								pst.setInt(1,listeTruc.getForward(t));
// 								try {
// 									pst.executeQuery();
// 									//Recréation des trucs existants
// 									getTrucs();
// 								}catch(SQLException s) {
// 									cnx.close();
// 									System.err.println(s);
// 									System.exit(2);				
// 								}
// 							}catch(SQLException s) {
// 								cnx.close();
// 								System.err.println(s);
// 								System.exit(2);				
// 							}
																
// 						}

	


// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;		
// 	}

// 	/**
// 	* Enlève le truc t de l'inventaire'en supprimant le truc de la BD
// 	* @param t Truc enlevé de la p
// 	* @return vrai s'il fallait supprimé le truc de l'inventaire et faux sinon
// 	*/
// 	public boolean removeTrucInventaire(Truc t) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc where id=(?) AND Piece is NULL");
// 					try {
// 						pst.setInt(1,listeTruc.getForward(t));
// 						ResultSet rs = pst.executeQuery();
// 						//Si le truc existe dans l'inventaire', on return true et on supprime le truc de la BD, sinon on renvoie false
// 						if(rs.next()) {
// 							test=true;
// 							try {
// 								pst.close();
// 								pst = cnx.prepareStatement(
// 							  "DELETE FROM Truc WHERE id = (?)");
// 								pst.setInt(1,listeTruc.getForward(t));
// 								try {
// 									pst.executeQuery();
// 									//Recréation des trucs existants
// 									getTrucs();
// 								}catch(SQLException s) {
// 									cnx.close();
// 									System.err.println(s);
// 									System.exit(2);				
// 								}
// 							}catch(SQLException s) {
// 								cnx.close();
// 								System.err.println(s);
// 								System.exit(2);				
// 							}
																
// 						}

	


// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;		
// 	}

// 	/**
// 	* Renvoie le passage d'une direction d'une pièce
// 	* @param p pièce où on souhaite récupéré le passage dans la direction d
// 	* @param d direction de la pièce où on souhaite récupéré le passage
// 	* @return passage dans la direction d de la pièce p
// 	*/
// 	public Passage getPassageDirection(Piece p, Direction d) {
// 		Passage passage;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Pieces where id=(?)");
// 					try {
						
// 						pst.setInt(1,listePiece.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						rs.next();
// 						int dir=0;
// 						//On détermine dans quel colonne du tuple récupéré on récupère l'id du passage demandé
// 						if(rs.getInt(3)!=0 && d==Direction.NORD) {
// 							dir=3;
// 						}
// 						if(rs.getInt(4)!=0 && d==Direction.EST) {
// 							dir=4;
// 						}
// 						if(rs.getInt(5)!=0 && d==Direction.SUD) {
// 							dir=5;
// 						}
// 						if(rs.getInt(6)!=0 && d==Direction.OUEST) {
// 							dir=6;
// 						}
// 						if(dir!=0) {
// 							cnx.close();
// 							//On renvoie le passage avec l'id correspondant à la colonne de la direction de la pièce demandé  
// 							return listePassage.getBackward(rs.getInt(dir));
// 						}

// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return null;
// 	}
// 	/**
// 	* Met à jour la piece dans laquelle le joueur se trouve
// 	* @param p pièce où se trouve le joueur
// 	*/
// 	public void setPieceJoueur(Piece p) {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					//On remet à 0 la colonne "Joueur" (cette colonne représente la pièce où se trouve le joueur) de l'ancienne pièce du joueur
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "Update Pieces set Joueur=0 ");
// 					try {
// 						pst.executeQuery();
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 					//On met à 1 la colonne "Joueur" de la pièce p
// 					pst = cnx.prepareStatement(
// 				  "Update Pieces set Joueur=1 where id=(?) ");
// 					try {
// 						pst.setInt(1,listePiece.getForward(p));
// 						pst.executeQuery();
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}		
// 	}

// 	/**
// 	* Récupère la 2e pièce du passage
// 	* @param p on donne p pour savoir de quel côté du passage on se trouve
// 	* @param passage Passage où on récupère la 2e pièce
// 	* @return la 2e pièce du passage
// 	*  
// 	*/
// 	public Piece getAutrePiecePassage(Piece p, Passage passage) {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Passage where id=(?)");
// 					pst.setInt(1,listePassage.getForward(passage));
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						rs.next();
// 						if(rs.getInt(3)==listePiece.getForward(p)) {
// 							return listePiece.getBackward(rs.getInt(
// 								4));
// 						}else if(rs.getInt(4)==listePiece.getForward(p)) {
// 							return listePiece.getBackward(rs.getInt(
// 								3));
// 						}
							
						
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return null;	
// 	}
// 	/**
// 	* permet de récupéré le nombre de passages d'une pièce
// 	* @param p pièce que l'on souhaite connaitre le nombre de passages
// 	* @return nombre de passages de la pièce p
// 	*/
// 	public int getNombrePassages(Piece p) {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Pieces where id=(?)");
// 					try {
						
// 						pst.setInt(1,listePiece.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						//Si la pièce existe dans la BD, on compte le nombre de passages que la pièce a (4 au max)
// 						if(rs.next()) {
						
// 							int dir = 0;
// 							if(rs.getInt(3)!=0) {
// 								dir += 1;
// 							}
// 							if(rs.getInt(4)!=0) {
// 								dir += 1;
// 							}
// 							if(rs.getInt(5)!=0) {
// 								dir += 1;
// 							}
// 							if(rs.getInt(6)!=0) {
// 								dir += 1;
// 							}
// 							cnx.close();
// 							return dir;
// 						}
							

// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return 0;
// 	}
	
// 	/**
// 	* Test si une pièce contient un truc
// 	* @param p Pièce que l'on souhaite tester
// 	* @param t Truc que l'on souhaite tester 
// 	* @return vrai si le truc est dans la pièce, renvoie faux sinon
// 	*/
// 	public boolean containsTrucPiece(Piece p, Truc t) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * from Truc where id = (?) and piece = (?)");
// 					try {
// 						pst.setInt(1,listeTruc.getForward(t));
// 						pst.setInt(2,listePiece.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						if(rs.next()) {
// 							test= true;
// 						}

							

// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;
// 	}

// 	/**
// 	* Supprime un passage d'une pièce
// 	* @param p pièce où on souhaite supprimer un passage 
// 	* @param d direction dans laquelle on veut supprimer un passage
// 	*/
// 	public void removePassagePiece(Piece p, Direction d) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "Update  Pieces set (?)=NULL where id = (?) ");
// 					try {

// 						String dir="";
// 						//En fonction de la direction donné, on update une des 4 colonnes représentant les directions de la table Pièce 
// 						if(d==Direction.NORD) {
// 							dir="nord";
// 						}
// 						if(d==Direction.EST) {
// 							dir="est";
// 						}
// 						if(d==Direction.SUD) {
// 							dir="sud";
// 						}
// 						if(d==Direction.OUEST) {
// 							dir="ouest";
// 						}
// 						pst.setString(1,dir);
// 						pst.setInt(2,listePiece.getForward(p));
// 						pst.executeQuery();

							

// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 	}

// 	/**
// 	* modifie le passage dans une direction d'une pièce ou en ajoute un s'il n'y en avait pas auparavant
// 	* @param p pièce où on souhaite ajouter un passage
// 	* @param d direction dans laquelle on veut ajouter un passage
// 	* @param passage passage que l'on va rajouté à la pièce
// 	*/
// 	public void setPassagePiece(Piece p, Direction d,Passage passage) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "Update  Pieces set (?)=(?) where id = (?) ");
// 					try {
// 						//En fonction de la direction donné, on update une des 4 colonnes représentant les directions de la table Pièce 
// 						String dir="";
// 						if(d==Direction.NORD) {
// 							dir="nord";
// 						}
// 						if(d==Direction.EST) {
// 							dir="est";
// 						}
// 						if(d==Direction.SUD) {
// 							dir="sud";
// 						}
// 						if(d==Direction.OUEST) {
// 							dir="ouest";
// 						}
// 						pst.setString(1,dir);
// 						pst.setInt(2,listePassage.getForward(passage));
// 						pst.setInt(3,listePiece.getForward(p));
// 						pst.executeQuery();

							

// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 	}

// 	/**
// 	* renvoie la liste des pièces (au maximum 2 pièces) d'un passage
// 	* @param passage passage que l'on souhaite récupérer les pièces
// 	* @return liste des pièces d'un passages
// 	*/
// 	public List<Piece> getPiecesPassage(Passage passage) {
// 		List<Piece>  pieces = new LinkedList<Piece>();
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Passage where id=(?)");
// 					pst.setInt(1,listePassage.getForward(passage));
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						rs.next();

// 						pieces.add(listePiece.getBackward(rs.getInt(3)));
// 						pieces.add(listePiece.getBackward(rs.getInt(4)));
// 						return pieces;
						
							
						
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return null;	
// 	}

//    /**
//      * teste si une pièce est liée à une autre pièce par un passage
//      * @param  p pièce à tester
//      * @param passage passage à tester
//      * @return vrai ssi c'est le cas.
//      */
// 	public boolean reliePiecePassage(Passage passage, Piece p) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Passage where id=(?)");
// 					pst.setInt(1,listePassage.getForward(passage));
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						rs.next();
// 						if(rs.getInt(3)==listePiece.getForward(p)) {
// 							test=true;
// 						}	
// 						if(rs.getInt(4)==listePiece.getForward(p)) {
// 							test=true;
// 						}		
						
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;	
// 	}

// 	/**
// 	* permet de récupérer l'état d'un passage
// 	* @param passage passage que l'on veut connaitre l'état
// 	* @return l'état du passage
// 	*/
// 	public EtatPassage getEtatPassage(Passage passage) {
// 		EtatPassage e = EtatPassage.CLOSED;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Passage where id=(?)");
// 					pst.setInt(1,listePassage.getForward(passage));
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						rs.next();
// 						if(rs.getString(2).equals("LOCKED")) {
// 							e=EtatPassage.LOCKED;
// 						}	
// 						if(rs.getString(2).equals("OPEN")) {
// 							e=EtatPassage.OPEN;
// 						}	
						
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return e;	
// 	}


// 	/**
// 	* permet de modifier l'état d'un passage
// 	* @param passage passage à modifier l'état
// 	* @param e etat à donné au passage
// 	*/
// 	public void setEtatPassage(Passage passage, EtatPassage e) {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "Update Passage set etat=(?) where id=(?)");
// 					try {
// 						String etat;
// 						if(e.equals(EtatPassage.LOCKED)) {
// 							etat="LOCKED";
							
// 						}else if(e.equals(EtatPassage.OPEN)) {
// 							etat="OPEN";
// 						}else {
// 							etat="CLOSED";
// 						}
// 						pst.setString(1,etat);
// 						pst.setInt(2,listePassage.getForward(passage));
// 						pst.executeQuery();
						
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}		
// 	}

// 	/**
// 	* Test si un truc appartient à l'inventaire d'un joueur
// 	* @param t truc à tester
// 	* @return vrai si le truc appartient à l'inventaire, faux sinon
// 	*/
// 	public boolean containsTrucJoueur(Truc t) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * from Truc where id = (?) and piece is NULL ");
// 					try {
// 						pst.setInt(1,listeTruc.getForward(t));
// 						ResultSet rs = pst.executeQuery();
// 						if(rs.next()) {
// 							test= true;
// 						}

							

// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;
// 	}

// 	/**
// 	* permet de récupérer le nombre de trucs dans l'inventaire du joueur 
// 	* @return nombre de trucs dans l'inventaire du joueur
// 	*/
// 	public int getCombienTrucs() {
// 		int compteur=0;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc where piece is NULL");
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						while(rs.next()){
// 							compteur++;
// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return compteur;

// 	}

// 	/**
// 	* Rajoute une pièce à la liste des pièces visités.
// 	* Cette méthode conserve la chronologie des pièces visités 
// 	* @param p pièce visitée
// 	* @return vrai si il fallait l'ajouter et faux sinon.
// 	*/
// 	public boolean addVisited(Piece p) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					//Test s'il faut rajouté, la pièce à la liste des pièces visitées
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Pieces where id = (?) and visite=0");
// 					try {
// 						pst.setInt(1,listePiece.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						//S'il faut rajouté la pièce, on récupère le nombre de pièces visitées pour connaitre le numéro que l'on donne à la pièce visitée
// 						//Ceci permet d'avoir un ordre chronologique des pièces visitées
// 						if(rs.next()) {
// 							test=true;
// 							int visite = 1;
// 							try {
// 								pst.close();
// 								pst = cnx.prepareStatement(
// 				  "SELECT Count(*) FROM Pieces where visite>0");
// 								rs = pst.executeQuery();
// 								rs.next();
// 								visite = rs.getInt(1)+1;
// 							}catch(SQLException s) {
// 								cnx.close();
// 								System.err.println(s);
// 								System.exit(2);				
// 							}
// 							try {
// 								pst.close();
// 								pst = cnx.prepareStatement(
// 				  "Update Pieces set visite=(?) where id=(?)");
// 								pst.setInt(1,visite);
// 								pst.setInt(2,listePiece.getForward(p));
// 								pst.executeQuery();
// 							}catch(SQLException s) {
// 								cnx.close();
// 								System.err.println(s);
// 								System.exit(2);				
// 							}
// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		System.out.println("addVisited : " + test);
// 		return test;

// 	}

// 	/**
// 	* Récupère la liste des pièces visités en ordre chronoligue
// 	* @return liste des pièces visitées
// 	*/
// 	public List<Piece> getVisited() {
// 		List<Piece> cerveau = new LinkedList<Piece>();
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					//Permet de récupérer les pièces visitées en ordre chronologique 
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Pieces where visite > 0 ORDER BY visite ASC");
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						while(rs.next()) {
// 							cerveau.add(listePiece.getBackward(rs.getInt(1)));
// 							System.out.println("getVisited : "+rs.getInt(1));
// 						}

// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return cerveau;

// 	}

//     /**
//  	* Teste si une piece a été visitée
//  	* @param  p pièce a tester
//  	* @return vrai si la pièce est connue.
//  	*/
// 	public boolean isVisited(Piece p) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Pieces where id = (?) and visite>0");
// 					try {
// 						pst.setInt(1,listePiece.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						if(rs.next()) {
// 							test=true;
// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;

// 	}

// 	/**
// 	 * ajoute une pièce à la bd et retourne une nouvelle pièce.
// 	 * @return la nouvelle pièce
// 	 */
// 	public Piece newPieceP() {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 							int id = 1;
// 							try {
// 								boolean idUnique=false;
// 								PreparedStatement pst=  cnx.prepareStatement("Select * from Pieces");
// 								ResultSet rs;
// 								//Pour déterminer un id unique pour la nouvelle pièce, 
// 								//on a une boucle qui rajoute +1 à id lorsque 
// 								// l'id correspond déjà à un autre truc.
// 								// On test ensuite si cet id est unique, s'il ne l'ai pas on recommence l'opération
// 								while(idUnique==false) {
									
// 									try {
// 										rs = pst.executeQuery();
// 										while(rs.next()) {
// 											if(id==rs.getInt(1)) {
// 												id++;
// 											}
// 										}
// 										rs.close();

// 									}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 									}	
									
// 									idUnique=true;
// 									try {
// 										rs = pst.executeQuery();
// 										while(rs.next()) {
// 											if(id==rs.getInt(1)) {
// 												idUnique=false;
// 											}
// 										}

// 									}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 									}


// 								}
// 									try {
// 										pst.close();
// 										//On insère la nouvelle pièce dans la BD avec un id, un false pour dire que cette pièce n'est pas celle du joueur, 
// 										//4 NULL qui représente le fait que la pièce n'a pas encore de passages et un 0 qui représente le fait que la pièce n'a pas encore été visitée
// 										pst = cnx.prepareStatement("Insert into Pieces values (?,false,NULL,NULL,NULL,NULL,0)");
// 										pst.setInt(1,id);

// 										try {

// 											pst.executeQuery();
// 											getPieces();
// 											return listePiece.getBackward(id);
	

// 										}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 										}
									

// 								}catch(SQLException s) {
// 									cnx.close();
// 									System.err.println(s);
// 									System.exit(2);	
// 								}

	
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return null;		
// 	}

// 	/**
// 	 * Enlève une pièce, effet cascade sur tous les passages comportant cette pièce.
// 	 * @param  p une pièce
// 	 * @return   vrai si la pièce était bien présente, faux sinon.
// 	 */
// 	public boolean removePieceP(Piece p) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					//Test pour voir si la pièce existe dans la BD
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Pieces where id = (?)");
// 					try {
// 						pst.setInt(1,listePiece.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						//Si cette pièce existe, on supprime tous les passages de la pièce i.e. les passages au nord, au sud, à l'est et à l'ouest de la pièce
// 						if(rs.next()) {
// 							test=true;
// 							int[] directionsPassage = new int[4];
// 							for(int i = 3;i<=6;i++) {
// 								directionsPassage[i-3] = rs.getInt(i);
// 							}

// 							try {
// 								//On supprime la pièce de la BD
// 								pst.close();
// 								pst = cnx.prepareStatement(
// 				  				"Delete from Pieces where id = (?)");
// 								pst.setInt(1,listePiece.getForward(p));
// 								pst.executeQuery();
// 								for(int i = 0;i<4;i++){
// 									if(directionsPassage[i]!=0) {
// 										try {
// 											pst.close();
// 											pst = cnx.prepareStatement(
// 				  							"Delete from Passage where id = (?)");
// 				  							pst.setInt(1,directionsPassage[i]);
// 				  							pst.executeQuery();
// 										}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);				
// 										}
// 									}
// 								}

// 							}catch(SQLException s) {
// 								cnx.close();
// 								System.err.println(s);
// 								System.exit(2);				
// 							}
// 							//Recréation des pièces et des passages
// 							getPieces();
// 							getPassages();
// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;		
// 	}

// 	/**
// 	 * Ajoute et retourne un nouveau passage
// 	 * La méthode ne vérifie pas que les directions sont compatibles.
// 	 * @param  d1 direction d'ajout dans la pièce p1 (normalement libre)
// 	 * @param  p1 pièce existante, qui n'est pas null
// 	 * @param  d2 direction d'ajout dans la pièce p1 (normalement libre)
// 	 * @param  p2 pièce existante, qui n'est pas null
// 	 * @return    un nouveau passage depuis p1 dans la direction d1 vers la pièce p2 dans la direction d2.
// 	 */
// 	public Passage newPassageP(Direction d1, Piece p1, Direction d2, Piece p2) {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 							int id = 1;
// 							try {
// 								//Pour déterminer un id unique pour le nouveau passage, 
// 								//on a une boucle qui rajoute +1 à id lorsque 
// 								// l'id correspond déjà à un autre truc.
// 								// On test ensuite si cet id est unique, s'il ne l'ai pas on recommence l'opération
// 								boolean idUnique=false;
// 								PreparedStatement pst=  cnx.prepareStatement("Select * from Passage");
// 								ResultSet rs;
// 								while(idUnique==false) {
									
// 									try {
// 										rs = pst.executeQuery();
// 										while(rs.next()) {
// 											if(id==rs.getInt(1)) {
// 												id++;
// 											}
// 										}
// 										rs.close();

// 									}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 									}	
									
// 									idUnique=true;
// 									try {
// 										rs = pst.executeQuery();
// 										while(rs.next()) {
// 											if(id==rs.getInt(1)) {
// 												idUnique=false;
// 											}
// 										}

// 									}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 									}


// 								}
// 									try {
// 										pst.close();
// 										//On insère dans la BD un nouveau passage avec un id, un état qui est "CLOSED" de base et les 2 id des pièces du passage 
// 										pst = cnx.prepareStatement("Insert into Passage values (?,'CLOSED',?,?)");
// 										pst.setInt(1,id);
// 										pst.setInt(2,listePiece.getForward(p1));
// 										pst.setInt(3,listePiece.getForward(p2));

// 										try {

// 											pst.executeQuery();	

// 										}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 										}
// 										pst.close();
// 										//Pour les 2 pièces du passage, on met à jour leurs colonnes représentant la directon où on a mis le passage
// 										if(d1==Direction.NORD) {
// 											pst = cnx.prepareStatement("Update Pieces set nord=(?) where id=(?)");
// 										}
// 										if(d1==Direction.EST) {
// 											pst = cnx.prepareStatement("Update Pieces set est=(?) where id=(?)");
// 										}
// 										if(d1==Direction.SUD) {
// 											pst = cnx.prepareStatement("Update Pieces set sud=(?) where id=(?)");
// 										}
// 										if(d1==Direction.OUEST) {
// 											pst = cnx.prepareStatement("Update Pieces set ouest=(?) where id=(?)");
// 										}
// 										pst.setInt(1,id);
// 										pst.setInt(2,listePiece.getForward(p1));
// 										try {
// 											pst.executeQuery();	
										
// 										}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 										}
// 										pst.close();
// 										if(d2==Direction.NORD) {
// 											pst = cnx.prepareStatement("Update Pieces set nord=(?) where id=(?)");
// 										}
// 										if(d2==Direction.EST) {
// 											pst = cnx.prepareStatement("Update Pieces set est=(?) where id=(?)");
// 										}
// 										if(d2==Direction.SUD) {
// 											pst = cnx.prepareStatement("Update Pieces set sud=(?) where id=(?)");
// 										}
// 										if(d2==Direction.OUEST) {
// 											pst = cnx.prepareStatement("Update Pieces set ouest=(?) where id=(?)");
// 										}
// 										pst.setInt(1,id);
// 										pst.setInt(2,listePiece.getForward(p2));
// 										try {
// 											pst.executeQuery();	
										
// 										}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 										}
// 										//Recréation des passages
// 										getPassages();
// 										return listePassage.getBackward(id);
									

// 								}catch(SQLException s) {
// 									cnx.close();
// 									System.err.println(s);
// 									System.exit(2);	
// 								}

	
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return null;		
// 	}


// 	/**
// 	 * Enlève un passage.
// 	 * @param  p passage à enlever
// 	 * @return    vrai ssi le passage devait être enlevé.
// 	 */
// 	public boolean removePassageP(Passage p) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Passage where id = (?)");
// 					try {
// 						pst.setInt(1,listePassage.getForward(p));
// 						ResultSet rs = pst.executeQuery();
// 						if(rs.next()) {
// 							test=true;
// 							pst.close();
// 							pst = cnx.prepareStatement(
// 				 			"Delete FROM Passage where id = (?)");
// 				 			pst.setInt(1,listePassage.getForward(p));
// 				 			try {
// 				 				pst.executeQuery();
// 				 			}catch(SQLException s) {
// 								cnx.close();
// 								System.err.println(s);
// 								System.exit(2);				
// 							}
// 							getPassages();

// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;		
// 	}

// 	/**
// 	* permet de récupérer les trucs du jeu
// 	* @return une liste des trucs du jeu
// 	*/
// 	public LinkedHashSet<Truc> getTrucsFactory() {
// 		LinkedHashSet<Truc> contenu = new LinkedHashSet<Truc>(); 
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc");
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						while(rs.next()){
// 							System.out.println("getTrucsFactory : "+ rs.getInt(1));
// 							contenu.add(listeTruc.getBackward(rs.getInt(1)));
// 						}
// 						cnx.close();
// 						return contenu;
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return null;	
// 	}

//     /**
//      * Ajoute le truc si nécessaire.
//      * Si l'objet est ajouté,il sera rajouté à l'inventaire
//      * @param t truc à ajouté
//      * @return vrai si il fallait l'ajouter et faux sinon
//      */
//     public boolean removeTruc(Truc t) {
// 		boolean test = false;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc where id=(?)");
// 					try {
						
// 						pst.setInt(1,listeTruc.getForward(t));
// 						ResultSet rs = pst.executeQuery();
// 						if(rs.next()) {
// 							test=true;
// 							try {
// 								pst.close();
// 								pst = cnx.prepareStatement(
// 							  "DELETE FROM Truc WHERE id = (?)");
// 								pst.setInt(1,listeTruc.getForward(t));
// 								try {
// 									pst.executeQuery();
// 									//recreation des trucs
// 									getTrucs();
// 								}catch(SQLException s) {
// 									cnx.close();
// 									System.err.println(s);
// 									System.exit(2);				
// 								}
// 							}catch(SQLException s) {
// 								cnx.close();
// 								System.err.println(s);
// 								System.exit(2);				
// 							}
																
// 						}

	


// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return test;		
// 	}

//     /**
//      * renvoie le nombre trucs qui existent" dans la BD
//      * @return un entier positif ou nul.
//      */
// 	public int getCombienTrucsFactory() {
// 		int compteur=0;
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 				try {
// 					PreparedStatement pst = cnx.prepareStatement(
// 				  "SELECT * FROM Truc");
// 					try {
// 						ResultSet rs = pst.executeQuery();
// 						while(rs.next()){
// 							compteur++;
// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 				}catch(SQLException s) {
// 					cnx.close();
// 					System.err.println(s);
// 					System.exit(2);				
// 				}
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		System.out.println("getCombienTrucsFactory : "+ compteur);
// 		return compteur;

// 	}

//     /**
//      * test d'appartenance d'un truc avec la BD
//      * @param  t truc à tester
//      * @return vrai ssi le truc est contenu dans la BD
//      */
// 	public boolean containsTruc(Truc t) {
// 		boolean test = false;
// 		if(listeTruc.getForward(t)!=null) {
// 			try {
// 				Class.forName("org.mariadb.jdbc.Driver");
// 				try {
// 					Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 					try {
// 						PreparedStatement pst = cnx.prepareStatement(
// 					  "SELECT * from Truc where id = (?)");
// 						try {
// 							pst.setInt(1,listeTruc.getForward(t));
// 							ResultSet rs = pst.executeQuery();
// 							if(rs.next()) {
// 								test= true;
// 							}

								

// 						}catch(SQLException s) {
// 							cnx.close();
// 							System.err.println(s);
// 							System.exit(2);				
// 						}
// 					}catch(SQLException s) {
// 						cnx.close();
// 						System.err.println(s);
// 						System.exit(2);				
// 					}
// 					cnx.close();
// 				}catch(SQLException s) {
// 					System.err.println(s);
// 					System.exit(2);		
			
// 				}
// 			}catch(ClassNotFoundException c) {
// 				System.err.println(c);
// 				System.exit(2);
// 			}	
// 		}
// 			return test;
// 	}

//     /**
//      * ajoute un truc à la BD et retourne un nouvel objet
//      * @param  tt          type de l'objet
//      * @param  description sa description
//      * @return Truc        le nouvel objet
//      */
// 	public Truc newTrucP(TypeTruc tt, String description) {
// 		try {
// 			Class.forName("org.mariadb.jdbc.Driver");
// 			try {
// 				Connection cnx = DriverManager.getConnection("jdbc:mariadb://dwarves.iut-fbleau.fr/bruton","bruton", "pomme88");
// 							int id = 1;
// 							try {
// 								//Pour déterminer un id unique pour la nouvelle pièce, 
// 								//on a une boucle qui rajoute +1 à id lorsque 
// 								// l'id correspond déjà à un autre truc.
// 								// On test ensuite si cet id est unique, s'il ne l'ai pas on recommence l'opération
// 								boolean idUnique=false;
// 								PreparedStatement pst=  cnx.prepareStatement("Select * from Truc");
// 								ResultSet rs;
// 								while(idUnique==false) {
									
// 									try {
// 										rs = pst.executeQuery();
// 										while(rs.next()) {
// 											if(id==rs.getInt(1)) {
// 												id++;
// 											}
// 										}
// 										rs.close();

// 									}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 									}	
									
// 									idUnique=true;
// 									try {
// 										rs = pst.executeQuery();
// 										while(rs.next()) {
// 											if(id==rs.getInt(1)) {
// 												idUnique=false;
// 											}
// 										}

// 									}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 									}


// 								}
// 									try {
// 										//Insère dans la bd un truc avec : un id, un type, une description et un NULL qui correspond au fait que le truc appartient à l'inventaire
// 										pst.close();
// 										pst = cnx.prepareStatement("Insert into Truc values (?,?,?,NULL)");
// 										String type;
// 										if(tt==TypeTruc.ALCOOL) {
// 											type="ALCOOL";
											
// 										}else if(tt==TypeTruc.EAU) {
// 											type="EAU";
// 										}else if(tt==TypeTruc.GOODIES){
// 											type="GOODIES";
// 										}else{
// 											type="CLE";
// 										}
// 										pst.setInt(1,id);
// 										pst.setString(2,type);
// 										pst.setString(3,description);

// 										try {

// 											pst.executeQuery();
// 											//recreation des trucs
// 											getTrucs();
// 											return listeTruc.getBackward(id);
	

// 										}catch(SQLException s) {
// 											cnx.close();
// 											System.err.println(s);
// 											System.exit(2);	
// 										}
									

// 								}catch(SQLException s) {
// 									cnx.close();
// 									System.err.println(s);
// 									System.exit(2);	
// 								}

	
// 				cnx.close();
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 			}catch(SQLException s) {
// 				System.err.println(s);
// 				System.exit(2);		
		
// 			}
// 		}catch(ClassNotFoundException c) {
// 			System.err.println(c);
// 			System.exit(2);
// 		}	
// 		return null;		
// 	}


// }