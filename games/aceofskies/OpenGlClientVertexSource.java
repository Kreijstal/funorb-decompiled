/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlClientVertexSource extends OpenGlClientMemoryBuffer implements OpenGlVertexSource {
    static ArchiveSourceManager field_c;

    public final int getBufferObjectId(int param0) {
        if (param0 != 6530) {
          OpenGlClientVertexSource.checkClientServiceInitializationGuard(5);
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

    final static String formatPageCounter(int param0, int param1, byte param2) {
        if (param2 == 66) {
          return param1 + "/" + param0;
        }
        OpenGlClientVertexSource.clearStaticReferences(-71);
        return param1 + "/" + param0;
    }

    final static void checkClientServiceInitializationGuard(int param0) {
        if (param0 != 5665) {
          OpenGlClientVertexSource.checkClientServiceInitializationGuard(-43);
        }
    }

    OpenGlClientVertexSource(OpenGlRenderer param0, int param1, byte[] param2, int param3) {
        super(param0, param2, param3);
    }

    static {
    }
}
