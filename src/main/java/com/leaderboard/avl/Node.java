package com.leaderboard.avl;

public class Node {
    Player player;
    Node left, right;
    int height;

    public Node(Player player) {
        this.player = player;
        this.height = 1;
    }
}