package com.pgcp.feb26;

public class Assignment1Q2 {

	    static int fibonacci(int n) {
	        if (n < 0) {
	            return -1; 
	        }

	        if (n == 0) return 0; 
	        if (n == 1) return 1; 
	        return fibonacci(n - 1) + fibonacci(n - 2);
	    }   public static void main(String[] args) {
	        int result = fibonacci(5);

	        if (result == -1) {
	            System.out.println("Invalid input");
	        } else {
	   System.out.println(result); 
	        }
	    }
	
	}


