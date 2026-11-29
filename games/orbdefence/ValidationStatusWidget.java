/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    private FieldValidator field_T;
    static String field_Y;
    private String field_R;
    static IntrusiveDeque field_X;
    private int field_Q;
    private RgbSprite field_W;
    static IndexedSprite[] field_P;
    static int[] field_U;
    static char[] field_V;
    static int field_S;

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, DefenceTileMap.getDefaultTextWidgetRenderer(false));
        try {
          this.field_R = param1;
          this.field_T = param0;
          this.setBounds(param2, param3, param5, (byte) -90, param4);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "kk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -81) {
            return false;
          }
          this.field_Q = 3;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("kk.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static int recordArchiveConnectionFailure(int param0, int param1) {
        int var3 = OrbDefence.field_D ? 1 : 0;
        HuffmanDecoder.field_a = null;
        DraggableWidgetContainer.field_A = null;
        MidiNoteMask.field_j = 0;
        if (param0 != -30179) {
          return 72;
        }
        int var2 = DequeWidgetContainer.field_z;
        DequeWidgetContainer.field_z = TrackedSoundEffect.field_k;
        TrackedSoundEffect.field_k = var2;
        AchievementNotification.field_h.field_b = AchievementNotification.field_h.field_b + 1;
        if (param1 == 51) {
          AchievementNotification.field_h.field_n = 2;
        } else {
          if (param1 == 50) {
            AchievementNotification.field_h.field_n = 5;
          } else {
            AchievementNotification.field_h.field_n = 1;
          }
        }
        if (2 <= AchievementNotification.field_h.field_b &&
          param1 == 51) {
          return 2;
        }
        if (AchievementNotification.field_h.field_b >= 2 &&
          param1 == 50) {
          return 5;
        }
        if (4 <= AchievementNotification.field_h.field_b) {
          return 1;
        }
        return -1;
    }

    public static void discardDeclaredStaticReferences(int param0) {
        field_Y = null;
        field_U = null;
        field_X = null;
        if (param0 <= 71) {
          return;
        }
        field_P = null;
        field_V = null;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        String var5;
        LoginDialogSupport var6;
        TextWidgetRenderer var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        RgbSprite var14;
        RgbSprite var15;
        RgbSprite var16;
        LoginDialogSupport var6Lifetime1;
        regionExit1: {
          regionExit2: {
            var13 = OrbDefence.field_D ? 1 : 0;
            var6 = this.field_T.getValidationStatus(-7847);
            if (MenuSelectionInput.field_a != var6 &&
              var6 != AsyncUrlDownload.field_b) {
              var5 = this.field_T.getValidationMessage(param2 ^ 1048451);
              if (var5 == null) {
                var5 = this.field_R;
                break regionExit2;
              }
              if (!(var5.equals(this.field_l))) {
                this.field_l = var5;
                this.rebuildHotspotBounds((byte) -127);
              }
              break regionExit1;
            }
            var5 = ArchiveSourceManager.field_g;
          }
          if (!var5.equals(this.field_l)) {
            this.field_l = var5;
            this.rebuildHotspotBounds((byte) -127);
          }
        }
        super.drawWidget(param0, param1, param2 ^ 0, param3);
        if (param2 != 1048575) {
          this.field_R = (String) null;
        }
        var6Lifetime1 = this.field_T.getValidationStatus(-7847);
        var8 = (TextWidgetRenderer) ((Object) this.field_j);
        var9 = param3 + this.field_s;
        var10 = var8.getTextOriginY((UiWidget) (this), 9534, param0) + (var8.getTextLayout((UiWidget) (this), true).getLayoutHeight(122) >> 1);
        if (var6Lifetime1 != MenuSelectionInput.field_a &&
          AsyncUrlDownload.field_b != var6Lifetime1) {
          if (RasterStateSnapshot.field_h == var6Lifetime1) {
            var14 = StartupMesh.field_C[2];
            var14.drawAdditive(var9, var10 - (var14.field_k >> 1), 256);
          } else if (var6Lifetime1 == GameMenuState.field_bb) {
            var15 = StartupMesh.field_C[1];
            var15.drawAdditive(var9, -(var15.field_k >> 1) + var10, 256);
          }
        } else {
          var16 = StartupMesh.field_C[0];
          var11 = var16.field_s << 1;
          var12 = var16.field_t << 1;
          if (null != this.field_W &&
            var11 <= this.field_W.field_o &&
            this.field_W.field_k >= var12) {
            CanvasRenderingSupport.bindSpriteRasterBuffer(-123, this.field_W);
            SoftwareRasterizer.clearRaster();
          } else {
            this.field_W = new RgbSprite(var11, var12);
            CanvasRenderingSupport.bindSpriteRasterBuffer(param2 - 1048697, this.field_W);
          }
          var16.drawRotatedAboutBilinear(112, 144, var16.field_s << 4, var16.field_t << 4, -this.field_Q << 10, 4096);
          ValidatedTextField.popRasterState((byte) -105);
          this.field_W.drawAdditive(-(var16.field_s >> 1) + var9, -var16.field_t + var10, 256);
        }
    }

    final static RgbSprite[] buildBeveledNineSliceFrame(int param0, int param1, int param2, int param3, byte param4, int param5, int param6, int param7, int param8) {
        int var14 = 0;
        int var9;
        RgbSprite[] var10;
        RgbSprite[] var11_ref_hj__;
        int var11;
        int var12;
        RgbSprite var13;
        int var15;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        int var12Lifetime4;
        var15 = OrbDefence.field_D ? 1 : 0;
        var9 = param3 + (param1 + param6);
        var10 = new RgbSprite[]{new RgbSprite(var9, var9), new RgbSprite(param0, var9), new RgbSprite(var9, var9), new RgbSprite(var9, param0), new RgbSprite(64, 64), new RgbSprite(var9, param0), new RgbSprite(var9, var9), new RgbSprite(param0, var9), new RgbSprite(var9, var9)};
        var11_ref_hj__ = var10;
        for (var12 = 0; var12 < var11_ref_hj__.length; var12++) {
          var13 = var11_ref_hj__[var12];
          for (var14 = 0; var13.field_v.length > var14; var14++) {
            var13.field_v[var14] = param5;
          }
        }
        var11 = 0;
        if (param4 < 28) {
          ValidationStatusWidget.recordArchiveConnectionFailure(-33, 100);
        }
        while (param1 > var11) {
          for (var12Lifetime1 = 0; var9 > var12Lifetime1; var12Lifetime1++) {
            var10[6].field_v[var9 * (-var11 + (var9 - 1)) + var12Lifetime1] = param7;
            var10[8].field_v[var9 * (-1 + (var9 - var11)) + var12Lifetime1] = param7;
            var10[2].field_v[-var11 + (-1 + var9) + var12Lifetime1 * var9] = param7;
            var10[8].field_v[var12Lifetime1 * var9 - var11 - 1 + var9] = param7;
          }
          var11++;
        }
        for (var11Lifetime1 = 0; var11Lifetime1 < param1; var11Lifetime1++) {
          for (var12Lifetime2 = 0; var9 > var12Lifetime2; var12Lifetime2++) {
            var10[0].field_v[var12Lifetime2 + var11Lifetime1 * var9] = param2;
            var10[0].field_v[var12Lifetime2 * var9 + var11Lifetime1] = param2;
            if (var9 - var11Lifetime1 > var12Lifetime2) {
              var10[2].field_v[var11Lifetime1 * var9 + var12Lifetime2] = param2;
              var10[6].field_v[var11Lifetime1 + var9 * var12Lifetime2] = param2;
            }
          }
        }
        for (var11Lifetime2 = 0; param0 > var11Lifetime2; var11Lifetime2++) {
          for (var12Lifetime3 = 0; param1 > var12Lifetime3; var12Lifetime3++) {
            var10[7].field_v[param0 * (-1 + (var9 - var12Lifetime3)) + var11Lifetime2] = param7;
            var10[5].field_v[var9 - (1 - (-var12Lifetime3 + var11Lifetime2 * var9))] = param7;
            var10[1].field_v[var11Lifetime2 + var12Lifetime3 * param0] = param2;
            var10[3].field_v[var9 * var11Lifetime2 + var12Lifetime3] = param2;
          }
        }
        for (var11Lifetime3 = 0; var11Lifetime3 < param0 >> 1; var11Lifetime3++) {
          for (var12Lifetime4 = 0; var12Lifetime4 < param3; var12Lifetime4++) {
            var10[1].field_v[param0 * (-1 + var9 - var12Lifetime4) + var11Lifetime3] = param8;
            var10[3].field_v[var11Lifetime3 * var9 + (-var12Lifetime4 - 1) + var9] = param8;
            var10[7].field_v[var11Lifetime3 + var12Lifetime4 * param0] = param8;
            var10[5].field_v[var9 * var11Lifetime3 + var12Lifetime4] = param8;
          }
        }
        return var10;
    }

    final static boolean isAcceptablePassword(String param0, String param1, int param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ProxySocketConnector.containsNonAsciiAlphanumeric(-20767, param1)) {
            return false;
          }
          if (WorldParticle.hasUniformCharacters(param1, (byte) -44)) {
            return false;
          }
          if (DropTargetWidgetContainer.hasInvalidPasswordLength(param1, (byte) 51)) {
            return false;
          }
          if (param2 == ~param0.length()) {
            return true;
          }
          if (RememberedLoginMethod.excludesTextAndItsReverse(param1, (byte) 117, param0)) {
            return false;
          }
          if (RasterStateSnapshot.containsTextOrReverseIgnoringUnderscores(false, param0, param1)) {
            return false;
          }
          if (!StagedArchiveLoader.containsNameOrReverseWithoutUnderscores(117, param1, param0)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_28_0 = var3;
          stackIn_28_1 = new StringBuilder().append("kk.O(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(')').toString());
        }
    }

    final String getTooltipText(int param0) {
        if (param0 == -8235) {
          return null;
        }
        return (String) null;
    }

    final void updatePointer(byte param0, UiWidget param1, int param2, int param3) {
        try {
          this.field_Q = this.field_Q + 1;
          super.updatePointer(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "kk.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_X = new IntrusiveDeque();
        field_V = new char[]{(char)32, (char)160, (char)95, (char)45, (char)224, (char)225, (char)226, (char)228, (char)227, (char)192, (char)193, (char)194, (char)196, (char)195, (char)232, (char)233, (char)234, (char)235, (char)200, (char)201, (char)202, (char)203, (char)237, (char)238, (char)239, (char)205, (char)206, (char)207, (char)242, (char)243, (char)244, (char)246, (char)245, (char)210, (char)211, (char)212, (char)214, (char)213, (char)249, (char)250, (char)251, (char)252, (char)217, (char)218, (char)219, (char)220, (char)231, (char)199, (char)255, (char)376, (char)241, (char)209, (char)223};
    }
}
