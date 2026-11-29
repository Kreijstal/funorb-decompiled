/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameScreenState {
    static int field_a;
    static ProgressDialog field_e;
    static String field_b;
    static String field_c;
    static int field_f;
    static int field_d;

    static long bitwiseOr(long param0, long param1) {
        return param0 | param1;
    }

    final static int measureSelectedFontTextWidth(boolean param0, int param1, String param2) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 10) {
            stackIn_2_0 = -116;
            return stackIn_2_0;
          }
          if (param0) {
            stackIn_7_0 = FullscreenNoticeType.field_b.stringWidth(param2);
            return stackIn_7_0;
          }
          stackIn_5_0 = CanvasInputAndProgressSupport.field_k.stringWidth(param2);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("ib.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    final static void openExternalUrl(boolean param0, String param1, java.applet.Applet param2, byte param3) {
        try {
          RuntimeException var4 = null;
          java.applet.Applet var5 = null;
          RuntimeException stackIn_12_0 = null;
          StringBuilder stackIn_12_1 = null;
          String stackIn_13_2 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          java.net.MalformedURLException var4_ref = null;
          try {
            if (PlatformTaskDispatcher.field_b.startsWith("win") &&
              IntrusiveNode.openHttpUrlOnWindows(false, param1)) {
              return;
            }
            try {
              param2.getAppletContext().showDocument(new java.net.URL(param1), "_blank");
            } catch (java.net.MalformedURLException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4_ref = (java.net.MalformedURLException) (Object) decompiledCaughtException;
              WeightedObjectCache.reportClientError((Throwable) null, 0, "MGR1: " + param1);
            }
            if (param3 == -25) {
              return;
            }
            var5 = (java.applet.Applet) null;
            GameScreenState.openExternalUrl(true, (String) null, (java.applet.Applet) null, (byte) 53);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_12_0 = var4;
            stackIn_12_1 = new StringBuilder().append("ib.B(").append(param0).append(',');
            if (param1 == null) {
              stackIn_13_2 = "null";
            } else {
              stackIn_13_2 = "{...}";
            }
            stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
            if (param2 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            throw LevelGrid.toClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static Sprite[] loadNamedSpriteFrames(int param0, String param1, Archive param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        String var6 = null;
        Sprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 10) {
            var6 = (String) null;
            GameScreenState.measureSelectedFontTextWidth(false, -91, (String) null);
          }
          var4_int = param2.getGroupIdByName(true, param1);
          var5 = param2.getFileIdByName(param3, var4_int, param0 - 11);
          stackIn_3_0 = StripedProgressWidget.loadRgbSpriteFramesById(false, var4_int, var5, param2);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("ib.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearUiSupportReferences(byte param0) {
        field_c = null;
        field_e = null;
        if (param0 == -78) {
          field_b = null;
          return;
        }
        String var2 = (String) null;
        GameScreenState.measureSelectedFontTextWidth(false, 109, (String) null);
        field_b = null;
    }

    static {
        field_b = "Player";
        field_c = "Retry";
        field_d = 50;
        field_f = 10;
    }
}
