/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VertexNormalAccumulator {
    int field_f;
    static int field_e;
    int field_b;
    int field_g;
    static int field_d;
    static BitmapFont field_a;
    static String field_c;
    int field_h;

    final static void reopenLoginWithSavedIdentifier(int param0) {
        if (param0 != 3) {
          field_d = -110;
        }
        String var2 = (String) null;
        ProxySocketConnector.replaceLoginPanel((String) null, AccountRegistrationPanel.field_S, (byte) 33);
    }

    public static void clearFontAndCaption(byte param0) {
        if (param0 >= -35) {
          VertexNormalAccumulator.rasterizeClippedBorderedEllipse(-77, -124, -40, (byte) 98, 38, -120, -51, -96);
        }
        field_a = null;
        field_c = null;
    }

    final static void rasterizeClippedBorderedEllipse(int param0, int param1, int param2, byte param3, int param4, int param5, int param6, int param7) {
        int stackIn_11_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int var34 = 0;
        int var35 = 0;
        int var36 = 0;
        int var37 = 0;
        int var38 = 0;
        int var39 = 0;
        int var40 = 0;
        int var41 = 0;
        int var42 = 0;
        int var43 = 0;
        int var44 = 0;
        int var45 = 0;
        int var47 = 0;
        int[] var57 = null;
        int[] var58 = null;
        int[] var59 = null;
        int var40Lifetime1;
        int var41Lifetime1;
        int var42Lifetime1;
        int var43Lifetime1;
        var47 = Vertigo2.field_L ? 1 : 0;
        try {
          var8_int = 0;
          var9 = param0;
          var10 = 0;
          var11 = -param1 + param2;
          var12 = -param1 + param0;
          var13 = param2 * param2;
          var14 = param0 * param0;
          var15 = var11 * var11;
          var16 = var12 * var12;
          var17 = var14 << 1;
          var18 = var13 << 1;
          var19 = var16 << 1;
          var20 = var15 << 1;
          var21 = param0 << 1;
          var22 = var12 << 1;
          var23 = (1 - var21) * var13 + var17;
          var24 = var14 - var18 * (var21 - 1);
          var25 = var15 * (-var22 + 1) + var19;
          var26 = -(var20 * (var22 - 1)) + var16;
          var27 = var13 << 2;
          var28 = var14 << 2;
          var29 = var15 << 2;
          var30 = var16 << 2;
          var31 = var17 * 3;
          var32 = var18 * (var21 - 3);
          var33 = var19 * 3;
          var34 = (-3 + var22) * var20;
          var35 = var28;
          var36 = (-1 + param0) * var27;
          if (param3 != 47) {
            return;
          }
          var37 = var30;
          var38 = var29 * (-1 + var12);
          if (param6 >= LobbyStyleAndMessageResources.field_e &&
            WidgetContainer.field_D >= param6) {
            var57 = HighscoreSummaryRow.field_e[param6];
            var40 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, -param2 + param4, CanvasInputAndMusicPatchSupport.field_e);
            var41 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param2 + param4, CanvasInputAndMusicPatchSupport.field_e);
            var42 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param4 - var11, CanvasInputAndMusicPatchSupport.field_e);
            var43 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, var11 + param4, CanvasInputAndMusicPatchSupport.field_e);
            RasterSpanAndClientResources.fillRasterSpan(param3 - 144, var40, var57, var42, param5);
            RasterSpanAndClientResources.fillRasterSpan(-97, var42, var57, var43, param7);
            RasterSpanAndClientResources.fillRasterSpan(-75, var43, var57, var41, param5);
          }
          while (true) {
            if (var9 <= 0) {
              return;
            }
            stackIn_11_0 = (var9 > var12) ? 0 : 1;
            var39 = stackIn_11_0;
            if (0 > var23) {
              while (var23 < 0) {
                var24 = var24 + var35;
                var23 = var23 + var31;
                var31 = var31 + var28;
                var8_int++;
                var35 = var35 + var28;
              }
            }
            if (var39 != 0) {
              if (var25 < 0) {
                while (var25 < 0) {
                  var26 = var26 + var37;
                  var25 = var25 + var33;
                  var33 = var33 + var30;
                  var37 = var37 + var30;
                  var10++;
                }
              }
              if (0 > var26) {
                var26 = var26 + var37;
                var25 = var25 + var33;
                var33 = var33 + var30;
                var10++;
                var37 = var37 + var30;
              }
              var26 = var26 - var34;
              var25 = var25 - var38;
              var34 = var34 - var29;
              var38 = var38 - var29;
            }
            if (var24 < 0) {
              var24 = var24 + var35;
              var23 = var23 + var31;
              var35 = var35 + var28;
              var31 = var31 + var28;
              var8_int++;
            }
            var24 = var24 - var32;
            var23 = var23 - var36;
            var36 = var36 - var27;
            var9--;
            var32 = var32 - var27;
            var40Lifetime1 = param6 - var9;
            var41Lifetime1 = var9 + param6;
            if (var41Lifetime1 < LobbyStyleAndMessageResources.field_e) {
              continue;
            }
            if (var40Lifetime1 > WidgetContainer.field_D) {
              continue;
            }
            var42Lifetime1 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, var8_int + param4, CanvasInputAndMusicPatchSupport.field_e);
            var43Lifetime1 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, -var8_int + param4, CanvasInputAndMusicPatchSupport.field_e);
            if (var39 == 0) {
              if (LobbyStyleAndMessageResources.field_e <= var40Lifetime1) {
                RasterSpanAndClientResources.fillRasterSpan(-95, var43Lifetime1, HighscoreSummaryRow.field_e[var40Lifetime1], var42Lifetime1, param5);
              }
              if (WidgetContainer.field_D < var41Lifetime1) {
                continue;
              }
              RasterSpanAndClientResources.fillRasterSpan(-98, var43Lifetime1, HighscoreSummaryRow.field_e[var41Lifetime1], var42Lifetime1, param5);
              continue;
            }
            var44 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param4 + var10, CanvasInputAndMusicPatchSupport.field_e);
            var45 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param4 - var10, CanvasInputAndMusicPatchSupport.field_e);
            if (var40Lifetime1 >= LobbyStyleAndMessageResources.field_e) {
              var58 = HighscoreSummaryRow.field_e[var40Lifetime1];
              RasterSpanAndClientResources.fillRasterSpan(param3 ^ -86, var43Lifetime1, var58, var45, param5);
              RasterSpanAndClientResources.fillRasterSpan(-113, var45, var58, var44, param7);
              RasterSpanAndClientResources.fillRasterSpan(-90, var44, var58, var42Lifetime1, param5);
            }
            if (var41Lifetime1 > WidgetContainer.field_D) {
              continue;
            }
            var59 = HighscoreSummaryRow.field_e[var41Lifetime1];
            RasterSpanAndClientResources.fillRasterSpan(-86, var43Lifetime1, var59, var45, param5);
            RasterSpanAndClientResources.fillRasterSpan(param3 - 162, var45, var59, var44, param7);
            RasterSpanAndClientResources.fillRasterSpan(-98, var44, var59, var42Lifetime1, param5);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var8), "sg.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final static void showGuestPlayConfirmation(byte param0) {
        if (param0 != 81) {
          return;
        }
        SpectatorOverlayResources.field_b.replaceContent(false, new GuestPlayConfirmationForm());
    }

    static {
        field_c = "Tiles painted:";
    }
}
