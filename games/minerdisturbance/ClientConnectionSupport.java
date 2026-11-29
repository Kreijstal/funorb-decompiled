/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientConnectionSupport {
    static long[] field_f;
    static String field_c;
    static RawPcmStream[] field_b;
    static int field_d;
    static String field_e;
    static boolean field_a;

    final static void closeGameConnection(int param0) {
        if (null != AwtRasterBuffer.field_i) {
          AwtRasterBuffer.field_i.close(127);
          AwtRasterBuffer.field_i = null;
          if (param0 >= -23) {
            ClientConnectionSupport.pollArchiveNetwork((byte) -22);
            return;
          }
          return;
        }
        if (param0 < -23) {
          return;
        }
        ClientConnectionSupport.pollArchiveNetwork((byte) -22);
    }

    final static int pollArchiveNetwork(byte param0) {
        if (param0 >= -28) {
          field_d = 17;
          ValidatedTextField.field_U.pollArchiveSources(0);
          if (!CenterCameraOnMinerAction.field_c.pollNetwork((byte) -53)) {
            return DelimitedTextRecord.pollArchiveConnection(true);
          }
          return 0;
        }
        ValidatedTextField.field_U.pollArchiveSources(0);
        if (!CenterCameraOnMinerAction.field_c.pollNetwork((byte) -53)) {
          return DelimitedTextRecord.pollArchiveConnection(true);
        }
        return 0;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_c = null;
        field_f = null;
        field_e = null;
        if (param0 >= -126) {
          field_f = (long[]) null;
        }
    }

    final static void sortRankingRows(int param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = MinerDisturbance.field_ab;
        try {
          SingleChildWidgetContainer.sortRankingRowRange(0, AccountRequestState.field_g, MineAchievementDescriptions.field_c, -125, true, AccountStatusText.field_e, param0);
          if (param1 != -14391) {
            ClientConnectionSupport.closeGameConnection(-79);
          }
          for (var2_int = 0; MineAchievementDescriptions.field_c > var2_int; var2_int++) {
            BoundedRandomAccessFile.field_a[param0 + var2_int] = var2_int;
          }
          SingleChildWidgetContainer.sortRankingRowRange(param0, PlaceBonesEditorTool.field_c, param0 + MineAchievementDescriptions.field_c, -2, false, SecondaryNodeDequeIterator.field_d, param0 + param0);
          if (MineAchievementDescriptions.field_c <= param0) {
            return;
          }
          MineAchievementDescriptions.field_c = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "si.A(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_c = "Play the game without logging in just yet";
        field_b = new RawPcmStream[5];
        field_e = "Please log in";
        field_a = false;
        field_f = new long[32];
    }
}
