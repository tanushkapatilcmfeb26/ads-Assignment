package com.pgcp.feb26;

public class Assignment4Q11 {
	

	    static class Node {
	        int data;
	        Node left, right;

	        Node(int d) { data = d; }
	    }

	    static int findMin(Node root) {
	        while (root.left != null) {
	            root = root.left;
	        }
	        return root.data;
	    }

	    static int findMax(Node root) {
	        while (root.right != null) {
	            root = root.right;
	        }
	        return root.data;
	    }

	    public static void main(String[] args) {
	        Node root = new Node(50);
	        root.left = new Node(30);
	        root.right = new Node(70);
	        root.left.left = new Node(20);
	        root.left.right = new Node(40);
	        root.right.right = new Node(80);

	        System.out.println("Min: " + findMin(root));
	        System.out.println("Max: " + findMax(root));
	    }
	}

