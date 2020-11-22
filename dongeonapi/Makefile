# TP 19 Exercice 1 : fichier Makefile

# CHAPITRE 1 : BUT FINAL

default : MainAll

# CHAPITRE 2 : VARIABLES

.SUFFIXES: .java .class

BUILD= build/fr/iutfbleau/projetIHM2020FI2/ToWork/

CLASSFILES = ButtonPanel.class \
			ButtonListener.class \
			DongeonCreator.class \
			Inventory.class \
			InventoryListener.class \
			ItemListener.class \
			MainAll.class \
			MainFrame.class \
			MapFrame.class \
			MapListener.class \
			SaveListener.class \
			ConnectionTest.class 

			 

JAVAC = javac 

API = src/fr/iutfbleau/projetIHM2020FI2/API/

PROJECT = src/fr/iutfbleau/projetIHM2020FI2/ToWork/

MP = src/fr/iutfbleau/projetIHM2020FI2/MP/

JFLAGS = -encoding UTF8 -d build -classpath "build.:build/mariadb-client.jar" -sourcepath "src"

JFLAGS = -encoding UTF8 -d build -classpath "build.:build/mariadb-client.jar" -sourcepath "src"

# CHAPITRE 3 : DEPENDANCES (REGLES IMPLICITES)

ButtonPanel.class :	$(PROJECT)ButtonPanel.java
	$(JAVAC) $(JFLAGS) $(PROJECT)ButtonPanel.java

ButtonListener.class :	$(PROJECT)ButtonListener.java
	$(JAVAC) $(JFLAGS) $(PROJECT)ButtonListener.java

DongeonCreator.class :	$(PROJECT)DongeonCreator.java
	$(JAVAC) $(JFLAGS) $(PROJECT)DongeonCreator.java

Inventory.class :	$(PROJECT)Inventory.java
	$(JAVAC) $(JFLAGS) $(PROJECT)Inventory.java

InventoryListener.class :	$(PROJECT)InventoryListener.java
	$(JAVAC) $(JFLAGS) $(PROJECT)InventoryListener.java

ItemListener.class :	$(PROJECT)ItemListener.java
	$(JAVAC) $(JFLAGS) $(PROJECT)ItemListener.java

MainAll.class :	$(PROJECT)MainAll.java
	$(JAVAC) $(JFLAGS) $(PROJECT)MainAll.java

MainFrame.class :	$(PROJECT)MainFrame.java
	$(JAVAC) $(JFLAGS) $(PROJECT)MainFrame.java

MapFrame.class :	$(PROJECT)MapFrame.java
	$(JAVAC) $(JFLAGS) $(PROJECT)MapFrame.java

MapListener.class :	$(PROJECT)MapListener.java
	$(JAVAC) $(JFLAGS) $(PROJECT)MapListener.java

SaveListener.class : $(PROJECT)SaveListener.java
	$(JAVAC) $(JFLAGS) $(PROJECT)SaveListener.java

ConnectionTest.class :	$(MP)ConnectionTest.java
	$(JAVAC) $(JFLAGS) $(MP)*.java



#CHAPITRE 4 : DEPENDANCES AVEC COMMANDES

MainAll : $(CLASSFILES);

#CHAPITRE 5 : NETTOYAGE DES FICHIERS GENERES

clean :
	-rm -f $(BUILD)*.class

run:
	java -classpath "build:build/mariadb-client.jar" fr.iutfbleau.projetIHM2020FI2.ToWork.MainAll

run2:
	java -classpath "build:build/mariadb-client.jar" fr.iutfbleau.projetIHM2020FI2.MP.ConnectionTest

#CHAPITRE 6 : BUTS FACTICES

.PHONY : default clean
