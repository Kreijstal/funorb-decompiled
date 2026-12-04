/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class om extends OpenGlClientMemoryBuffer implements fq {
    static ArchiveSourceManager field_c;

    public final int a(int param0) {
        if (param0 != 6530) {
          om.c(5);
          return 0;
        }
        return 0;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != -21649) {
          field_c = (ArchiveSourceManager) null;
        }
    }

    final static String a(int param0, int param1, byte param2) {
        if (param2 == 66) {
          return param1 + "/" + param0;
        }
        om.clearStaticReferences(-71);
        return param1 + "/" + param0;
    }

    final static void c(int param0) {
        if (param0 != 5665) {
          om.c(-43);
        }
    }

    om(OpenGlRenderer param0, int param1, byte[] param2, int param3) {
        super(param0, param2, param3);
    }

    static {
    }
}
