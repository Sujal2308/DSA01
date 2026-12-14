package Trees;

import java.util.Scanner;

public class Tree01 {
    Node root;

    public void insert(Scanner sc){
        System.out.println("Enter root value");
        int val = sc.nextInt();
        root = new Node(val);
        insert(sc,root);
    }

    public void insert(Scanner sc, Node n){
        System.out.println("Do you wanna enter left of: "+n.val);
        boolean isLeft = sc.nextBoolean();
        if(isLeft){
            System.out.println("Enter left node val of: "+n.val);
            int val = sc.nextInt();
            n.left = new Node(val);
            insert(sc,n.left);
        }
        System.out.println("Do you wanna enter right of: "+n.val);
        boolean isRight = sc.nextBoolean();
        if(isRight){
            System.out.println("Enter right node val of:"+n.val);
            int val = sc.nextInt();
            n.right = new Node(val);
            insert(sc,n.right);
        }
    }

    private class Node{
        int val;
        Node left;
        Node right;
        Node(int val){
            this.val = val;
        }
    }
}
