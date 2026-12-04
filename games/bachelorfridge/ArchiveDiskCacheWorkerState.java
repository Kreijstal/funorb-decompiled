/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveDiskCacheWorkerState {
    static ArchiveSourceManager field_c;
    static char[] field_a;
    static int[][] field_b;
    private static String field_z;

    public static void releaseStatics(byte param0) {
        field_a = null;
        field_b = (int[][]) null;
        field_c = null;
        int var1 = 108 % ((-41 - param0) / 40);
    }

    static {
        field_z = "ga.A(";
        field_a = new char[]{(char)95, (char)97, (char)98, (char)99, (char)100, (char)101, (char)102, (char)103, (char)104, (char)105, (char)106, (char)107, (char)108, (char)109, (char)110, (char)111, (char)112, (char)113, (char)114, (char)115, (char)116, (char)117, (char)118, (char)119, (char)120, (char)121, (char)122, (char)48, (char)49, (char)50, (char)51, (char)52, (char)53, (char)54, (char)55, (char)56, (char)57};
        field_b = new int[][]{new int[]{1, 1, 0, 1, 2, 1, 1, 1}, new int[]{1, 1, 1, 2, 1, 0, 1, 1}, new int[]{2, 1, 1, 1, 0, 1, 1, 1}, new int[]{1, 0, 1, 1, 1, 2, 1, 1}, new int[]{0, 1, 2, 1, 1, 1, 1, 1}, new int[]{1, 2, 1, 0, 1, 1, 1, 1}, new int[]{1, 1, 1, 1, 1, 1, 1, 2}, new int[]{1, 1, 1, 1, 1, 1, 2, 1}};
    }
}
