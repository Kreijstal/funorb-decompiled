/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class DungeonPreviewSelection {
    static boolean field_i;
    static Raider field_e;
    static boolean field_g;
    static RgbSprite field_d;
    static String field_a;
    static boolean field_b;
    static Random field_f;
    static int field_c;
    static String field_h;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        field_f = null;
        field_h = null;
        if (!param0) {
          field_d = null;
          field_a = null;
          field_e = null;
          return;
        }
        field_f = (Random) null;
        field_d = null;
        field_a = null;
        field_e = null;
    }

    static {
        field_z = "ld.A(";
        field_a = "Create a free account to start using this feature";
        field_b = true;
        field_f = new Random();
        field_h = "Teleport";
    }
}
