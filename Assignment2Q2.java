package com.pgcp.feb26;
import java.util.Arrays;
public class Assignment2Q2 {


	    public static void main(String[] args) {
	        int[] arr = {1, 3, 5, 7};
	        int n = arr.length;
	        int key = 4;

	        int[] newArr = new int[n + 1];

	        int i = n - 1;
	        while (i >= 0 && arr[i] > key) {
	            newArr[i + 1] = arr[i];
	            i--;
	        }

	        newArr[i + 1] = key;
	        for (int j = 0; j <= i; j++) {
	            newArr[j] = arr[j];
	        }

	        System.out.println(Arrays.toString(newArr));
	    }
	}

