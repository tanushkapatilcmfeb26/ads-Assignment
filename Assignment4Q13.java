package com.pgcp.feb26;

public class Assignment4Q13 {


	    static class Node {
	        int data;
	        Node left, right;

	        Node(int d) { data = d; }
	    }

	    static int height(Node root) {
	        if (root == null) return 0;
	        return Math.max(height(root.left), height(root.right)) + 1;
	    }

	    static boolean isBalanced(Node root) {
	        if (root == null) return true;

	        int left = height(root.left);
	        int right = height(root.right);

	        if (Math.abs(left - right) > 1)
	            return false;

	        return isBalanced(root.left) && isBalanced(root.right);
	    }

	    public static void main(String[] args) {
	        Node root = new Node(1);
	        root.left = new Node(2);
	        root.left.left = new Node(3);
	        root.left.left.left = new Node(4); // skewed

	        System.out.println(isBalanced(root)); // false
	    }
	}

