package com.pgcp.feb26;

public class Assignment4Q8 {
 static class Node {
	        int data;
	        Node left, right;
	        Node(int d) { data = d; }
	    }

	    static void inorder(Node root) {
	        if (root != null) {
	            inorder(root.left);
	            System.out.print(root.data + " ");
	            inorder(root.right);
	        }
	    }

	    static void preorder(Node root) {
	        if (root != null) {
	            System.out.print(root.data + " ");
	            preorder(root.left);
	            preorder(root.right);
	        }
	    }

	    static void postorder(Node root) {
	        if (root != null) {
	            postorder(root.left);
	            postorder(root.right);
	            System.out.print(root.data + " ");
	        }
	    }
	}
