package com.ePirate163.minim;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;
import shape.TriangleDisplay2;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public final class Minim extends JavaPlugin implements Listener {

    private final List<TriangleDisplay2> spawnedDisplays = new ArrayList<>();


    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        try {
            Files.createDirectories(getDataFolder().toPath().resolve("objects"));
            getLogger().info("Minim/objects directory created.");
        } catch (IOException e) {
            getLogger().severe("Could not create objects folder: " + e.getMessage());
            getServer().getPluginManager().disablePlugin(this);
            return;
        }



        getLogger().info("Minim enabled.");
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();

        spawnIcosahedron(player);
    }

    private void spawnIcosahedron(Player player) {

        BlockData white = Bukkit.createBlockData(Material.WHITE_CONCRETE);
        BlockData black = Bukkit.createBlockData(Material.BLACK_CONCRETE);
        BlockData red = Bukkit.createBlockData(Material.RED_CONCRETE);

        Location anchor = player.getLocation().clone().setRotation(0,0);

        Vector[] vertices = {
                new Vector( 0.000000,  1.000000,  0.000000),

                new Vector( 0.894427,  0.447214,  0.000000),
                new Vector( 0.276393,  0.447214,  0.850651),
                new Vector(-0.723607,  0.447214,  0.525731),
                new Vector(-0.723607,  0.447214, -0.525731),
                new Vector( 0.276393,  0.447214, -0.850651),

                new Vector( 0.723607, -0.447214,  0.525731),
                new Vector(-0.276393, -0.447214,  0.850651),
                new Vector(-0.894427, -0.447214,  0.000000),
                new Vector(-0.276393, -0.447214, -0.850651),
                new Vector( 0.723607, -0.447214, -0.525731),

                new Vector( 0.000000, -1.000000,  0.000000)
        };

        TriangleDisplay2 display1 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[0]), anchor.clone().add(vertices[1]), anchor.clone().add(vertices[2]));
        display1.setBlock(red);
        TriangleDisplay2 display2 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[0]), anchor.clone().add(vertices[2]), anchor.clone().add(vertices[3]));
        display2.setBlock(black);
        TriangleDisplay2 display3 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[0]), anchor.clone().add(vertices[3]), anchor.clone().add(vertices[4]));
        display3.setBlock(white);
        TriangleDisplay2 display4 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[0]), anchor.clone().add(vertices[4]), anchor.clone().add(vertices[5]));
        display4.setBlock(black);
        TriangleDisplay2 display5 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[0]), anchor.clone().add(vertices[5]), anchor.clone().add(vertices[1]));
        display5.setBlock(white);

        TriangleDisplay2 display6 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[1]), anchor.clone().add(vertices[2]), anchor.clone().add(vertices[6]));
        display6.setBlock(white);
        TriangleDisplay2 display7 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[2]), anchor.clone().add(vertices[3]), anchor.clone().add(vertices[7]));
        display7.setBlock(white);
        TriangleDisplay2 display8 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[3]), anchor.clone().add(vertices[4]), anchor.clone().add(vertices[8]));
        display8.setBlock(red);
        TriangleDisplay2 display9 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[4]), anchor.clone().add(vertices[5]), anchor.clone().add(vertices[9]));
        display9.setBlock(red);
        TriangleDisplay2 display10 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[5]), anchor.clone().add(vertices[1]), anchor.clone().add(vertices[10]));
        display10.setBlock(red);

        TriangleDisplay2 display11 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[6]), anchor.clone().add(vertices[7]), anchor.clone().add(vertices[2]));
        display11.setBlock(red);
        TriangleDisplay2 display12 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[7]), anchor.clone().add(vertices[8]), anchor.clone().add(vertices[3]));
        display12.setBlock(black);
        TriangleDisplay2 display13 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[8]), anchor.clone().add(vertices[9]), anchor.clone().add(vertices[4]));
        display13.setBlock(white);
        TriangleDisplay2 display14 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[9]), anchor.clone().add(vertices[10]), anchor.clone().add(vertices[5]));
        display14.setBlock(black);
        TriangleDisplay2 display15 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[10]), anchor.clone().add(vertices[6]), anchor.clone().add(vertices[1]));
        display15.setBlock(black);

        TriangleDisplay2 display16 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[6]), anchor.clone().add(vertices[7]), anchor.clone().add(vertices[11]));
        display16.setBlock(black);
        TriangleDisplay2 display17 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[7]), anchor.clone().add(vertices[8]), anchor.clone().add(vertices[11]));
        display17.setBlock(white);
        TriangleDisplay2 display18 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[8]), anchor.clone().add(vertices[9]), anchor.clone().add(vertices[11]));
        display18.setBlock(black);
        TriangleDisplay2 display19 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[9]), anchor.clone().add(vertices[10]), anchor.clone().add(vertices[11]));
        display19.setBlock(white);
        TriangleDisplay2 display20 = new TriangleDisplay2(anchor, anchor.clone().add(vertices[10]), anchor.clone().add(vertices[6]), anchor.clone().add(vertices[11]));
        display20.setBlock(red);

        spawnedDisplays.add(display1);
        spawnedDisplays.add(display2);
        spawnedDisplays.add(display3);
        spawnedDisplays.add(display4);
        spawnedDisplays.add(display5);
        spawnedDisplays.add(display6);
        spawnedDisplays.add(display7);
        spawnedDisplays.add(display8);
        spawnedDisplays.add(display9);
        spawnedDisplays.add(display10);
        spawnedDisplays.add(display11);
        spawnedDisplays.add(display12);
        spawnedDisplays.add(display13);
        spawnedDisplays.add(display14);
        spawnedDisplays.add(display15);
        spawnedDisplays.add(display16);
        spawnedDisplays.add(display17);
        spawnedDisplays.add(display18);
        spawnedDisplays.add(display19);
        spawnedDisplays.add(display20);


        getLogger().info("Spawned grass block display for " + player.getName() + ".");
    }

    @Override
    public void onDisable() {
        for (TriangleDisplay2 display : spawnedDisplays) {
            display.remove();
        }

        spawnedDisplays.clear();

        getLogger().info("Minim disabled. Removed grass block display(s).");
    }
}
