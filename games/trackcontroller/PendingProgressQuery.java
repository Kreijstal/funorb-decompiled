/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingProgressQuery extends IntrusiveNode {
    boolean field_k;
    static int field_l;
    int[] field_m;
    int field_i;
    static String field_j;

    final static void pushRasterState(boolean param0) {
        SavedRasterState var1 = (SavedRasterState) (CachedArchiveSource.field_q.removeLast((byte) -123));
        if (!param0) {
          if (var1 == null) {
            var1 = new SavedRasterState();
          }
          var1.captureRasterState(SoftwareRasterizer.clipBottom, SoftwareRasterizer.stride, 11033, SoftwareRasterizer.pixels, SoftwareRasterizer.clipLeft, SoftwareRasterizer.clipRight, SoftwareRasterizer.field_k, SoftwareRasterizer.clipTop);
          RichTextLayout.field_j.addLast((byte) -97, var1);
          return;
        }
        PendingProgressQuery.clearStaticReferences(-35);
        if (var1 == null) {
          var1 = new SavedRasterState();
        }
        var1.captureRasterState(SoftwareRasterizer.clipBottom, SoftwareRasterizer.stride, 11033, SoftwareRasterizer.pixels, SoftwareRasterizer.clipLeft, SoftwareRasterizer.clipRight, SoftwareRasterizer.field_k, SoftwareRasterizer.clipTop);
        RichTextLayout.field_j.addLast((byte) -97, var1);
    }

    final static void writeAchievementQueryPacket(int param0, int param1) {
        BitPacketBuffer var2 = LevelView.field_C;
        var2.writeCipheredByte(param0, 7);
        var2.writeByte(1, (byte) -70);
        var2.writeByte(2, (byte) -65);
        if (param1 < -85) {
          return;
        }
        field_j = (String) null;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 23985) {
          return;
        }
        field_j = null;
    }

    final static void openAccountLoginPanel(boolean param0, int param1, boolean param2) {
        String var4 = (String) null;
        ClientAudioAndAccountSetup.openAccountForm((String) null, param0, param2, 0);
        int var3 = 88 % ((-51 - param1) / 44);
    }

    PendingProgressQuery() {
    }

    static {
        field_l = -1;
        field_j = "Connection timed out. Please try using a different server.";
    }
}
