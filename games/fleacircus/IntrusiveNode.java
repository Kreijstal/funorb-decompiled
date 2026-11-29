/*
 * Decompiled by CFR-JS 0.4.0.
 */
class IntrusiveNode {
    static BitmapFont field_b;
    IntrusiveNode field_a;
    static String field_d;
    static AsyncUrlDownload field_g;
    long field_c;
    static int[][] field_e;
    static int field_f;
    IntrusiveNode field_h;

    final boolean isLinked(byte param0) {
        if (null == this.field_a) {
          return false;
        }
        if (param0 == -54) {
          return true;
        }
        IntrusiveNode.containsPointInRectangle(-118, -117, -87, false, -11, -87, -1);
        return true;
    }

    final static void exitFullscreenMode(boolean param0) {
        if (ResourceArchive.field_p == null) {
          return;
        }
        IntrusiveNode.detachCanvasInputListeners((byte) -97, ResourceArchive.field_p);
        ResourceArchive.field_p.exitFullscreen(ReflectionCheckRequest.field_q, 20401);
        ResourceArchive.field_p = null;
        if (OutlinedTextPainter.field_r != null) {
          OutlinedTextPainter.field_r.restoreWindowedSize(-115);
          AppletCanvasState.field_e.requestFocus();
          if (param0) {
            field_e = (int[][]) null;
            return;
          }
          return;
        }
        AppletCanvasState.field_e.requestFocus();
        if (!param0) {
          return;
        }
        field_e = (int[][]) null;
    }

    final void unlink(int param0) {
        if (this.field_a == null) {
          return;
        }
        if (param0 == -1) {
          this.field_a.field_h = this.field_h;
          this.field_h.field_a = this.field_a;
          this.field_h = null;
          this.field_a = null;
          return;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_e = (int[][]) null;
        field_g = null;
        field_d = null;
        if (param0 != 1) {
          field_b = (BitmapFont) null;
        }
    }

    final static RgbSprite[] buildSolidWidgetFrame(int param0, int param1, byte param2, int param3) {
        int var4 = 22 % ((-22 - param2) / 59);
        return WeightedCacheEntry.buildSolidNineSliceFrame(1, param0, 0, param3, param1);
    }

    final static void detachCanvasInputListeners(byte param0, java.awt.Canvas param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          AccountRegistrationPanel.detachKeyboardListeners((java.awt.Component) ((Object) param1), (byte) 83);
          StandardContentDialog.detachMouseListeners((java.awt.Component) ((Object) param1), 122);
          if (param0 >= -4) {
            field_f = 38;
          }
          if (StandardContentDialog.field_pb == null) {
            return;
          }
          StandardContentDialog.field_pb.detach((byte) 103, (java.awt.Component) ((Object) param1));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("lh.PC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static boolean isAcceptableAccountPassword(String param0, String param1, int param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AsciiTextSupport.containsNonAsciiAlphanumeric(true, param0)) {
            return false;
          }
          if (RankingRequest.hasUniformCharactersFromOffset(param0, 1)) {
            return false;
          }
          if (NanoFrameTimer.hasInvalidPasswordLength(false, param0)) {
            return false;
          }
          if (~param1.length() == param2) {
            return true;
          }
          if (LevelUnlockState.excludesTextAndItsReverse(param0, param1, 0)) {
            return false;
          }
          if (DisplayMode.containsTextOrReverseInNameWithoutUnderscores((byte) 98, param0, param1)) {
            return false;
          }
          if (!MusicPatchPcmStream.containsNameOrReverseWithoutUnderscores(param1, -1, param0)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_27_0 = var3;
          stackIn_27_1 = new StringBuilder().append("lh.UC(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean containsPointInRectangle(int param0, int param1, int param2, boolean param3, int param4, int param5, int param6) {
        if (!param3) {
          IntrusiveNode.containsPointInRectangle(-73, 30, -70, true, -43, 84, 103);
          if (param5 < param4) {
            return false;
          }
          if (param5 >= param4 + param2) {
            return false;
          }
          if (param6 < param0) {
            return false;
          }
          if (param6 < param1 + param0) {
            return true;
          }
          return false;
        }
        if (param5 < param4) {
          return false;
        }
        if (param5 >= param4 + param2) {
          return false;
        }
        if (param6 < param0) {
          return false;
        }
        if (param6 < param1 + param0) {
          return true;
        }
        return false;
    }

    static {
        field_e = new int[160][100];
        field_d = "Use this alternative as your account name";
    }
}
