package com.pgcp.feb26;

public class Assignment1Q3 {
	    
	    static String reverse(String str) {
	        if (str == null || str.length() <= 1) {
	            return str;
	        }
	        
	        return reverse(str.substring(1)) + str.charAt(0);
	    }

	    public static void main(String[] args) {
	        System.out.println(reverse("recursion")); 
	}
	}

