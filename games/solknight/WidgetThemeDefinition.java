/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetThemeDefinition {
    WidgetRenderer field_h;
    BitmapFont field_k;
    static int[] field_o;
    int field_e;
    static byte[] field_t;
    int field_b;
    int field_q;
    WidgetRenderer field_i;
    static int[] field_m;
    WidgetRenderer field_r;
    static String[] field_s;
    private boolean field_c;
    private int field_l;
    WidgetRenderer field_a;
    int field_d;
    static int field_p;
    int field_f;
    static int field_u;
    int field_j;
    int field_n;
    WidgetRenderer field_g;

    final void fillThemeRectangleAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param4 != 1) {
          return;
        }
        SoftwareRasterizer.fillRectangleAlpha(param6, param0, param2, param5, param3, param1);
    }

    private final void drawWrappedTooltip(int param0, String param1, int param2, int param3) {
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var11Lifetime1;
        int var13Lifetime1;
        int var13Lifetime2;
        var15 = SolKnight.field_L ? 1 : 0;
        try {
          var5_int = this.field_j + this.field_d;
          var6 = this.field_e + this.field_q;
          var7 = this.field_f;
          if (var7 == -1) {
            var7 = this.field_k.field_s + this.field_k.field_F;
          }
          var8 = SoftwareRasterizer.field_a >> 2;
          var9 = this.field_k.stringWidth(param1);
          var10 = this.field_k.field_F + this.field_k.field_s;
          var11 = 1;
          if (var9 > var8 ||
            param1.indexOf("<br>") != -1) {
            if (null == ClientProtocolPhaseAndLevelState.field_c) {
              ClientProtocolPhaseAndLevelState.field_c = new String[16];
            }
            if (var8 < var9) {
              var13 = var9 / var8;
              var12 = var8 + 2 * ((-1 + (var9 % var8 + var13)) / var13);
            } else {
              var12 = var8;
            }
            var11Lifetime1 = this.field_k.wrapText(param1, new int[]{var12}, ClientProtocolPhaseAndLevelState.field_c);
            var9 = 0;
            var10 = var10 + var7 * (var11Lifetime1 - 1);
            for (var13Lifetime2 = 0; var11Lifetime1 > var13Lifetime2; var13Lifetime2++) {
              var14 = this.field_k.stringWidth(ClientProtocolPhaseAndLevelState.field_c[var13Lifetime2]);
              if (var9 < var14) {
                var9 = var14;
              }
            }
          }
          var12 = param2;
          if (var5_int + (var9 + var12) > SoftwareRasterizer.field_a) {
            var12 = -var9 + SoftwareRasterizer.field_a - var5_int;
          }
          if (param3 != 5101) {
            field_m = (int[]) null;
          }
          var13Lifetime1 = -this.field_k.field_m + param0 + 32;
          if (SoftwareRasterizer.field_d < var13Lifetime1 - (-var10 - var6)) {
            var13Lifetime1 = -var6 + (param0 - var10);
          }
          SoftwareRasterizer.drawRectangleOutline(var12, var13Lifetime1, var9 + var5_int, var10 + var6, this.field_b);
          SoftwareRasterizer.fillRectangle(1 + var12, 1 + var13Lifetime1, var5_int + (var9 - 2), -2 + (var6 + var10), this.field_n);
          this.field_k.drawParagraph(param1, var12 + this.field_j, this.field_e + var13Lifetime1, var9, var10, this.field_l, -1, 0, 0, var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_29_0 = var5;
          stackIn_29_1 = new StringBuilder().append("aj.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void drawSingleLineTooltip(byte param0, int param1, String param2, int param3) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var5_int = this.field_k.stringWidth(param2);
          var6 = this.field_k.field_m + this.field_k.field_s;
          var7 = param3;
          if (SoftwareRasterizer.field_a < var7 + (var5_int + 6)) {
            var7 = -6 - var5_int + SoftwareRasterizer.field_a;
          }
          var8 = -this.field_k.field_m + (param1 + 32);
          if (var8 + (var6 + 6) > SoftwareRasterizer.field_d) {
            var8 = -var6 + SoftwareRasterizer.field_d - 6;
          }
          if (param0 > -99) {
            return;
          }
          SoftwareRasterizer.drawRectangleOutline(var7, var8, 6 + var5_int, var6 + 6, this.field_l);
          SoftwareRasterizer.fillRectangle(var7 + 1, 1 + var8, var5_int + 4, 4 + var6, this.field_n);
          this.field_k.drawString(param2, var7 + 3, this.field_k.field_m + var8 + 3, this.field_l, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("aj.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawTooltip(int param0, int param1, int param2, String param3) {
        int var5_int = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          var5_int = 4 / ((-41 - param0) / 55);
          if (this.field_c) {
            this.drawWrappedTooltip(param1, param3, param2, 5101);
          } else {
            this.drawSingleLineTooltip((byte) -123, param1, param3, param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("aj.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void drawRasterLine(byte param0, int param1, int param2, int param3, int param4, int param5) {
        int var7 = 126 % ((param0 - 40) / 51);
        SoftwareRasterizer.drawLine(param3, param1, param5, param2, param4);
    }

    final void initializeDefaultWidgetTheme(int param0, BitmapFont param1) {
        DefaultTextWidgetRenderer var18 = null;
        StatefulWidgetTheme var4 = null;
        Sprite[] var5 = null;
        ArgbSprite var17 = null;
        ArgbSprite var19 = null;
        int var7_int = 0;
        StatefulWidgetTheme var6 = null;
        StatefulWidgetTheme var7 = null;
        AccountMenuPainter discarded$0 = null;
        TextLabelFramePainter discarded$1 = null;
        StatefulWidgetTheme var8 = null;
        Sprite[] var9 = null;
        Sprite[] var10 = null;
        Sprite dupTemp$2 = null;
        StatefulWidgetTheme var11 = null;
        StatefulWidgetTheme var12 = null;
        Sprite var13 = null;
        StatefulWidgetTheme var14 = null;
        StatefulWidgetTheme var20 = null;
        int var15 = SolKnight.field_L ? 1 : 0;
        StatefulWidgetTheme var14Lifetime1;
        StatefulWidgetTheme var14Lifetime2;
        try {
          var18 = new DefaultTextWidgetRenderer(param1, 2, 2, 2236962, 1, 1, 1, param1.field_s + param1.field_F + 2);
          this.field_a = (WidgetRenderer) ((Object) var18);
          var18.field_o = 16777215;
          var4 = new StatefulWidgetTheme();
          var18.copyStyleTo(var4, 6935);
          if (param0 <= 59) {
            String var16 = (String) null;
            this.drawTooltip(-106, 26, -13, (String) null);
          }
          this.field_k = param1;
          this.field_f = -1;
          this.field_n = 5592405;
          var4.field_e = 11711154;
          this.field_j = 3;
          var4.field_m = 15658734;
          this.field_b = 15658734;
          this.field_e = 3;
          this.field_d = 3;
          this.field_q = 3;
          this.field_l = 15658734;
          var4.createStateStyle((byte) -80, 0).withStyleColor(-126, 15658734).setFrameSprites(LoginIdentifier.createMenuFrameSprites(8947848, 10066329, 120, 7829367), (byte) 119);
          var4.createStateStyle((byte) -68, 1).setFrameSprites(LoginIdentifier.createMenuFrameSprites(11184810, 10066329, 114, 13421772), (byte) 119);
          var4.createStateStyle((byte) -39, 3).setFrameSprites(LoginIdentifier.createMenuFrameSprites(8947848, 7829367, 93, 10066329), (byte) 119).setTextTopInset(1, -119).setTextLeftInset(1, (byte) 85);
          var5 = new Sprite[9];
          var17 = new ArgbSprite(32, 32);
          var19 = var17;
          for (var7_int = 0; var7_int < var19.field_v.length; var7_int++) {
            var17.field_v[var7_int] = 1077952576;
          }
          var5[4] = (Sprite) ((Object) var19);
          var4.createStateStyle((byte) -85, 4).setResolveBaseStyle(0, true).setFrameSprites(var5, (byte) 119);
          var4.createStateStyle((byte) -38, 5).setFrameSprites(ClientClockAndMusicLoadingText.createColoredNineSliceFrame(0, (byte) -124, 65793, 0, 0), (byte) 119).setResolveBaseStyle(0, true).withStyleColor(-123, -1);
          this.field_i = (WidgetRenderer) ((Object) var4);
          var6 = new StatefulWidgetTheme(var4, true);
          var6.field_g = 0;
          var7 = new StatefulWidgetTheme(var4, true);
          var7.field_g = 0;
          var7.setSharedFrameSprites((byte) -94, ArchiveIndex.createSolidCenterTileSet(8947848, 118));
          var7.createStateStyle((byte) -80, 1).setFrameSprites(ArchiveIndex.createSolidCenterTileSet(11184810, -96), (byte) 119).withStyleColor(-128, 2236962);
          this.field_r = (WidgetRenderer) ((Object) new MenuPainterAndWeaponResources(param1, 2, 2, 16777215, -1, 5, 5, 15, 15, 4473924));
          discarded$0 = new AccountMenuPainter(param1, 2, 2, 16777215, -1, 16777215, 16729156, 4473924);
          discarded$1 = new TextLabelFramePainter(param1, 16777215, -1, 125269879, 4473924, 3, 268435455);
          var8 = new StatefulWidgetTheme();
          var18.copyStyleTo(var8, 6935);
          var8.createStateStyle((byte) -56, 0).setFrameSprites(LoginIdentifier.createMenuFrameSprites(15658734, 7829367, 126, 10066329), (byte) 119).withStyleColor(-120, 1118481).setTextColor(-1, 256);
          var8.createStateStyle((byte) -85, 4).setResolveBaseStyle(0, true).setFrameSprites(var5, (byte) 119);
          this.field_h = (WidgetRenderer) ((Object) var8);
          var9 = new Sprite[9];
          var9[4] = new Sprite(2, 1);
          var10 = new Sprite[9];
          var10[4] = new Sprite(1, 2);
          dupTemp$2 = var9[4];
          dupTemp$2.field_v = new int[]{6710886, 7829367};
          var10[4].field_v = new int[]{6710886, 7829367};
          var11 = new StatefulWidgetTheme();
          var12 = new StatefulWidgetTheme();
          var11.setStateFrameSprites((byte) -60, 0, var9);
          var12.setStateFrameSprites((byte) -60, 0, var10);
          var13 = new Sprite(7, 4);
          var13.field_v = new int[]{8947848, 8947848, 8947848, 13421772, 8947848, 8947848, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 8947848, 8947848, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 8947848, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772, 13421772};
          var14 = new StatefulWidgetTheme(var4, true);
          var14.setSharedContentSprite((byte) 103, var13.copy());
          var13.rotateClockwise();
          var14Lifetime1 = new StatefulWidgetTheme(var4, true);
          var14Lifetime1.setSharedContentSprite((byte) -93, var13.copy());
          var13.rotateClockwise();
          var14Lifetime2 = new StatefulWidgetTheme(var4, true);
          var14Lifetime2.setSharedContentSprite((byte) -86, var13.copy());
          var13.rotateClockwise();
          var20 = new StatefulWidgetTheme(var4, true);
          var20.setSharedContentSprite((byte) 94, var13);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "aj.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_s = null;
        field_m = null;
        field_t = null;
        if (param0 > -5) {
          field_o = (int[]) null;
        }
        field_o = null;
    }

    public WidgetThemeDefinition() {
        this.field_c = true;
    }

    static {
        field_o = new int[8192];
        field_m = new int[12];
        field_s = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
        field_t = new byte[520];
    }
}
