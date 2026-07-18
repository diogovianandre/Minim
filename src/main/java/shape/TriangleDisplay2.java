package shape;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Display;
import org.bukkit.util.Vector;
import org.joml.Matrix4f;

import java.util.Objects;

public class TriangleDisplay2 {
    private static final double MIN_L = 1e-3;
    private static final float THICKNESS = 0.005f;
    private Location anchor;
    private Location p1;
    private Location p2;
    private Location p3;

    private final BlockDisplay[] parts = new BlockDisplay[3];

    public TriangleDisplay2(Location anchor, Location p1, Location p2, Location p3) {
        validateTriangle(anchor, p1, p2, p3);
        this.anchor = anchor.clone();
        this.p1 = p1.clone();
        this.p2 = p2.clone();
        this.p3 = p3.clone();
        spawnParts();
        applyCommonDefaults();
        update();
    }

    public TriangleDisplay2(Location anchor, Vector v1, Vector v2, Vector v3) {
        Location p1 = anchor.clone().add(v1);
        Location p2 = anchor.clone().add(v2);
        Location p3 = anchor.clone().add(v3);

        this(anchor, p1, p2, p3);
    }

    private void validateTriangle(Location anchor, Location p1, Location p2, Location p3) {
        if (anchor == null || p1 == null || p2 == null || p3 == null) {
            throw new IllegalArgumentException("Points cannot be null.");
        }

        World world = anchor.getWorld();
        if (world == null) {
            throw new IllegalArgumentException("Anchor has no world.");
        }

        if (!Objects.equals(world, p1.getWorld()) || !Objects.equals(world, p2.getWorld()) || !Objects.equals(world, p3.getWorld())) {
            throw new IllegalArgumentException("All points must be in the same world.");
        }

        Vector p1v = p1.toVector();
        Vector p2v = p2.toVector();
        Vector p3v = p3.toVector();

        Vector p1p2 = p2v.clone().subtract(p1v);
        Vector p1p3 = p3v.clone().subtract(p1v);
        Vector p2p3 = p3v.clone().subtract(p2v);

        if (p1p2.lengthSquared() <= MIN_L * MIN_L || p2p3.lengthSquared() <= MIN_L * MIN_L || p1p3.lengthSquared() <= MIN_L * MIN_L) {
            throw new IllegalArgumentException("The triangle is too small.");
        }

        Vector n = p1p2.clone().crossProduct(p2p3);

        if (n.lengthSquared() <= 1e-12) {
            throw new IllegalArgumentException("The triangle is degenerate.");
        }
    }

    public void setBlock(BlockData block) {
        Objects.requireNonNull(block, "BlockData cannot be null.");
        for (BlockDisplay part : parts) {
            part.setBlock(block);
        }
    }

    public void remove() {
        for (BlockDisplay part : parts) {
            part.remove();
        }
    }

    private void spawnParts() {
        World world = anchor.getWorld();
        for (int i = 0; i < parts.length; i++) {
            parts[i] = world.spawn(anchor, BlockDisplay.class);
        }
    }

    private void applyCommonDefaults() {
        for (BlockDisplay part : parts) {
            part.setGravity(false);
            part.setPersistent(false);
            part.setViewRange(64.0f);
            part.setShadowRadius(0f);
            part.setShadowStrength(0f);
            part.setBrightness(new Display.Brightness(15, 15));
        }
    }

    private void update() {
        Vector base = anchor.toVector();

        Vector p1v = p1.toVector();
        Vector p2v = p2.toVector();
        Vector p3v = p3.toVector();

        Vector p1p2 = p2v.clone().subtract(p1v);
        Vector p1p3 = p3v.clone().subtract(p1v);

        Vector normal = p1p2.clone().crossProduct(p1p3);

        normal.normalize().multiply(THICKNESS);

        Vector localP1 = p1v.clone().subtract(base);

        Matrix4f Tmatrix = new Matrix4f()
                .m00((float) p1p2.getX()).m10((float) p1p3.getX()).m20((float) normal.getX()).m30((float) localP1.getX())
                .m01((float) p1p2.getY()).m11((float) p1p3.getY()).m21((float) normal.getY()).m31((float) localP1.getY())
                .m02((float) p1p2.getZ()).m12((float) p1p3.getZ()).m22((float) normal.getZ()).m32((float) localP1.getZ())
                .m03(0f)                .m13(0f)                .m23(0f)                .m33(1f);

        parts[0].setTransformationMatrix(new Matrix4f(Tmatrix).mul(Tpart0()));
        parts[1].setTransformationMatrix(new Matrix4f(Tmatrix).mul(Tpart1()));
        parts[2].setTransformationMatrix(new Matrix4f(Tmatrix).mul(Tpart2()));
    }

    private Matrix4f Tpart0() {
        return new Matrix4f()
                .m00(.5f).m10(-.5f).m20(0f).m30(.5f)
                .m01(0f).m11(.5f).m21(0f).m31(0f)
                .m02(0f).m12(0f).m22(1f).m32(0f)
                .m03(0f).m13(0f).m23(0f).m33(1f);
    }

    private Matrix4f Tpart1() {
        return new Matrix4f()
                .m00(.5f).m10(0f).m20(0f).m30(0f)
                .m01(0f).m11(.5f).m21(0f).m31(0f)
                .m02(0f).m12(0f).m22(1f).m32(0f)
                .m03(0f).m13(0f).m23(0f).m33(1f);
    }

    private Matrix4f Tpart2() {
        return new Matrix4f()
                .m00(.5f).m10(0f).m20(0f).m30(0f)
                .m01(-.5f).m11(.5f).m21(0f).m31(.5f)
                .m02(0f).m12(0f).m22(1f).m32(0f)
                .m03(0f).m13(0f).m23(0f).m33(1f);
    }
}
