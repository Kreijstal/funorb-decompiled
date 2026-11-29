/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RetainedLoginText {
    static String field_a;
    static String field_b;

    final static String getRetainedLoginText(byte param0) {
        if (WeightedCacheEntry.field_v == MenuControl.field_f) {
          return PendingBinarySubmission.field_o;
        }
        if (!AwtRasterBuffer.field_c.isComplete(-117)) {
          return AwtRasterBuffer.field_c.getCheckedName(-16955);
        }
        int var1 = 76 % ((param0 + 86) / 33);
        if (MenuControl.field_f != StandardContentDialog.field_kb) {
          return OutlinedTextPainter.field_s;
        }
        return AwtRasterBuffer.field_c.getCheckedName(-16955);
    }

    final static boolean isAppletStartupMarked(int param0) {
        if (param0 != 10618) {
          RetainedLoginText.getRetainedLoginText((byte) -1);
          return LocalPlayerNameState.isAppletStartupMarkerSet(-120, BoundedRandomAccessFile.getApplet((byte) -77));
        }
        return LocalPlayerNameState.isAppletStartupMarkerSet(-120, BoundedRandomAccessFile.getApplet((byte) -77));
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -23740) {
          return;
        }
        field_a = null;
        field_b = null;
    }

    static {
        field_a = "<shad=808080>";
        field_b = "<%0>Barriers:<%1> Acts like a normal wall, but can be removed by triggering a blue switch.";
    }
}
