package com.pgcp.feb26;
import java.util.*;
public class Assignment2Q3 {

		    public static void main(String[] args) {
		        int arr[] = {3, 5, 1, 2};

		        for (int i = 0; i < arr.length - 1; i++) {
		            int maxIndex = i;

		            for (int j = i + 1; j < arr.length; j++) {
		                if (arr[j] > arr[maxIndex]) {
		                    maxIndex = j;
		                }
		            }

		            // Swap
		            int temp = arr[i];
		            arr[i] = arr[maxIndex];
		            arr[maxIndex] = temp;
		        }

		        System.out.println(Arrays.toString(arr));
		    }
		

	}


