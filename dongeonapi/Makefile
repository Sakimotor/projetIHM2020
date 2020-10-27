# TP 19 Exercice 1 : fichier Makefile

# CHAPITRE 1 : BUT FINAL

but : MainTest

# CHAPITRE 2 : VARIABLES

BUILD= build/fr/iutfbleau/projetIHM2020FI2/**/

CLASSFILES = MainController.class \
			 MainFrame.class \
			 MainTest.class \
			 ButtonPanel.class \
			 Inventory.class \
			 Dessin.class 

JAVAC = javac 

SOURCE = src/fr/iutfbleau/projetIHM2020FI2/

SOURCED = src/fr/iutfbleau/projetIHM2020FI2/test_Costa/

SOURCEJP = src/fr/iutfbleau/projetIHM2020FI2/test_saki/

JFLAGS = -encoding UTF8 -d build -classpath build -sourcepath "src"

# CHAPITRE 3 : DEPENDANCES (REGLES IMPLICITES)

MainController.class :	$(SOURCED)MainController.java
	$(JAVAC) $(JFLAGS) $(SOURCED)MainController.java
ButtonPanel.class :	$(SOURCED)ButtonPanel.java
	$(JAVAC) $(JFLAGS) $(SOURCED)ButtonPanel.java
Inventory.class :	$(SOURCED)Inventory.java
	$(JAVAC) $(JFLAGS) $(SOURCED)Inventory.java
Dessin.class :	$(SOURCED)Dessin.java
	$(JAVAC) $(JFLAGS) $(SOURCED)Dessin.java
MainFrame.class :	$(SOURCED)MainFrame.java
	$(JAVAC) $(JFLAGS) $(SOURCED)MainFrame.java
MainTest.class :	$(SOURCED)MainTest.java
	$(JAVAC) $(JFLAGS) $(SOURCED)MainTest.java

#CHAPITRE 4 : DEPENDANCES AVEC COMMANDES

MainTest : $(BUILD)$(CLASSFILES)
	$(JAVAC) $(JFLAGS) $(SOURCE)API/*.java

#CHAPITRE 5 : NETTOYAGE DES FICHIERS GENERES

clean :
	-rm -f $(BUILD)*.class

run:
	java -classpath build fr.iutfbleau.projetIHM2020FI2.test_Costa.MainTest

#CHAPITRE 6 : BUTS FACTICES

.PHONY : but clean
