package com.uca;


import java.util.Collection;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class RomanConverter   {
	
	// Table des symboles
	private static final Collection<RomanNumber> SYMBOLS = new ArrayList<>();
	static {
		SYMBOLS.add(new RomanNumber(1000, "M"));
		SYMBOLS.add(new RomanNumber(900, "CM"));
		SYMBOLS.add(new RomanNumber(500, "D"));
		SYMBOLS.add(new RomanNumber(400, "CD"));
		SYMBOLS.add(new RomanNumber(100, "C"));
		SYMBOLS.add(new RomanNumber(90, "XC"));
		SYMBOLS.add(new RomanNumber(50, "L"));
		SYMBOLS.add(new RomanNumber(40, "XL"));
		SYMBOLS.add(new RomanNumber(10, "X"));
		SYMBOLS.add(new RomanNumber(9, "IX"));
		SYMBOLS.add(new RomanNumber(5, "V"));
		SYMBOLS.add(new RomanNumber(4, "IV"));
		SYMBOLS.add(new RomanNumber(1, "I"));
	  }

	// Expression reguliere de validation
	private static final Pattern VALIDATION_RE = Pattern.compile("^M{0,3}(CM|CD|D?C{0,3})(XC|XL|L?X{0,3})(IX|IV|V?I{0,3})$");


	public static String getRomanFromNumber(int a) throws IllegalArgumentException{
	    if (a< 1 || a > 3999) {
	        throw new IllegalArgumentException("Le nombre doit être compris entre 1 et 3999 inclus");
             }
            StringBuilder result = new StringBuilder();
            for (RomanNumber romanNumber : SYMBOLS) {
               int value= romanNumber.getValue();
               String roman  = romanNumber.getRoman();
               while (a>= value) {
                 result.append(roman);
                  a -= value;
                }
           }

         return result.toString();
       }
    
	
	public static int getNumberFromRoman(String a) throws IllegalArgumentException{
	
	if (a == null || a.isEmpty()) {
		throw new IllegalArgumentException("Le nombre romain ne peut pas être vide");
	    }
	    
	    // Vérification préliminaire pour les séquences répétitives non autorisées
	    if (a.matches(".*(.)\\1{3,}.*")) {
		throw new IllegalArgumentException("Séquence invalide détectée dans le nombre romain : " + a);
	    }
		    // Vérification pour les symboles qui ne peuvent pas être répétés (V, L, D)
	    if (a.matches(".*V{2,}.*|.*L{2,}.*|.*D{2,}.*")) {
		throw new IllegalArgumentException("Séquence invalide détectée: les symboles V, L, D ne peuvent pas être répétés");
	    }
	    
	    // Vérification que la chaîne est un chiffre romain valide avec l'expression régulière
	    if (!VALIDATION_RE.matcher(a).matches()) {
		throw new IllegalArgumentException("La chaîne romaine est invalide selon les règles des chiffres romains");
	    }
	

		int result=0;
		int index=0;
		
		// vérifier que le String est ok
		
		for (RomanNumber romanNumber : SYMBOLS) {
		   int value= romanNumber.getValue();
                   String roman= romanNumber.getRoman();
                  // while (index + roman.length()<= a.length() && a.substring(index, index + roman.length()).equals(roman))
                    while (a.startsWith(roman, index)){
                      result+=value;
                      index+=roman.length();
                    }
                   }
                   if (index != a.length()) {
                     throw new IllegalArgumentException("La chaîne romaine est invalide");
                    }
                   return result;
            }
          
}
