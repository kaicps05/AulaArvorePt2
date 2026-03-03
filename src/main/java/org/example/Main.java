package org.example;

public class Main {
    static class Node {
        int value;
        Node Left, Right;
        Node(int value) {this.value = value;}
    }

    static void PreOrder(Node n){
        if (n == null) return;
        System.out.println(n.value + " ");
        PreOrder(n.Left);
        PreOrder(n.Right);
    }

    static void InOrder (Node n){
        if (n == null) return;
        InOrder(n.Left);
        System.out.println(n.value + " ");
        InOrder(n.Right);
    }

    static void PosOrder(Node n){
        if(n == null)return;
        PosOrder(n.Left);
        PosOrder(n.Right);
        System.out.println(n.value + " ");
    }

    public static void main(String [] args){
        Node root = new Node(10);
        root.Left = new Node(5);
        root.Right = new Node(15);
        root.Left.Left = new Node(2);
        root.Left.Right = new Node(7);
        root.Right.Right = new Node(20);

        System.out.println("PreOrder : ");
        PreOrder(root);
        System.out.println();

        System.out.println("InOrder : ");
        InOrder(root);
        System.out.println();

        System.out.println("PosOrder : ");
        PosOrder(root);
        System.out.println();
    }
}
