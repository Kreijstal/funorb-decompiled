/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountActionButtonRenderer extends DefaultTextWidgetRenderer {
    private int field_t;
    private int field_w;
    private int field_s;
    private static long[] field_u;
    private RgbSprite[] field_x;
    static boolean[] field_v;

    public static void clearStaticReferences(int param0) {
        field_u = null;
        if (param0 < 99) {
          return;
        }
        field_v = null;
    }

    final static void showNamedAccountProgressDialog(int param0, String param1) {
        try {
          StripedProgressWidget.setOptionalLoginText((byte) -122, param1);
          MusicPatchNode.showAccountProgressDialog(-1845, GuestPlayConfirmationForm.field_T, false);
          if (param0 >= -120) {
            field_u = (long[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "sf.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawAchievementToast(int param0) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var2 = 0;
        AchievementNotification var6 = (AchievementNotification) (IndexedSpriteState.field_l.beginBackward(-18110));
        AchievementNotification var1 = var6;
        if (param0 != 16777215) {
          return;
        }
        if (var1 == null) {
        } else {
          var3 = InteractiveWidget.field_K;
          if (var3 >= 115) {
            var2 = -var3 + 230;
          } else {
            var2 = var3;
          }
          var2 -= 32;
          var2 = var2 > 8 ? 8 : var2;
          var4 = WeightedLruCache.field_j.stringWidth(CachedArchiveSource.field_m[var6.field_k]);
          SoftwareRasterizer.resetClip();
          var5 = 40;
          SoftwareRasterizer.fillRoundedRectangleAlpha(4, var2 - 4, 8 + var4 + 56, var5, 8, 1, 128);
          SoftwareRasterizer.drawRoundedRectangleOutline(4, -4 + var2, 8 + (56 + var4), var5, 8, 16777215);
          ContactRosterAndTextSupport.field_c[var6.field_k].drawQuarterSizeAveraged(12, var2);
          WeightedLruCache.field_j.drawString(CachedArchiveSource.field_m[var6.field_k], 56, WeightedLruCache.field_j.field_H / 2 + (var2 + 16), 16777215, 0);
        }
    }

    public final void paintWidget(byte param0, int param1, int param2, boolean param3, UiWidget param4) {
        int stackIn_8_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_19_0 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        try {
          if (param0 < 58) {
            AccountActionButtonRenderer.clearStaticReferences(95);
          }
          if (!param4.field_w) {
            stackIn_8_0 = (param4.isFocused((byte) -67)) ? 1 : 0;
          } else {
            stackIn_8_0 = 1;
          }
          var6_int = stackIn_8_0;
          if (param4 instanceof InteractiveWidget) {
            param3 = param3 & ((InteractiveWidget) (param4)).field_H;
          }
          if (!param3) {
            stackIn_16_0 = this.field_w;
          } else {
            if (var6_int != 0) {
              stackIn_16_0 = this.field_t;
            } else {
              stackIn_16_0 = this.field_s;
            }
          }
          var7 = stackIn_16_0;
          ArchiveRequest.drawTiledHorizontalSpriteStrip(var7, param4.field_y, param1 + param4.field_u, (param4.field_C - this.field_x[0].field_u >> 1) + param4.field_r + param2, -104, this.field_x);
          stackIn_19_0 = (param3) ? 16777215 : 7105644;
          var8 = stackIn_19_0;
          this.field_e.drawParagraph(param4.field_v, param1 + param4.field_u, param2 - (-param4.field_r + 2), param4.field_y, param4.field_C, var8, -1, 1, 1, this.field_e.field_C);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_23_0 = var6;
          stackIn_23_1 = new StringBuilder().append("sf.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    public AccountActionButtonRenderer() {
        this(2188450, 2591221, 9543);
    }

    private AccountActionButtonRenderer(int param0, int param1, int param2) {
        this.field_x = ContentTransitionDialog.field_db;
        this.field_t = param1;
        this.field_e = GameConnectionStage.field_a;
        this.field_w = param2;
        this.field_s = param0;
    }

    static {
        int var2 = 0;
        int var3 = 0;
        long var0;
        field_u = new long[256];
        for (var2 = 0; var2 < 256; var2++) {
          var0 = (long)var2;
          for (var3 = 0; var3 < 8; var3++) {
            if (1L == (1L & var0)) {
              var0 = -3932672073523589310L ^ var0 >>> 1;
            } else {
              var0 = var0 >>> 1;
            }
          }
          field_u[var2] = var0;
        }
    }
}
