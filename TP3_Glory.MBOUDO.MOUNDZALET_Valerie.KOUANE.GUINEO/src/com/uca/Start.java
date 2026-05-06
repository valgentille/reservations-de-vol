package com.uca;
import java.util.logging.Logger; 
import java.util.Scanner;

public class Start{
       
       
        private static final Logger LOGGER = Logger.getLogger(Start.class.getName());
	
	//Start class
	public static void main(String[] args){
	
	Scanner scanner = new Scanner(System.in);//modif du fichier build.gradle pour System.in ... 
        System.out.print("Entrez un chiffre romain ou un nombre pour la conversion : ");
        
        String input = scanner.nextLine().trim(); // Toujours enlever les espaces
        
        try {
            // Tenter d'interpréter l'entrée comme un nombre entier
            int value = Integer.parseInt(input);
            RomanNumber newRoman = new RomanNumber(value);
            System.out.println("Représentation romaine de " + value + " : " + newRoman.getRoman());
            LOGGER.info("La conversion du nombre en romain est réussie : " + newRoman.getRoman());
        } catch (NumberFormatException e) {
            // Si ce n'est pas un entier, traiter comme un chiffre romain
            try {
                RomanNumber newRoman = new RomanNumber(input);
                System.out.println("Valeur numérique de '" + input + "' : " + newRoman.getValue());
                LOGGER.info("La conversion du romain en nombre est réussie : " + newRoman.getValue());
            } catch (IllegalArgumentException ex) {
                System.err.println("Erreur : entrée invalide. Veuillez entrer un nombre ou un chiffre romain valide.");
                LOGGER.severe("Erreur de conversion : " + ex.getMessage());
            }
        }
        
        scanner.close();
    
	
	
		
		RomanNumber roman = new RomanNumber("IV");
		System.out.println(roman.getValue());
		System.out.println(roman.getRoman());
		RomanConverter rom = new RomanConverter();
		int a =rom.getNumberFromRoman("XV");
		System.out.println(a);
		String b = rom.getRomanFromNumber(10);
		System.out.println(b);
		
		// plus récent 
		// Création d'un RomanNumber avec une valeur numérique
        RomanNumber romanFromNumber = new RomanNumber(10);
        System.out.println("Valeur numérique : " + romanFromNumber.getValue());
        System.out.println("Représentation romaine de " + romanFromNumber.getValue() + " : " + romanFromNumber.getRoman());

        // Modification de la valeur de l'objet romanFromNumber
        romanFromNumber.setValue(50);
        System.out.println("Nouvelle valeur numérique : " + romanFromNumber.getValue());
        System.out.println("Nouvelle représentation romaine : " + romanFromNumber.getRoman());

        // Modification pour une nouvelle représentation romaine
        romanFromNumber.setRoman("XX");
        System.out.println("Après modification, valeur numérique de XX : " + romanFromNumber.getValue());
        System.out.println("Représentation romaine après modification : " + romanFromNumber.getRoman());

        // Affichage des conversions numériques
        System.out.println("Double : " + romanFromNumber.doubleValue());
        System.out.println("Float : " + romanFromNumber.floatValue());
        System.out.println("Int : " + romanFromNumber.intValue());
        System.out.println("Long : " + romanFromNumber.longValue());	
		
		
		
		
	}
	
	public static void setAndPrintRoman(RomanNumber romanNumber, String roman) {
	    try {
		romanNumber.setRoman(roman);
		System.out.println("Nouvelle valeur numérique pour " + roman + " : " + romanNumber.getValue());
		System.out.println("Représentation romaine après modification : " + romanNumber.getRoman());
	    } catch (IllegalArgumentException e) {
		System.out.println("Erreur : Entrée romaine invalide '" + roman + "'");
	    }
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
