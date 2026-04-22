package com.pgcp.feb26;

public class Assignment4Q10 {



	    static class Node {
	        int data;
	        Node left, right;

	        Node(int d) { data = d; }
	    }

	    static boolean search(Node root, int key) {
	        if (root == null) return false;

	        if (root.data == key) return true;

	        if (key < root.data)
	            return search(root.left, key);
	        else
	            return search(root.right, key);
	    }

	    public static void main(String[] args) {
	        Node root = new Node(50);
	        root.left = new Node(30);
	        root.right = new Node(70);
	        root.left.left = new Node(20);
	        root.left.right = new Node(40);
	        root.right.left = new Node(60);
	        root.right.right = new Node(80);

	        System.out.println(search(root, 40) ? "Found" : "Not Found");
	        System.out.println(search(root, 90) ? "Found" : "Not Found");
	    }
	}