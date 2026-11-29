/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LabeledWidgetContainer extends SingleChildWidgetContainer {
    private int field_C;
    private String field_G;
    static int field_H;
    private boolean field_A;
    static int field_E;
    private int field_I;
    private int field_B;
    private BitmapFont field_F;
    static int field_D;

    final static void saveCurrentRasterState(boolean param0) {
        SavedRasterState var1 = null;
        if (!param0) {
          var1 = (SavedRasterState) (IndexedSpriteSheetDecoder.field_b.removeLast((byte) -111));
          if (var1 == null) {
            var1 = new SavedRasterState();
          }
          var1.captureRasterState(543992579, SoftwareRasterizer.field_f, SoftwareRasterizer.field_b, SoftwareRasterizer.field_e, SoftwareRasterizer.field_a, SoftwareRasterizer.field_c, SoftwareRasterizer.field_i, SoftwareRasterizer.field_l);
          HuffmanTextDecoder.field_g.addLast(-105, var1);
          return;
        }
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        int var5 = param3 + this.field_w;
        int var6 = param2 + this.field_k;
        super.drawWidget(param0, param1, param2, param3);
        if (param0 != 0) {
          return;
        }
        int var7 = this.field_A ? -(this.field_C * 2) + this.field_p - this.field_I : 0;
        this.field_F.drawParagraph(this.field_G, var5 + var7 + this.field_C, this.field_C + var6, -this.field_C + this.field_I, this.field_t - this.field_C * 2, this.field_B, -1, !this.field_A ? 2 : 0, 1, this.field_F.field_N);
    }

    final static void writeProgressQueryPacket(int param0, PendingProgressQuery param1, boolean param2) {
        CipheredBitPacketBuffer var3 = null;
        try {
          var3 = StandardContentDialog.field_fb;
          var3.writeCipheredByte(param0, 950);
          var3.writeByte(param2, 2);
          var3.writeByte(param2, 0);
          var3.writeByte(false, param1.field_p);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "kg.I(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final String getTooltipText(int param0) {
        int var2 = this.field_y.field_q ? 1 : 0;
        this.field_y.field_q = this.field_q;
        String var3 = this.field_y.getTooltipText(param0);
        this.field_y.field_q = var2 != 0 ? true : false;
        return var3;
    }

    final static boolean isAccountUpdatesOptInSelected(boolean param0) {
        if (param0) {
          return true;
        }
        return GameEntity.field_o;
    }

    LabeledWidgetContainer(int param0, int param1, int param2, int param3, UiWidget param4, boolean param5, int param6, int param7, BitmapFont param8, int param9, String param10) {
        super(param0, param1, param2, param3, (WidgetRenderer) null, (WidgetEventListener) null);
        boolean stackIn_4_1 = false;
        int stackIn_10_0 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var12_int = 0;
        RuntimeException var12 = null;
        int var13 = 0;
        int var14 = 0;
        try {
          this.field_C = param7;
          this.field_F = param8;
          this.field_G = param10;
          stackIn_4_1 = (param5);
          this.field_A = stackIn_4_1;
          this.field_B = param9;
          this.field_I = param6;
          this.field_y = param4;
          var12_int = -this.field_C + this.field_I;
          var13 = this.field_F.textHeight(param10, var12_int, this.field_F.field_N) + this.field_C * 2;
          if (var13 > param3) {
            this.setBounds(param2, param0, param1, var13, 23987);
          } else {
            var13 = param3;
          }
          if (!this.field_A) {
            stackIn_10_0 = this.field_I + 2 * this.field_C;
          } else {
            stackIn_10_0 = 0;
          }
          var14 = stackIn_10_0;
          this.field_y.setBounds(param2 - this.field_I - this.field_C * 3, var14, (-param3 + var13 >> 1) + this.field_C, param3 - this.field_C * 2, 23987);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12 = decompiledCaughtException;
          stackIn_14_0 = var12;
          stackIn_14_1 = new StringBuilder().append("kg.<init>(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    static {
    }
}
