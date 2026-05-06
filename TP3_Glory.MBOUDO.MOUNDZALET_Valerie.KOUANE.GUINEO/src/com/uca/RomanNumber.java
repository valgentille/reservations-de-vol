package com.uca;

//public class RomanNumber extends Number implements Comparable<RomanNumber> {
public class RomanNumber extends Number implements Comparable<Number>{ //faire en sorte qu'un nombre romain soit comparable à n'importe quel autre nombre
	
	private String roman;
	
	private int value;
	
	public RomanNumber(){
		//Ignored
	}
	
	public RomanNumber(String roman){
		this.roman = roman;
		this.value = RomanConverter.getNumberFromRoman(this.roman);
	}
	
	public RomanNumber(int value){
		this.value = value;
		this.roman = RomanConverter.getRomanFromNumber(this.value);
	}
	
	public RomanNumber(int value, String roman){
		this.value = value;
		this.roman = roman;
	}
	
	public String getRoman(){
		return this.roman;
	}
	
	public int getValue(){
		return this.value;
	}
	
	public void setRoman(String roman){
		this.roman = roman;
		this.value = RomanConverter.getNumberFromRoman(this.roman);
	}
	public void setValue(int value){
		this.value = value;
		this.roman = RomanConverter.getRomanFromNumber(this.value);
	}
	
	@Override
	public int compareTo(Number other) {
	    if (other instanceof Integer) 
	    {
		return Integer.compare(this.intValue(), other.intValue());
	    }
	     else if (other instanceof Long) {
		return Long.compare(this.longValue(), other.longValue());
	    } 
	    else if (other instanceof Float) {
		return Float.compare(this.floatValue(), other.floatValue());
	    } 
	    else if (other instanceof Double) {
		return Double.compare(this.doubleValue(), other.doubleValue());
	    } 
	    else if (other instanceof Short) {
		return Integer.compare(this.intValue(), other.intValue());
	    } 
	    else if (other instanceof Byte) {
		return Integer.compare(this.intValue(), other.intValue());
	    }
	     else 
	    {               //Cas par défaut
			    //Méthode pour comparer notre type à un Number (Number est une classe abstraite du paque java.lang)
	                   //pour permettre le tri, la recherche et la comparaison
	                   //On utilise doubleValue pour s'assurer de la précision numérique
		return Double.compare(this.doubleValue(), other.doubleValue());
	    }
	}

	
	
	
	
	
	
	
	/**
	* @{inheritDoc}
	*/
	@Override
	public double doubleValue() {
		return (double)this.value;
	}

	/**
	* @{inheritDoc}
	*/
	@Override
	public float floatValue(){
		return (float) this.value;
	}

	/**
	* @{inheritDoc}
	*/
	@Override
	public int intValue() {
		return (int) this.value;
	}

	/**
	* @{inheritDoc}
	*/
	@Override
	public long longValue() {
		return (long) this.value;
	}

	//@Override
	//public String toString() {
	//	return String.valueOf(this.value);
	//}
	
	 @Override
	    public String toString() {
		return this.roman;
	    }
	
	
	// @Override
    //public int compareTo(RomanNumber other) {
     //   return Integer.compare(this.value, other.value);
   // }
}
