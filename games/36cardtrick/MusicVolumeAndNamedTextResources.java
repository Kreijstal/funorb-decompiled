/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicVolumeAndNamedTextResources {
    static String field_a;

    final static byte[] getNamedTextResource(String param0, int param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -19073) {
            field_a = (String) null;
          }
          stackIn_3_0 = DialogAndTextResources.field_a.getFileByName((byte) 7, param0, "");
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("wf.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void setMusicVolume(int param0, int param1) {
        SoundPlaybackNode var2 = null;
        int var3 = 0;
        java.applet.Applet var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = Main.field_T;
        try {
          PlayerStatsRequest.field_i = param0;
          var2 = (SoundPlaybackNode) (TooltipStyle.field_s.beginForward((byte) 74));
          if (param1 >= -9) {
            var4 = (java.applet.Applet) null;
            MusicVolumeAndNamedTextResources.setAppletStartupMarker((byte) -32, (java.applet.Applet) null);
          }
          while (var2 != null) {
            if (var2.field_i.isLinked(-115)) {
              var2.field_h.setVolume(PlayerStatsRequest.field_i * var2.field_j / 80);
            } else {
              var2.unlink(103);
            }
            var2 = (SoundPlaybackNode) (TooltipStyle.field_s.nextForward((byte) -111));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var2_ref), "wf.A(" + param0 + ',' + param1 + ')');
        }
    }

    final static void setAppletStartupMarker(byte param0, java.applet.Applet param1) {
        String var2 = null;
        String var3 = null;
        long var4 = 0L;
        try {
          AchievementProgressRequest.field_m = true;
          var2 = "tuhstatbut";
          var3 = "rvnadlm";
          var4 = -1L;
          if (param0 > -81) {
            String var6 = (String) null;
            MusicVolumeAndNamedTextResources.getNamedTextResource((String) null, -37);
          }
          HighscoreRequest.writeExpiringAppletCookie(var4, 100, var2, var3, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "wf.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 3) {
          MusicVolumeAndNamedTextResources.createColoredNineSliceFrame(-101, -45, 29, 105, 103);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static RgbSprite[] createColoredNineSliceFrame(int param0, int param1, int param2, int param3, int param4) {
        if (param1 == 1) {
          return ClientExceptionFactory.buildNineSlicePanelSprites(param2, 1, param3, 1, 3, param4, 1, param0, (byte) -22);
        }
        MusicVolumeAndNamedTextResources.setMusicVolume(120, -107);
        return ClientExceptionFactory.buildNineSlicePanelSprites(param2, 1, param3, 1, 3, param4, 1, param0, (byte) -22);
    }

    static {
        field_a = "Change display name";
    }
}
