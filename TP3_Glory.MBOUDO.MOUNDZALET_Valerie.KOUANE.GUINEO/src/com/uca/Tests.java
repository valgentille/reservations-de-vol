package com.uca;

import org.junit.jupiter.api.Test;
import java.util.concurrent.Callable;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.hamcrest.Matchers.*;

//Les tests sont regroupées par petites fonctions selon les vérifications qu'ils effectuent 
public class Tests {
/*___________________________________________________________________________________________________________________________________________*/
/*                                                                                                                                           */
/*                                                                                                                                           */
/*                                         I.TESTS DE CONVERSION DE BASE                                                                     */       
/*                                                                                                                                           */
/*___________________________________________________________________________________________________________________________________________*/


    // CONVERSION D'ENTIERS VERS CHIFFRES ROMAINS
    @Test
    public void testDecimalToRoman() { // les valeurs choisies sont arbitraires pour certaines 
        assertThat(RomanConverter.getRomanFromNumber(1), equalTo("I")); //cas de base
        assertThat(RomanConverter.getRomanFromNumber(4), equalTo("IV"));
        assertThat(RomanConverter.getRomanFromNumber(5), equalTo("V"));
        assertThat(RomanConverter.getRomanFromNumber(7), equalTo("VII"));
        assertThat(RomanConverter.getRomanFromNumber(12), equalTo("XII"));
        assertThat(RomanConverter.getRomanFromNumber(15), equalTo("XV"));
        assertThat(RomanConverter.getRomanFromNumber(50), equalTo("L"));
        assertThat(RomanConverter.getRomanFromNumber(3999), equalTo("MMMCMXCIX")); //cas limite
    }
    
    
    //CONVERSION CHIFFRES ROMAINS VERS ENTIERS 
    @Test
    public void testRomanToDecimal() {
        assertThat(RomanConverter.getNumberFromRoman("I"), equalTo(1)); //cas de base
        assertThat(RomanConverter.getNumberFromRoman("IV"), equalTo(4));
        assertThat(RomanConverter.getNumberFromRoman("VII"), equalTo(7));
        assertThat(RomanConverter.getNumberFromRoman("X"), equalTo(10));
        assertThat(RomanConverter.getNumberFromRoman("LV"), equalTo(55));
        assertThat(RomanConverter.getNumberFromRoman("DI"), equalTo(501));
        assertThat(RomanConverter.getNumberFromRoman("MMMCMXCIX"), equalTo(3999)); // borne limite
    }


/*___________________________________________________________________________________________________________________________________________*/
/*                                                                                                                                           */
/*                                                                                                                                           */
/*                                       II. TESTS D'ECHEC ET DE VALIDATION                                                                  */       
/*                                                                                                                                           */
/*___________________________________________________________________________________________________________________________________________*/
    
    //TEST D'ECHEC SUR LES VALEURS NEGATIVES
    @Test
    public void testNegativeValues() {
        assertThat(exceptionOf(() -> RomanConverter.getRomanFromNumber(-2)), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getRomanFromNumber(-5)), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getRomanFromNumber(-10)), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getRomanFromNumber(-8)), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getRomanFromNumber(-1000)), instanceOf(IllegalArgumentException.class));
        
        //Avec assertThrows
        assertThrows(IllegalArgumentException.class, () -> RomanConverter.getRomanFromNumber(-2));
        assertThrows(IllegalArgumentException.class, () -> RomanConverter.getRomanFromNumber(-400));
    }
    
    //TESTS POUR LES HORS INTERVALLE [1;3999]
    @Test
    public void testOutOfRange() {
        assertThat(exceptionOf(() -> RomanConverter.getRomanFromNumber(0)), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getRomanFromNumber(4000)), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getRomanFromNumber(6000)), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getRomanFromNumber(4003)), instanceOf(IllegalArgumentException.class));
        
        // assertThrows
        assertThrows(IllegalArgumentException.class, () -> RomanConverter.getRomanFromNumber(0));
        assertThrows(IllegalArgumentException.class, () -> RomanConverter.getRomanFromNumber(4000));
    }
    
    @Test 
    public void testInvalidRomanRepetitions() {
        // Test d'échec sur répétitions invalides de symboles
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("IIII")), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("XXXX")), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("CCCC")), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("VVVV")), instanceOf(IllegalArgumentException.class));
        
        // Test d'échec sur répétitions de paires 
       assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("VV")), instanceOf(IllegalArgumentException.class));
       assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("LL")), instanceOf(IllegalArgumentException.class));
       assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("DD")), instanceOf(IllegalArgumentException.class));

        // Test avec assertThrows
        assertThrows(IllegalArgumentException.class, () -> RomanConverter.getNumberFromRoman("IIII"));
        assertThrows(IllegalArgumentException.class, () -> RomanConverter.getNumberFromRoman("MMMM"));
    }
    
    @Test
    public void testInvalidRomanAntecedents() { // ordre incorrect
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("IC")), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("XD")), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("IL")), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("XM")), instanceOf(IllegalArgumentException.class));
    }
    
    @Test
    public void testInvalidRomanFormats() {
        // Test d'échec sur formats romains invalides
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("")), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("ABC")), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("000")), instanceOf(IllegalArgumentException.class));
        assertThat(exceptionOf(() -> RomanConverter.getNumberFromRoman("XXTD")), instanceOf(IllegalArgumentException.class));
        
        // Avec assertThrows
        assertThrows(IllegalArgumentException.class, () -> RomanConverter.getNumberFromRoman(""));
        assertThrows(IllegalArgumentException.class, () -> RomanConverter.getNumberFromRoman("ABC"));
        assertThrows(IllegalArgumentException.class, () -> RomanConverter.getNumberFromRoman("000"));
        assertThrows(IllegalArgumentException.class, () -> RomanConverter.getNumberFromRoman("XXTD"));
    }

