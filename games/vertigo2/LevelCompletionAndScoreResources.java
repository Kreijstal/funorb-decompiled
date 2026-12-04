/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LevelCompletionAndScoreResources {
    static java.util.zip.CRC32 field_d;
    static String field_c;
    static MusicTrack field_b;
    static volatile int field_a;
    static int[] field_e;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        field_b = null;
        field_d = null;
        field_c = null;
        if (param0) {
          field_c = (String) null;
        }
    }

    static {
        field_z = "kc.A(";
        field_c = "Name";
        field_d = new java.util.zip.CRC32();
        field_a = 0;
    }
}
