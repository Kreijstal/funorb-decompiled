/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteState extends DualLinkNode {
    static int field_p;
    static String field_t;
    static Sprite field_z;
    static String field_s;
    int field_q;
    static String field_n;
    int field_w;
    int field_x;
    int field_y;
    static int field_o;
    int field_u;
    int field_v;
    static int[] field_r;

    public static void clearSpriteStateReferences(byte param0) {
        field_z = null;
        field_r = null;
        field_s = null;
        field_t = null;
        if (param0 <= -64) {
          field_n = null;
          return;
        }
        BitmapFont var2 = (BitmapFont) null;
        SpriteState.configureOverlayFontsAndLayout(17, -126, (BitmapFont) null, (BitmapFont) null);
        field_n = null;
    }

    private final void drawTransformedAboutCenter(int param0, int param1, int param2, byte param3, int param4) {
        int var6 = 0;
        int var7 = 0;
        int var6Lifetime1;
        int var7Lifetime1;
        if (param3 == 23) {
          var6 = this.field_x << 3;
          param4 = (param4 << 4) + (var6 & 15);
          var7 = this.field_q << 3;
          param2 = (param2 << 4) + (var7 & 15);
          this.drawRotatedAboutNearest(var6, var7, param4, param2, param1, param0);
          return;
        }
        this.field_y = 81;
        var6Lifetime1 = this.field_x << 3;
        param4 = (param4 << 4) + (var6Lifetime1 & 15);
        var7Lifetime1 = this.field_q << 3;
        param2 = (param2 << 4) + (var7Lifetime1 & 15);
        this.drawRotatedAboutNearest(var6Lifetime1, var7Lifetime1, param4, param2, param1, param0);
    }

    final static int getStartupLogoTimingOffset(boolean param0) {
        if (!param0) {
          field_z = (Sprite) null;
          return BrowserCookieAndGameResources.field_c;
        }
        return BrowserCookieAndGameResources.field_c;
    }

    final void drawScaledAndRotatedAt(int param0, int param1, int param2, int param3, int param4) {
        if (param2 <= -108) {
          this.drawTransformedAboutCenter(param4 << 5, param1 << 8, param0, (byte) 23, param3);
          return;
        }
        this.field_w = -67;
        this.drawTransformedAboutCenter(param4 << 5, param1 << 8, param0, (byte) 23, param3);
    }

    abstract void drawRotatedAboutNearest(int param0, int param1, int param2, int param3, int param4, int param5);

    SpriteState() {
    }

    final static void configureOverlayFontsAndLayout(int param0, int param1, BitmapFont param2, BitmapFont param3) {
        try {
          ReflectionReplyAndUiResources.field_h = param2;
          NodeHashTableWithCursor.field_h = param3;
          LoadingTextAndDialogState.field_c = param1;
          if (param0 != 640) {
            field_o = -116;
          }
          DialogFrameAndLogoTiming.setMenuCenter(SoftwareRasterizer.field_j / 2, (byte) 102, SoftwareRasterizer.field_f / 2);
          ProxyAuthenticationRequiredException.setMenuTextLayoutMetrics(param0 - 5437, param2.field_r + param2.field_q, param2.field_r, param3.field_r, param3.field_r + param3.field_q);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ui.MB(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_s = "Continue";
        field_n = "Connection lost - attempting to reconnect";
        field_o = 640;
        field_t = "Page ";
    }
}
