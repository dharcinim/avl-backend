package com.leaderboard.avl;

import java.util.*;

public class AVLTree {

    int height(Node n) {
        return n == null ? 0 : n.height;
    }

    int getBalance(Node n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }


    int compare(Player a, Player b) {
        if (a.playerId == b.playerId) return 0;

        if (a.points != b.points)
            return Integer.compare(a.points, b.points);

        return Integer.compare(a.playerId, b.playerId);
    }

   
    
Node insert(Node node, Player player) {
    if (node == null)
        return new Node(player);

    if (compare(player, node.player) < 0)
        node.left = insert(node.left, player);
    else
        node.right = insert(node.right, player);

    // Update height
    node.height = 1 + Math.max(
        height(node.left),
        height(node.right)
    );

    // Check balance factor
    int balance = getBalance(node);

    // LL Case
    if (balance > 1 && compare(player, node.left.player) < 0)
        return rightRotate(node);

    // RR Case
    if (balance < -1 && compare(player, node.right.player) > 0)
        return leftRotate(node);

    // LR Case
    if (balance > 1 && compare(player, node.left.player) > 0) {
        node.left = leftRotate(node.left);
        return rightRotate(node);
    }

    // RL Case
    if (balance < -1 && compare(player, node.right.player) < 0) {
        node.right = rightRotate(node.right);
        return leftRotate(node);
    }

    return node;
}


    Node search(Node root, int id) {
        if (root == null) return null;

        if (root.player.playerId == id)
            return root;

        Node left = search(root.left, id);
        if (left != null) return left;

        return search(root.right, id);
    }

    void collectDesc(Node root, List<Player> list) {
        if (root == null) return;

        collectDesc(root.right, list);
        list.add(root.player);
        collectDesc(root.left, list);
    }
    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.println(root.player.playerId + " " + root.player.name + " " + root.player.points);
            inorder(root.right);
        }
        
    }
    
    Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null)
            current = current.left;
        return current;
    }
    
    Node delete(Node root, Player player) {
        if (root == null) return root;

        if (compare(player, root.player) < 0)
            root.left = delete(root.left, player);
        else if (compare(player, root.player) > 0)
            root.right = delete(root.right, player);
        else {
            if ((root.left == null) || (root.right == null)) {
                Node temp = (root.left != null) ? root.left : root.right;
                root = temp;
            } else {
                Node temp = minValueNode(root.right);
                root.player = temp.player;
                root.right = delete(root.right, temp.player);
            }
        }

        if (root == null) return root;

        root.height = Math.max(height(root.left), height(root.right)) + 1;

        int balance = getBalance(root);

        if (balance > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        if (balance < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }
    
    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }
    
    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }
    
    void reverseInorder(Node root, int[] count, int n) {
        if (root == null || count[0] >= n) return;

        reverseInorder(root.right, count, n);

        if (count[0] < n) {
            System.out.println((count[0] + 1) + " -> " +
                    root.player.name + " (" + root.player.points + ")");
            count[0]++;
        }

        reverseInorder(root.left, count, n);
    }
    
    
    void showAllRanks(Node root, int[] rank) {
        if (root == null) return;

        showAllRanks(root.right, rank);

        System.out.println("Rank " + rank[0] + " -> " +
                root.player.name + " (" + root.player.points + ")");
        rank[0]++;

        showAllRanks(root.left, rank);
    }
}
