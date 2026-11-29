/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterState extends IntrusiveNode {
    int field_o;
    static int field_n;
    int field_j;
    int field_m;
    int[] field_p;
    int field_l;
    int field_k;
    int field_q;

    final static void configureInterfaceTheme(int param0, int param1, NineSliceSprite param2, int param3, int param4, int param5, int param6, int param7, BitmapFont param8, BitmapFont param9, int param10, byte param11, NineSliceSprite param12, NineSliceSprite param13, int param14, int param15, int param16, int param17, int param18, int param19, int param20) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        NineSliceSprite var22 = null;
        try {
          MatchingFieldValidator.configureMenuOverlayFonts(param9, param7, param8, 70);
          FlipTextureOperation.configureMenuOptionDimensions(param1, -89, param18, param19, param0);
          LogoIntroResources.setMenuOverlayCenter(-101, param20, param15);
          if (param11 < 100) {
            var22 = (NineSliceSprite) null;
            RasterState.configureInterfaceTheme(-119, 8, (NineSliceSprite) null, 71, -79, -3, -11, -80, (BitmapFont) null, (BitmapFont) null, -94, (byte) -56, (NineSliceSprite) null, (NineSliceSprite) null, 94, 13, 54, -116, 49, -64, 124);
          }
          CrossGradientTextureOperation.configureInterfaceFrameSpacing(param17, param3, param13, param10, param2, true);
          MenuBackdropState.configureMenuBackdrop(param16, param4, param12, (byte) -58);
          RankingRequestQueue.configureOverlayColors(param6, (byte) 23, param14, param5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_6_0 = var21;
          stackIn_6_1 = new StringBuilder().append("bg.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param9 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param10).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param13 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param14).append(',').append(param15).append(',').append(param16).append(',').append(param17).append(',').append(param18).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    final void captureRasterState(int[] param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_m = param1;
          this.field_p = param0;
          if (param7 != 17830) {
            NineSliceSprite var10 = (NineSliceSprite) null;
            RasterState.configureInterfaceTheme(-82, -51, (NineSliceSprite) null, 103, -101, 74, 95, -51, (BitmapFont) null, (BitmapFont) null, -48, (byte) 91, (NineSliceSprite) null, (NineSliceSprite) null, -87, 116, -113, -76, 126, 23, -13);
          }
          this.field_l = param4;
          this.field_k = param6;
          this.field_j = param5;
          this.field_o = param2;
          this.field_q = param3;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "bg.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    RasterState() {
    }

    static {
    }
}
