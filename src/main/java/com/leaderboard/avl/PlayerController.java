package com.leaderboard.avl;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@CrossOrigin
public class PlayerController {

	static AVLTree tree = new AVLTree();
	static Node root = null;

    @PostMapping("/add")
    public String addPlayer(@RequestBody Player p) {
        root = tree.insert(root, p);
        return "Player Added";
    }
    @GetMapping("/height")
    public int getHeight() {
        return tree.height(root);
    }
    
    @DeleteMapping("/clear")
    public String clearAll() {
        root = null;
        return "All players cleared";
    }
    
    @GetMapping("/search/{id}")
    public Player search(@PathVariable int id) {
        Node node = tree.search(root, id);
        return node != null ? node.player : null;
    }
    
    @GetMapping("/ranks")
    public List<Player> getRanks() {
        List<Player> list = new ArrayList<>();
        tree.collectDesc(root, list);
        return list;
    }

    @PutMapping("/update/{id}/{points}")
    public String update(@PathVariable int id, @PathVariable int points) {
        Node node = tree.search(root, id);

        if (node == null) return "Player not found";

        root = tree.delete(root, node.player);
        node.player.points += points;
        root = tree.insert(root, node.player);

        return "Updated";
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        Node node = tree.search(root, id);

        if (node == null) return "Player not found";

        root = tree.delete(root, node.player);
        return "Deleted";
    }
}
