/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatHelpPanel extends UiPanel {
    private UiPanel field_Hb;
    static UiPanel field_Ib;
    static float field_Nb;
    static Archive field_Kb;
    static int field_Lb;
    static int field_Ob;
    static String field_Mb;
    static String field_Jb;

    final boolean updateAndPollHelpDismissal(byte param0, boolean param1) {
        this.layoutWidgetInRaster(param0 ^ -51, true);
        if (param0 != -51) {
          field_Ob = 28;
          if (MouseClickAndLobbyFrameState.field_c == 0) {
            return this.field_Hb.field_tb != 0 ? true : false;
          }
          if (this.field_tb != 0) {
            return this.field_Hb.field_tb != 0 ? true : false;
          }
          return true;
        }
        if (MouseClickAndLobbyFrameState.field_c != 0) {
          if (this.field_tb == 0) {
            return true;
          }
          return this.field_Hb.field_tb != 0 ? true : false;
        }
        if (this.field_Hb.field_tb == 0) {
          return false;
        }
        return true;
    }

    public static void clearStaticReferences(byte param0) {
        field_Mb = null;
        field_Kb = null;
        field_Ib = null;
        field_Jb = null;
        int var1 = 87 / ((-67 - param0) / 34);
    }

    QuickChatHelpPanel(UiPanel param0, UiPanel param1, UiPanel param2, UiPanel param3, UiPanel param4, UiPanel param5) {
        int var12 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        UiPanel var8 = null;
        UiPanel var9 = null;
        int var10 = 0;
        int var11 = 0;
        UiPanel var13 = null;
        UiPanel var14 = null;
        int var15 = 0;
        UiPanel var17 = null;
        int var10Lifetime1;
        try {
          var17 = new UiPanel(0L, param1, ValidatedTextField.field_W.toUpperCase());
          var17.field_O = 1;
          this.field_Hb = new UiPanel(0L, param2);
          var8 = new UiPanel(0L, param3);
          var9 = new UiPanel(0L, param3, DropTargetWidgetContainer.field_N);
          var9.field_O = 1;
          var10 = 50;
          var11 = 0;
          for (var12 = 0; ModalDialogHost.field_M.length > var12; var12++) {
            var13 = new UiPanel(0L, param3, RectangleTexturePrimitive.field_k[var12]);
            var14 = new UiPanel(0L, param3, ModalDialogHost.field_M[var12]);
            var15 = param3.field_z.stringWidth(ModalDialogHost.field_M[var12]);
            var13.setBoundsAndResetScroll(115, 65, 15, var10, 20);
            if (var11 < var15) {
              var11 = var15;
            }
            var14.setBoundsAndResetScroll(85, 640, 15, var10, 90);
            var8.addChildWidget(var13, 121);
            var8.addChildWidget(var14, 125);
            var10 += 30;
          }
          var10 += 15;
          var17.setBoundsAndResetScroll(126, 90 + (var11 + 20), 24, 0, 0);
          this.setBoundsAndResetScroll(95, var17.field_Fb, var17.field_db + var10, 100, 100);
          this.field_Hb.setBoundsAndResetScroll(84, 15, 15, 5, var17.field_Fb - 20);
          var8.setBoundsAndResetScroll(87, this.field_Fb, this.field_db - var17.field_db, var17.field_db, 0);
          var9.setBoundsAndResetScroll(83, this.field_Fb, 15, 20, 0);
          var8.field_Bb = HighscoreSummaryRow.createGradientNineSliceFrame(var8.field_db, 3, 0, 2105376, 11579568, 8421504);
          var17.addChildWidget(this.field_Hb, 124);
          var8.addChildWidget(var9, 127);
          this.addChildWidget(var17, 121);
          this.addChildWidget(var8, 118);
          var10Lifetime1 = -(this.field_db >> 1) + 240;
          this.field_wb = -(this.field_Fb >> 1) + 320;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_10_0 = var7;
          stackIn_10_1 = new StringBuilder().append("np.<init>(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param4 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param5 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    static {
        field_Mb = "Concluded";
        field_Jb = "End Game";
        field_Ob = -1;
    }
}