/*___________________________________________________________________________________________________________________________________________*/
/*                                                                                                                                           */
/*                                                                                                                                           */
/*                                      III. TESTS DE PROPRIETES                                                                             */       
/*                                                                                                                                           */
/*___________________________________________________________________________________________________________________________________________*/

    // Teste que pour toute valeur n dans [1;3999], fromRoman(toRoman(n)) = n
    @Test
    public void testRoundTripConversion() {
   
        for (int i = 1; i <= 3999; i++) {
            String roman = RomanConverter.getRomanFromNumber(i);
            int decimal = RomanConverter.getNumberFromRoman(roman);
            assertEquals(i, decimal, "La conversion aller-retour de " + i + " doit donner le même résultat");
        }
    }

/*___________________________________________________________________________________________________________________________________________*/
/*                                                                                                                                           */
/*                                                                                                                                           */
/*                               IV. TESTS DE LA CLASSE ROMANNUMBER                                                                           */      
/*                                                                                                                                           */
/*___________________________________________________________________________________________________________________________________________*/

    
    @Test
    public void testRomanNumberConstructors() {
        // Tests de constructeurs valides
        RomanNumber romanTen = new RomanNumber(10);
        RomanNumber romanFive = new RomanNumber("V");
        
        assertEquals(10, romanTen.intValue());
        assertEquals("X", romanTen.toString());
        assertEquals(5, romanFive.intValue());
        assertEquals("V", romanFive.toString());
        
        // Tests de constructeurs invalides
        assertThrows(IllegalArgumentException.class, () -> new RomanNumber("XXXX"),
            "La création d'un RomanNumber avec une valeur romaine invalide doit lever une IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> new RomanNumber(4000),
            "La création d'un RomanNumber avec un nombre hors plage doit lever une IllegalArgumentException");
    }
    
    @Test
    public void testRomanNumberSetters() { // TEST SUR LES SETTERS
        RomanNumber romanNumber = new RomanNumber(10);
        assertThrows(IllegalArgumentException.class, () -> romanNumber.setRoman("MMMMM"),
            "La définition d'une valeur romaine invalide doit lever une IllegalArgumentException");
        
        RomanNumber romanNumberFromString = new RomanNumber("X");
        assertThrows(IllegalArgumentException.class, () -> romanNumberFromString.setValue(-1),
            "La définition d'une valeur numérique négative doit lever une IllegalArgumentException");
    }
    
    
    
    //TESTS SUR LES METHODES HERITEES DE NUMBER 
    @Test
    public void testRomanNumberAsNumber() { 
        RomanNumber romanFive = new RomanNumber("V");
        
        assertEquals(5, romanFive.intValue(), "intValue() doit retourner 5");
        assertEquals(5.0, romanFive.doubleValue(), 0.01, "doubleValue() doit retourner 5.0");
        assertEquals(5.0f, romanFive.floatValue(), 0.01, "floatValue() doit retourner 5.0f");
        assertEquals(5L, romanFive.longValue(), "longValue() doit retourner 5L");
        assertEquals("V", romanFive.toString(), "toString() doit retourner la représentation romaine");
    }
    
    //// VERIFICATION de l'interface Comparable avec RomanNumber
    @Test
    public void testRomanNumberComparable() {
        
        RomanNumber romanTen = new RomanNumber(10);
        RomanNumber romanFive = new RomanNumber("V");
        
        assertTrue(romanTen.compareTo(romanFive) > 0, "10 doit être supérieur à 5");
        assertTrue(romanFive.compareTo(romanTen) < 0, "5 doit être inférieur à 10");
        assertEquals(0, romanFive.compareTo(new RomanNumber(5)), "5 doit être égal à 5");
        
        //l'interface Comparable avec AUTRE TYPES DE NOMBRES
        assertTrue(romanTen.compareTo(5) > 0, "10 doit être supérieur à 5 (Integer)");
        assertTrue(romanTen.compareTo(15.0) < 0, "10 doit être inférieur à 15.0 (Double)");
        assertEquals(0, romanTen.compareTo(10L), "10 doit être égal à 10L (Long)");
        
        // Test avec Float
        Float tenFloat = 10.0f;
        assertEquals(0, romanTen.compareTo(tenFloat), "Une instance RomanNumber de 10 doit être équivalente à un Float de 10.0");
    }

    // était déjà  là ... pour gérer les exceptions ... 
    public static Throwable exceptionOf(Callable<?> callable) {
        try {
            callable.call();
            return null;
        } catch (Throwable t) {
            return t;
        }
    }










	 


}
