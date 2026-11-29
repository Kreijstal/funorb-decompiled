/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ActionButtonRenderer extends DefaultTextWidgetRenderer {
    private int field_o;
    static int field_u;
    private Sprite[] field_q;
    private int field_t;
    static int field_r;
    private int field_s;
    static int field_p;

    final static Sprite[] createCenterFillSpriteSet(int param0, int param1) {
        Sprite[] var3 = new Sprite[9];
        Sprite[] var2 = var3;
        if (param0 > 59) {
          var3[4] = DiskCacheWorker.createSolidSquareSprite(param1, 64, (byte) -51);
          return var2;
        }
        ActionButtonRenderer.setRequestedDialogAction(126);
        var3[4] = DiskCacheWorker.createSolidSquareSprite(param1, 64, (byte) -51);
        return var2;
    }

    final static void setRequestedDialogAction(int param0) {
        ReflectionCheckRequest.setPendingDialogAction(114, param0);
    }

    final static void packFaceBuckets(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = Transmogrify.field_A ? 1 : 0;
        try {
          var1_int = ArchiveAndClientRequestSupport.field_b[0];
          if (param0 != 1702) {
            field_u = 119;
          }
          for (var2 = 1; ArchiveAndClientRequestSupport.field_b.length > var2; var2++) {
            var3 = ArchiveAndClientRequestSupport.field_b[var2];
            ArrayBlockSupport.copyIntRange(ClientAppletAndStartupResources.field_b, var2 << 4, ClientAppletAndStartupResources.field_b, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "qa.D(" + param0 + ')');
        }
    }

    private ActionButtonRenderer(int param0, int param1, int param2) {
        this.field_t = param1;
        this.field_i = ArchiveRequest.field_q;
        this.field_q = CountdownAndDialogAssets.field_b;
        this.field_s = param0;
        this.field_o = param2;
    }

    public ActionButtonRenderer() {
        this(2188450, 2591221, 9543);
    }

    public final void paintWidget(int param0, int param1, boolean param2, byte param3, UiWidget param4) {
        int stackIn_6_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_16_0 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        try {
          var6_int = -26 % ((51 - param3) / 47);
          if (!param4.field_g) {
            stackIn_6_0 = (param4.isFocused((byte) 45)) ? 1 : 0;
          } else {
            stackIn_6_0 = 1;
          }
          var7 = stackIn_6_0;
          if (param4 instanceof InteractiveWidget) {
            param2 = param2 & ((InteractiveWidget) (param4)).field_t;
          }
          if (!param2) {
            stackIn_13_0 = this.field_o;
          } else {
            if (var7 != 0) {
              stackIn_13_0 = this.field_t;
            } else {
              stackIn_13_0 = this.field_s;
            }
          }
          var8 = stackIn_13_0;
          GrowableIntArray.drawTintedHorizontalSpriteStrip(this.field_q, var8, (param4.field_h - this.field_q[0].field_s >> 1) + (param1 + param4.field_n), param4.field_l, (byte) 15, param4.field_p + param0);
          stackIn_16_0 = (!param2) ? 7105644 : 16777215;
          var9 = stackIn_16_0;
          this.field_i.drawParagraph(param4.field_k, param0 + param4.field_p, param4.field_n + (param1 - 2), param4.field_l, param4.field_h, var9, -1, 1, 1, this.field_i.field_y);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_20_0 = var6;
          stackIn_20_1 = new StringBuilder().append("qa.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    static {
        field_p = 64;
    }
}
