/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupMusicState {
    static TrackerMusicPlayer[] field_a;
    static long field_b;

    public static void clearStaticReferences(int param0) {
        if (param0 <= 75) {
          StartupMusicState.hasStartupDelayElapsed((byte) -52);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void showLoadingProgressWithNoticeType(int param0) {
        FaceNormal.showLoadingProgressDialog((byte) 112);
        PendingLeaderboardAcknowledgement.setPendingAccountDialogAction(param0, 31888);
    }

    final static boolean hasStartupDelayElapsed(byte param0) {
        if (param0 <= -73) {
          return MarkerSliderWidget.field_F > 250 ? true : false;
        }
        StartupMusicState.clearStaticReferences(-42);
        return MarkerSliderWidget.field_F > 250 ? true : false;
    }

    final static boolean isRepeatedCharacterString(byte param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Main.field_T;
        try {
          var2_int = param1.charAt(0);
          if (param0 != -33) {
            return false;
          }
          for (var3 = 1; param1.length() > var3; var3++) {
            if (var2_int != param1.charAt(var3)) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("lc.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static void configurePopupMenuFrameStyles(int param0, int param1, NineSliceFrame param2, int param3, NineSliceFrame param4, int param5) {
        FaceNormal.field_i = param5;
        SocketArchiveNetworkClient.field_o = param3;
        if (param1 != 4) {
          return;
        }
        try {
          OverlayFrameResources.field_b = param0;
          SpriteGeometry.field_m = param2;
          RankingAndAccountDialogSupport.field_b = param4;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "lc.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    static {
        field_a = new TrackerMusicPlayer[3];
    }
}
