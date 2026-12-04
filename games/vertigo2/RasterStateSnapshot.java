/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterStateSnapshot extends IntrusiveNode {
    int field_u;
    int[] field_n;
    static ConnectionPhase field_w;
    int field_r;
    int field_o;
    int field_v;
    static String[] field_t;
    int field_x;
    static Archive field_y;
    static String field_p;
    int field_q;
    static int[] field_s;

    final static void layoutChatPanelWidgets(int param0, int param1, int param2, int param3, int param4, int param5) {
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7Lifetime1;
        var14 = Vertigo2.field_L ? 1 : 0;
        try {
          var6_int = param3 + (2 + (485 + (param1 + 8))) + 8;
          MultiplayerStatusMessages.field_f.setBoundsAndResetScroll(89, var6_int - 6, -6 + DialWidgetStyle.field_c.field_db, 3, 3);
          var7 = -5 + MultiplayerStatusMessages.field_f.field_db;
          DisplacementTextureFilter.field_C.setBoundsAndResetScroll(94, 485 + param1 + (2 + param3), param2, var7 - param2, 5);
          SharedPanelAndClientSettingsResources.field_d.setBoundsAndResetScroll(115, -param1 + DisplacementTextureFilter.field_C.field_Fb - TextureMaterialProperties.field_b.field_Fb, param2, 0, param1);
          var7 = var7 - (2 + param2);
          TextureMaterialProperties.field_b.setBoundsAndResetScroll(82, TextureMaterialProperties.field_b.field_Fb, param2, 0, param1 + SharedPanelAndClientSettingsResources.field_d.field_Fb);
          LabeledWidgetContainer.field_R.setScrollPaneBounds(5, 2, param3, var7 - 5, 5, param1 + 485 + (2 + param3), param0 ^ 3125);
          if (null != TextLineMetrics.field_a) {
            TextLineMetrics.field_a.setBounds(false, LabeledWidgetContainer.field_R.field_wb, LabeledWidgetContainer.field_R.field_N, LabeledWidgetContainer.field_R.field_db, LabeledWidgetContainer.field_R.field_Fb);
          }
          var8 = -param1 + (DialWidgetStyle.field_c.field_Fb - var6_int);
          var9 = var8 / 2;
          var10 = param4 + var9 + param1;
          var11 = 0;
          var12 = 0;
          if (param0 != 1) {
            field_s = (int[]) null;
          }
          while (var12 < 6) {
            if (var12 >= 5 ||
              DelayedIncomingPacket.field_q[var12] != null) {
              var13 = var11 * (DialWidgetStyle.field_c.field_db - 6 + 2) / (1 + ModalDialogHost.field_L) + 3;
              var11++;
              var7Lifetime1 = -var13 + (var11 * (DialWidgetStyle.field_c.field_db - 6 + 2) / (1 + ModalDialogHost.field_L) + 3) - 2;
              if (var12 >= 5) {
                GameOverlayResources.field_c.setBoundsAndResetScroll(param0 + 95, var8, var7Lifetime1, var13, var6_int);
              } else {
                DelayedIncomingPacket.field_q[var12].setBoundsAndResetScroll(112, var8, var7Lifetime1, var13, var6_int);
                ChatMenuActions.field_d[var12].setBoundsAndResetScroll(126, -param1 + var9, var7Lifetime1, 0, param1);
                VerticalGradientTextureFilter.field_C[var12].setBoundsAndResetScroll(78, param4, -param5 + var7Lifetime1 - param5, param5, var9);
                LabeledWidgetContainer.field_M[var12].setBoundsAndResetScroll(param0 ^ 91, -param1 + (var8 - var10), -param5 - param5 + var7Lifetime1, param5, var10);
              }
            }
            var12++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var6), "nn.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_s = null;
        field_t = null;
        if (param0 != 5) {
          return;
        }
        field_y = null;
        field_p = null;
        field_w = null;
    }

    final void captureRasterState(int param0, int param1, int param2, int param3, int[] param4, int param5, int param6, int param7) {
        try {
          this.field_u = param3;
          this.field_q = param0;
          this.field_r = param7;
          if (param5 != -550) {
            field_y = (Archive) null;
          }
          this.field_x = param2;
          this.field_v = param1;
          this.field_o = param6;
          this.field_n = param4;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "nn.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final static RasterBuffer createComponentRasterBuffer(int param0, java.awt.Component param1, boolean param2, int param3) {
        try {
          Class var4 = null;
          Throwable var4_ref = null;
          RuntimeException var4_ref2 = null;
          RasterBuffer var5 = null;
          ImageProducerRasterBuffer var5_ref = null;
          RasterBuffer stackIn_3_0 = null;
          ImageProducerRasterBuffer stackIn_5_0 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              if (!param2) {
                RasterStateSnapshot.clearStaticReferences(-77);
              }
              var4 = Class.forName("BufferedImageRasterBuffer");
              var5 = (RasterBuffer) (var4.newInstance());
              var5.initialize(param1, -3, param3, param0);
              stackIn_3_0 = var5;
              return stackIn_3_0;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4_ref = decompiledCaughtException;
              var5_ref = new ImageProducerRasterBuffer();
              ((RasterBuffer) ((Object) var5_ref)).initialize(param1, -3, param3, param0);
              stackIn_5_0 = var5_ref;
              return (RasterBuffer) ((Object) stackIn_5_0);
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var4_ref2;
            stackIn_8_1 = new StringBuilder().append("nn.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    RasterStateSnapshot() {
    }

    static {
        field_t = new String[]{"£3.20", "€4.25", "US$ 5.00", "Can$ 4.95", "Aus$ 6.50", "Krn 29.95", "", "Rp 160", "Rng 17.95", "NZ$ 7.95", "SG$ 6.95", "Krn 44.95", "R$ 7,00"};
        field_w = new ConnectionPhase();
        field_p = "Next";
        field_s = new int[]{60, 60, 60, 90, 90, 90, 90, 90, 90, 105, 105, 60, 90, 90, 90, 105, 105, 90, 105, 105, 90, 90, 90, 120, 90, 105, 105, 90, 90, 90, 105, 105, 90, 90, 90, 90, 105, 105, 105, 90};
    }
}
