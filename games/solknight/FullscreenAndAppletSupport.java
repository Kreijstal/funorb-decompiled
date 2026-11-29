/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenAndAppletSupport {
    final static int getMouseIdleTicks(int param0) {
        if (param0 >= -102) {
          Archive var2 = (Archive) null;
          FullscreenAndAppletSupport.loadRgbOrArgbSpriteFramesById(92, -99, 46, (Archive) null);
          return BitCountAndViewportState.field_e;
        }
        return BitCountAndViewportState.field_e;
    }

    final static void checkAppletUsernameParameter(java.applet.Applet param0, int param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        java.applet.Applet var3 = null;
        CharSequence var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            var3 = (java.applet.Applet) null;
            FullscreenAndAppletSupport.checkAppletUsernameParameter((java.applet.Applet) null, -89);
          }
          var2 = param0.getParameter("username");
          if (var2 != null) {
            var4 = (CharSequence) ((Object) var2);
            if (HighscoreMenuResources.encodeBase37AccountName(var4, (byte) 44) != 0L) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_8_0 = var2_ref;
          stackIn_8_1 = new StringBuilder().append("de.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void exitFullscreenAndDisposeFrame(PlatformTaskDispatcher param0, java.awt.Frame param1, byte param2) {
        PlatformTask var3 = null;
        int var4 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var4 = SolKnight.field_L ? 1 : 0;
        try {
          while (true) {
            var3 = param0.requestFullscreenExit(39, param1);
            while (var3.status == 0) {
              ModalDialogHost.sleepMillis((byte) 89, 10L);
            }
            if (var3.status != 1) {
              ModalDialogHost.sleepMillis((byte) 30, 100L);
              continue;
            }
            break;
          }
          if (param2 < 117) {
            return;
          }
          param1.setVisible(false);
          param1.dispose();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("de.C(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    final static Sprite[] loadRgbOrArgbSpriteFramesById(int param0, int param1, int param2, Archive param3) {
        RuntimeException var4 = null;
        Object stackIn_2_0 = null;
        Sprite[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!SoundLoadingAndRankingState.decodeSpriteSheetFromArchive(param2 + 17097, param1, param0, param3)) {
            stackIn_2_0 = null;
            return (Sprite[]) (stackIn_2_0);
          }
          if (param2 != -17042) {
            FullscreenAndAppletSupport.getMouseIdleTicks(9);
          }
          stackIn_6_0 = AlternateUsernameLoginCredentials.createDecodedRgbOrArgbSprites(param2 ^ -17007);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("de.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    static {
    }
}
