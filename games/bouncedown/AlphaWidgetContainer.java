/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlphaWidgetContainer extends SingleChildWidgetContainer {
    static int[] field_A;
    static String field_B;
    static String field_D;
    static BufferedRandomAccessFile field_C;
    int field_E;

    final static int sineFixedPoint(int param0, boolean param1) {
        int stackIn_5_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_19_0 = 0;
        if (param1) {
          param0 = param0 & 8191;
          if (param0 < 4096) {
            if (2048 > param0) {
              stackIn_19_0 = DequeWidgetContainer.field_x[param0];
            } else {
              stackIn_19_0 = DequeWidgetContainer.field_x[-param0 + 4096];
            }
            return stackIn_19_0;
          }
          if (param0 < 6144) {
            stackIn_15_0 = -DequeWidgetContainer.field_x[-4096 + param0];
          } else {
            stackIn_15_0 = -DequeWidgetContainer.field_x[8192 - param0];
          }
          return stackIn_15_0;
        }
        field_B = (String) null;
        param0 = param0 & 8191;
        if (param0 < 4096) {
          if (2048 > param0) {
            stackIn_9_0 = DequeWidgetContainer.field_x[param0];
          } else {
            stackIn_9_0 = DequeWidgetContainer.field_x[-param0 + 4096];
          }
          return stackIn_9_0;
        }
        if (param0 < 6144) {
          stackIn_5_0 = -DequeWidgetContainer.field_x[-4096 + param0];
        } else {
          stackIn_5_0 = -DequeWidgetContainer.field_x[8192 - param0];
        }
        return stackIn_5_0;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        RgbSprite var6 = null;
        if (0 != param0) {
          return;
        }
        if (this.field_x == null) {
          return;
        }
        if (this.field_E == 0) {
          return;
        }
        if (param2 <= 33) {
          return;
        }
        if (this.field_E != 256) {
          var6 = new RgbSprite(this.field_x.field_k, this.field_x.field_m);
          QuickChatPhraseCache.setSpriteRasterTarget(var6, 1);
          this.field_x.drawWidget(param0, 0, 59, 0);
          LoginNameValue.restoreRasterTarget(-121);
          var6.drawWithOpacity(this.field_r + param3, param1 + this.field_i, this.field_E);
          return;
        }
        this.field_x.drawWidget(param0, param1 + this.field_i, 87, this.field_r + param3);
    }

    public static void clearStaticReferences(int param0) {
        field_A = null;
        field_B = null;
        if (param0 == -32572) {
          field_C = null;
          field_D = null;
          return;
        }
        field_B = (String) null;
        field_C = null;
        field_D = null;
    }

    final static void clearMeshFaceBucketCounts(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = Bounce.field_N;
        try {
          var5 = SocialListPriority.field_c;
          var1 = var5;
          var2 = param0;
          var3 = var5.length;
          while (var2 < var3) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1_ref), "jg.A(" + param0 + ')');
        }
    }

    AlphaWidgetContainer(UiWidget param0) {
        super(param0.field_r, param0.field_i, param0.field_k, param0.field_m, (WidgetRenderer) null, (WidgetEventListener) null);
        try {
          param0.setBounds(this.field_m, 80, this.field_k, 0, 0);
          this.field_x = param0;
          this.field_E = 256;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "jg.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public AlphaWidgetContainer() {
        super(0, 0, 0, 0, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_E = 256;
    }

    static {
        field_A = new int[]{1, 2, 5, 1, 1, 2, 2, 2, 5, 10};
    }
}
