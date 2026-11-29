/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteState extends DualLinkNode {
    static String field_q;
    int field_t;
    int field_s;
    int field_u;
    int field_w;
    static IntrusiveDeque field_x;
    int field_v;
    int field_r;

    final static void clearContactConstraintScratch(byte param0) {
        int var1_int = 0;
        int var3_int = 0;
        double[] var4_ref_double__ = null;
        int var5 = 0;
        double[] var3 = null;
        int var4 = 0;
        int var6 = Torquing.field_u;
        try {
          int var2 = 86 % ((-30 - param0) / 41);
          for (var1_int = 0; var1_int < 8; var1_int++) {
            for (var3_int = 0; var3_int < 8; var3_int++) {
              var4_ref_double__ = FootballSkinMesh.field_O[var1_int];
              ByteArrayPoolSupport.field_a[var1_int][var3_int] = 0.0;
              var5 = var3_int;
              var4_ref_double__[var5] = 0.0;
            }
            var3 = TileTextureOperation.field_w;
            var4 = var1_int;
            ArchiveLoadProgress.field_e[var1_int] = 0.0;
            var3[var4] = 0.0;
          }
          FramedPanelLayer.field_i = 0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "wf.DB(" + param0 + ')');
        }
    }

    final void drawRotated(int param0, int param1, int param2, int param3, int param4) {
        int var6 = this.field_w << 3;
        if (param1 != 1326547364) {
          this.drawRotated(78, 62, -121, -50, -99);
        }
        param4 = (15 & var6) + (param4 << 4);
        int var7 = this.field_u << 3;
        param3 = (param3 << 4) + (var7 & 15);
        this.rotateNearest(var6, var7, param4, param3, param2, param0);
    }

    final static Sprite[] buildSolidNineSliceSprites(int param0, int param1, int param2, int param3, byte param4) {
        Sprite[] var6 = new Sprite[9];
        Sprite[] var5 = var6;
        Sprite dupTemp$0 = IntroAnimationState.createSolidSquareSprite((byte) -87, param1, param2);
        var6[6] = dupTemp$0;
        var5[3] = dupTemp$0;
        var5[2] = dupTemp$0;
        var5[1] = dupTemp$0;
        var5[0] = dupTemp$0;
        Sprite dupTemp$1 = IntroAnimationState.createSolidSquareSprite((byte) -86, param3, param2);
        var6[8] = dupTemp$1;
        var5[7] = dupTemp$1;
        var5[5] = dupTemp$1;
        if (param0 != 0) {
          var6[4] = IntroAnimationState.createSolidSquareSprite((byte) -88, param0, 64);
        }
        if (param4 != 106) {
          return (Sprite[]) null;
        }
        return var5;
    }

    abstract void rotateNearest(int param0, int param1, int param2, int param3, int param4, int param5);

    final static int computeCrc32Prefix(byte param0, int param1, byte[] param2) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -117) {
            field_x = (IntrusiveDeque) null;
          }
          stackIn_3_0 = ArchiveClientState.computeCrc32(7655, param2, 0, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("wf.AB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void drawVolumeSliderThumb(int param0, int param1, int param2, int param3, int param4) {
        SoftwareRasterizer.drawHorizontalLine(2 + param3, param0 + 1, 4, param4);
        SoftwareRasterizer.drawVerticalLine(param3 + 6, 2 + param0, 4, param4);
        SoftwareRasterizer.drawVerticalLine(5 + param3, 6 + param0, 5, param4);
        SoftwareRasterizer.drawVerticalLine(param3 + 4, param0 + 11, 4, param4);
        SoftwareRasterizer.drawHorizontalLine(param3 + 2, param0 + 15, 2, param4);
        SoftwareRasterizer.drawVerticalLine(1 + param3, param0 + 2, 9, param4);
        int var5 = -89 / ((83 - param2) / 42);
        SoftwareRasterizer.drawVerticalLine(2 + param3, param0 + 11, 4, param4);
        SoftwareRasterizer.drawVerticalLine(2 + param3, param0 + 2, 9, param1);
        SoftwareRasterizer.drawVerticalLine(param3 + 3, 2 + param0, 13, param1);
        SoftwareRasterizer.drawVerticalLine(4 + param3, 2 + param0, 9, param1);
        SoftwareRasterizer.drawVerticalLine(param3 + 5, param0 + 2, 4, param1);
    }

    public static void clearStaticReferences(boolean param0) {
        field_x = null;
        field_q = null;
        if (param0) {
          SpriteState.clearStaticReferences(true);
        }
    }

    SpriteState() {
    }

    static {
        field_q = "HIGH";
    }
}
