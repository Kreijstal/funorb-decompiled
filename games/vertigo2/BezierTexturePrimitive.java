/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BezierTexturePrimitive extends TextureDrawingPrimitive {
    private int field_h;
    private int field_n;
    private int field_m;
    private int field_t;
    private int field_i;
    private int field_p;
    private int field_q;
    static ConnectionPhase field_l;
    private int field_o;
    static int[] field_s;
    static int field_k;
    static LobbyRoom field_j;
    static boolean field_r;

    final static void drawContactListPrompt(int param0, boolean param1) {
        if (null != PlayerNameAndMenuSupport.field_d) {
          PlayerNameAndMenuSupport.field_d.drawWidgetAtYOffset(param1, 0);
          if (param0 != 3206) {
            BezierTexturePrimitive.resetStaticState(true);
            return;
          }
          return;
        }
        if (param0 == 3206) {
          return;
        }
        BezierTexturePrimitive.resetStaticState(true);
    }

    public static void resetStaticState(boolean param0) {
        field_j = null;
        field_l = null;
        field_s = null;
        if (!param0) {
          field_k = 50;
        }
    }

    final void drawScaledFillAndOutline(int param0, byte param1, int param2) {
        if (param1 <= 26) {
          this.field_i = -11;
        }
    }

    final void drawScaledOutline(int param0, int param1, int param2) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var4 = param1 * this.field_q >> 12;
        int var5 = this.field_t * param0 >> 12;
        if (param2 == 45) {
          var6 = param1 * this.field_p >> 12;
          var7 = param0 * this.field_o >> 12;
          var8 = this.field_i * param1 >> 12;
          var9 = this.field_h * param0 >> 12;
          var10 = this.field_m * param1 >> 12;
          var11 = this.field_n * param0 >> 12;
          BlastDebrisModel.drawClippedCubicCurve(var9, -35, var8, var10, var11, var7, var5, var4, var6, this.field_a);
          return;
        }
    }

    final void drawScaledFill(int param0, byte param1, int param2) {
        if (param1 >= -31) {
          this.drawScaledFill(21, (byte) 23, -88);
        }
    }

    BezierTexturePrimitive(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        super(-1, param8, param9);
        this.field_p = param2;
        this.field_o = param3;
        this.field_i = param4;
        this.field_n = param7;
        this.field_h = param5;
        this.field_t = param1;
        this.field_m = param6;
        this.field_q = param0;
    }

    static {
        field_l = new ConnectionPhase();
    }
}
