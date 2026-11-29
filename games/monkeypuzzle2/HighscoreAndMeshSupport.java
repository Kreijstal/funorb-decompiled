/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class HighscoreAndMeshSupport {
    static String field_b;
    static Sprite[] field_c;
    static ResourceArchive field_a;
    static int[] field_g;
    static String field_e;
    static int field_d;
    static java.util.zip.CRC32 field_f;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_e = null;
        int var1 = -66 % ((-46 - param0) / 55);
        field_f = null;
        field_g = null;
        field_c = null;
        field_b = null;
    }

    static {
        field_z = "cl.A(";
        field_b = "You scored: <%0>";
        field_g = new int[128];
        field_f = new java.util.zip.CRC32();
    }
}
