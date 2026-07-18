package shape;

import org.bukkit.Location;
import org.bukkit.block.data.BlockData;
import org.bukkit.util.Vector;


public class ObjectDisplay2 {
    private Location anchor;
    private TriangleDisplay2[] triangleDisplays;

    public ObjectDisplay2(Location anchor, Location[][] triangleLocations) {
        if (triangleLocations.length == 0) {
            throw new IllegalArgumentException("Object must have at least 1 triangle.");
        }

        triangleDisplays = new TriangleDisplay2[triangleLocations.length];

        for (int i = 0; i < triangleLocations.length; i++) {
            if (triangleLocations[i].length != 3) {
                throw new IllegalArgumentException("Triangle must have exactly 3 vertices.");
            }

            triangleDisplays[i] = new TriangleDisplay2(anchor,
                    triangleLocations[i][0],
                    triangleLocations[i][1],
                    triangleLocations[i][2]);
        }

        this.anchor = anchor.clone();
    }

    public ObjectDisplay2(Location anchor, Vector[][] triangleVectors) {
        if (triangleVectors.length == 0) {
            throw new IllegalArgumentException("Object must have at least 1 triangle.");
        }

        triangleDisplays = new TriangleDisplay2[triangleVectors.length];

        for (int i = 0; i < triangleVectors.length; i++) {
            if (triangleVectors[i].length != 3) {
                throw new IllegalArgumentException("Triangle must have exactly 3 vertices.");
            }

            triangleDisplays[i] = new TriangleDisplay2(anchor,
                    anchor.clone().add(triangleVectors[i][0]),
                    anchor.clone().add(triangleVectors[i][1]),
                    anchor.clone().add(triangleVectors[i][2]));
        }

        this.anchor = anchor.clone();
    }

    public void setBlocks(BlockData[] blocks) {
        if (blocks.length != triangleDisplays.length) {
            throw new IllegalArgumentException("The number of block types and triangles must match.");
        }
        for (int i = 0; i < blocks.length; i++) {
            triangleDisplays[i].setBlock(blocks[i]);
        }
    }

    public void remove() {
        for (TriangleDisplay2 triangleDisplay : triangleDisplays) {
            triangleDisplay.remove();
        }
    }
}
