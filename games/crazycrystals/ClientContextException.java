/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientContextException extends RuntimeException {
    String field_a;
    Throwable field_c;
    static HighScoreNameEntry[] field_d;
    static int[] field_b;

    final static int getNoticeContentWidth(int param0) {
        if (param0 != 255) {
          return -99;
        }
        return DisplayModeCatalog.field_a - FullscreenNoticeType.field_c;
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        field_d = null;
        if (!param0) {
          field_b = (int[]) null;
        }
    }

    ClientContextException(Throwable param0, String param1) {
        this.field_a = param1;
        this.field_c = param0;
    }

    final static void clearSharedMouseHandler(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (IntrusiveDequeIterator.field_b != null) {
          var1 = IntrusiveDequeIterator.field_b;
          synchronized (var1) {
            IntrusiveDequeIterator.field_b = null;
          }
        }
        if (param0 != 0) {
          ClientContextException.getNoticeContentWidth(-12);
        }
    }

    static {
        int var0 = 0;
        field_d = new HighScoreNameEntry[255];
        for (var0 = 0; field_d.length > var0; var0++) {
          field_d[var0] = new HighScoreNameEntry();
        }
    }
}
