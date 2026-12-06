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

    if (tree.search(root, p.playerId) != null)
        return "Player ID already exists";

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

    if (node == null)
        return "Player not found";

    // Preserve the original Player object
    Player player = node.player;

    // Remove player using the old score
    root = tree.delete(root, player);

    // Increase player points
    player.points += points;

    // Insert again with updated points
    root = tree.insert(root, player);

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
