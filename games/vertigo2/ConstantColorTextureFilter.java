/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConstantColorTextureFilter extends TextureOperator {
    static IntrusiveDeque field_z;
    private int field_A;
    static int[][] field_D;
    static int[] field_F;
    private int field_G;
    private int field_K;
    static String field_y;
    static String[] field_H;
    static String field_I;
    static int[] field_B;

    public ConstantColorTextureFilter() {
        this(0);
    }

    private final void unpackFixedPointTextureColor(int param0, int param1) {
        if (param0 == -17016) {
          this.field_K = 4080 & param1 >> 4;
          this.field_G = (16711680 & param1) >> 12;
          this.field_A = (255 & param1) << 4;
          return;
        }
        field_y = (String) null;
        this.field_K = 4080 & param1 >> 4;
        this.field_G = (16711680 & param1) >> 12;
        this.field_A = (255 & param1) << 4;
    }

    private ConstantColorTextureFilter(int param0) {
        super(0, false);
        this.unpackFixedPointTextureColor(-17016, param0);
    }

    final void decodeTextureParameter(byte param0, int param1, PacketBuffer param2) {
        int var4_int = 0;
        try {
          if (param0 != 110) {
            field_z = (IntrusiveDeque) null;
          }
          var4_int = param1;
          if (0 == var4_int) {
            this.unpackFixedPointTextureColor(-17016, param2.readUnsignedMedium(0));
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "te.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final int[][] getColorRow(int param0, int param1) {
        int[][] var3;
        int[] var4;
        int[] var5;
        int[] var6;
        int var7;
        int var8;
        int[][] var9;
        int var7Lifetime1;
        int[] var4Lifetime1;
        int[] var5Lifetime1;
        int[] var6Lifetime1;
        var8 = Vertigo2.field_L ? 1 : 0;
        var9 = this.field_v.getColorRow(param1, param0 + 3778);
        var3 = var9;
        if (param0 == -3780) {
          if (!this.field_v.field_c) {
            return var9;
          }
          var4 = var9[0];
          var5 = var9[1];
          var6 = var9[2];
          for (var7 = 0; StripedProgressWidget.field_M > var7; var7++) {
            var4[var7] = this.field_G;
            var5[var7] = this.field_K;
            var6[var7] = this.field_A;
          }
          return var9;
        }
        field_I = (String) null;
        if (!this.field_v.field_c) {
          return var9;
        }
        var4Lifetime1 = var9[0];
        var5Lifetime1 = var9[1];
        var6Lifetime1 = var9[2];
        for (var7Lifetime1 = 0; StripedProgressWidget.field_M > var7Lifetime1; var7Lifetime1++) {
          var4Lifetime1[var7Lifetime1] = this.field_G;
          var5Lifetime1[var7Lifetime1] = this.field_K;
          var6Lifetime1[var7Lifetime1] = this.field_A;
        }
        return var9;
    }

    public static void clearStaticReferences(int param0) {
        field_F = null;
        field_B = null;
        field_z = null;
        if (param0 == -30443) {
          field_I = null;
          field_D = (int[][]) null;
          field_y = null;
          field_H = null;
          return;
        }
        field_z = (IntrusiveDeque) null;
        field_I = null;
        field_D = (int[][]) null;
        field_y = null;
        field_H = null;
    }

    static {
        field_F = new int[8192];
        field_y = "Accept <%0> into this game";
        field_H = new String[]{"Low", "Medium", "High"};
        field_z = new IntrusiveDeque();
        field_I = "Accept draw";
        field_B = new int[]{250, 300, 500, 250, 400, 500, 1050, 900, 1500, 1500, 600, 1250, 800, 2000, 3500, 3500, 2700, 4500, 2250, 2500, 2750, 2400, 2000, 4250, 3400, 3000, 1600, 3750, 8000, 2500, 2500, 4600, 4250, 2250, 3750, 4350, 4500, 3000, 3000, 3500, 3250, 4500, 2750, 3500, 2000, 3000, 3750, 6500, 2750, 4000};
    }
}
