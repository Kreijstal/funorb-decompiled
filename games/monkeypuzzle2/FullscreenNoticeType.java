/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static String[] field_b;
    static int field_c;
    static String field_a;
    static String field_d;

    final static boolean refreshConnectionLostTimeout(byte param0) {
        SecondaryNodeDequeIterator.field_a = true;
        ProgressMessageDialog.field_ab = 15000L + ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
        if (param0 > 75) {
          return ProgressMarkerRequest.field_g == 11 ? true : false;
        }
        FullscreenNoticeType.refreshConnectionLostTimeout((byte) 72);
        return ProgressMarkerRequest.field_g == 11 ? true : false;
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_b = null;
        if (param0 != 0) {
          return;
        }
        field_a = null;
    }

    final static void showLoadingProgressDialog(String param0, boolean param1, float param2, int param3) {
        if (param3 != -9089) {
          return;
        }
        try {
          if (null == PendingGameProgressWrite.field_f) {
            PendingGameProgressWrite.field_f = new ProgressDialog(VineParticle.field_j, TextAccountCredentials.field_i);
            VineParticle.field_j.showDialog((byte) -74, PendingGameProgressWrite.field_f);
          }
          PendingGameProgressWrite.field_f.setProgress(param1, param0, 4210752, param2);
          SoftwareRasterizer.clearRaster();
          ClientNoticeAndLevelHeaderSupport.drawAllDialogLayers(1, true);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "kg.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = new String[]{"Showing by rating", "Showing by win percentage"};
        field_a = "Open in popup window";
    }
}
