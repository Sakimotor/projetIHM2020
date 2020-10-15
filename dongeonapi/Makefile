# TP 19 Exercice 1 : fichier Makefile

# CHAPITRE 1 : BUT FINAL

but : MainTest

# CHAPITRE 2 : VARIABLES

CLASSFILES = MainController.class \
			 MainFrame.class \
			 MainTest.class

JAVAC = javac 

SOURCE = src/fr/iutfbleau/projetIHM2020FI2/test_Costa/

JFLAGS = --encoding UTF8 -d build -classpath build -sourcepath "src"

# CHAPITRE 3 : DEPENDANCES (REGLES IMPLICITES)

MainController.class : MainController.java

MainFrame.class : MainFrame.java

MainTest.class : MainTest.java

#CHAPITRE 4 : DEPENDANCES AVEC COMMANDES

MainTest : $(CLASSFILES)
	$(JAVAC) $(JFLAGS) $(SOURCE) -o exo1 $(OFILES)

#CHAPITRE 5 : NETTOYAGE DES FICHIERS GENERES

clean :
	-rm -f $(OFILES) exo1

#CHAPITRE 6 : BUTS FACTICES

.PHONY : but clean
