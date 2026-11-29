/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupLogoRenderer {
    static LoginMethod field_c;
    static String field_b;
    private static Sprite field_a;

    final static void drawStartupLogoFrame(int param0, int param1, int param2) {
        int var6 = 0;
        int var7 = 0;
        int var8 = Torquing.field_u;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        int var7Lifetime5;
        int var7Lifetime6;
        int var7Lifetime7;
        int var6Lifetime4;
        int var7Lifetime8;
        int var7Lifetime9;
        int var6Lifetime1Lifetime1;
        int var7Lifetime1Lifetime1;
        int var7Lifetime1Lifetime2;
        int var7Lifetime1Lifetime3;
        int var7Lifetime1Lifetime4;
        int var7Lifetime1Lifetime5;
        int var7Lifetime4Lifetime1;
        if (!(SingleChildWidgetContainer.field_z >= 0)) {
          return;
        }
        int var3 = param1 - 135;
        int var4 = param2 - 35;
        int var5 = 256;
        if (!(SingleChildWidgetContainer.field_z >= 75)) {
          var5 = (SingleChildWidgetContainer.field_z << 8) / 75;
        }
        if (SingleChildWidgetContainer.field_z > 200) {
          var5 = (-SingleChildWidgetContainer.field_z + 250 << 8) / 50;
        }
        GzipDecompressor.pushSpriteRasterTarget((byte) -106, field_a);
        TriangleRasterizer.useRasterClip();
        SoftwareRasterizer.clearRaster();
        VerticalCoordinateTextureOperation.drawStartupLogoMeshes(122);
        if (var5 < 256) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_j, SoftwareRasterizer.field_d, 0, -var5 + 256);
        }
        RasterStateSupport.popRasterState(125);
        if (param0 != 540) {
          field_b = (String) null;
          if (150 > SingleChildWidgetContainer.field_z) {
            field_a.drawHalfSize(var3, var4);
          } else {
            LogoIntroResources.field_a.drawWithOpacity(15 + var3, 10 + var4, var5);
          }
          var6 = SingleChildWidgetContainer.field_z - 125;
          if (var6 <= 0) {
            var6 = -140 + SingleChildWidgetContainer.field_z;
            if (var6 > 0) {
              var7 = 256;
              if (20 > var6) {
                var7 = 256 * var6 / 20;
              }
              IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7 >> 8);
            }
            return;
          }
          if (50 > var6) {
            if (var6 < 20) {
              var7Lifetime8 = 256 * var6 / 20;
              LocalizedTextFormatter.field_c.drawAdditive(var3, var4, var7Lifetime8);
            } else {
              if (var6 >= 30) {
                var7Lifetime8 = (12800 - 256 * var6) / 20;
                LocalizedTextFormatter.field_c.drawAdditive(var3, var4, var7Lifetime8);
              } else {
                LocalizedTextFormatter.field_c.drawAdditive(var3, var4, 256);
              }
            }
            var6 = -140 + SingleChildWidgetContainer.field_z;
            if (var6 > 0) {
              var7Lifetime8 = 256;
              if (20 > var6) {
                var7Lifetime8 = 256 * var6 / 20;
              }
              IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime8 >> 8);
            }
            return;
          }
          var6Lifetime4 = -140 + SingleChildWidgetContainer.field_z;
          if (var6Lifetime4 > 0) {
            var7Lifetime9 = 256;
            if (20 > var6Lifetime4) {
              var7Lifetime9 = 256 * var6Lifetime4 / 20;
            }
            IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime9 >> 8);
          }
          return;
        }
        if (150 > SingleChildWidgetContainer.field_z) {
          field_a.drawHalfSize(var3, var4);
          var6Lifetime1 = SingleChildWidgetContainer.field_z - 125;
          if (var6Lifetime1 <= 0) {
            var6Lifetime1 = -140 + SingleChildWidgetContainer.field_z;
            if (var6Lifetime1 > 0) {
              var7Lifetime1 = 256;
              if (20 > var6Lifetime1) {
                var7Lifetime1 = 256 * var6Lifetime1 / 20;
              }
              IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime1 >> 8);
            }
            return;
          }
          if (50 <= var6Lifetime1) {
            var6Lifetime1 = -140 + SingleChildWidgetContainer.field_z;
            if (var6Lifetime1 > 0) {
              var7Lifetime1Lifetime1 = 256;
              if (20 > var6Lifetime1) {
                var7Lifetime1Lifetime1 = 256 * var6Lifetime1 / 20;
              }
              IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime1Lifetime1 >> 8);
            }
            return;
          }
          if (var6Lifetime1 < 20) {
            var7Lifetime1Lifetime2 = 256 * var6Lifetime1 / 20;
            LocalizedTextFormatter.field_c.drawAdditive(var3, var4, var7Lifetime1Lifetime2);
            var6Lifetime1 = -140 + SingleChildWidgetContainer.field_z;
            if (var6Lifetime1 > 0) {
              var7Lifetime1Lifetime2 = 256;
              if (20 > var6Lifetime1) {
                var7Lifetime1Lifetime2 = 256 * var6Lifetime1 / 20;
              }
              IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime1Lifetime2 >> 8);
            }
            return;
          }
          if (var6Lifetime1 < 30) {
            LocalizedTextFormatter.field_c.drawAdditive(var3, var4, 256);
            var6Lifetime1 = -140 + SingleChildWidgetContainer.field_z;
            if (var6Lifetime1 > 0) {
              var7Lifetime1Lifetime3 = 256;
              if (20 > var6Lifetime1) {
                var7Lifetime1Lifetime3 = 256 * var6Lifetime1 / 20;
              }
              IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime1Lifetime3 >> 8);
            }
            return;
          }
          var7Lifetime1Lifetime4 = (12800 - 256 * var6Lifetime1) / 20;
          LocalizedTextFormatter.field_c.drawAdditive(var3, var4, var7Lifetime1Lifetime4);
          var6Lifetime1Lifetime1 = -140 + SingleChildWidgetContainer.field_z;
          if (var6Lifetime1Lifetime1 > 0) {
            var7Lifetime1Lifetime5 = 256;
            if (20 > var6Lifetime1Lifetime1) {
              var7Lifetime1Lifetime5 = 256 * var6Lifetime1Lifetime1 / 20;
            }
            IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime1Lifetime5 >> 8);
          }
          return;
        }
        LogoIntroResources.field_a.drawWithOpacity(15 + var3, 10 + var4, var5);
        var6Lifetime2 = SingleChildWidgetContainer.field_z - 125;
        if (var6Lifetime2 <= 0) {
          var6Lifetime2 = -140 + SingleChildWidgetContainer.field_z;
          if (var6Lifetime2 > 0) {
            var7Lifetime2 = 256;
            if (20 > var6Lifetime2) {
              var7Lifetime2 = 256 * var6Lifetime2 / 20;
            }
            IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime2 >> 8);
          }
          return;
        }
        if (50 <= var6Lifetime2) {
          var6Lifetime2 = -140 + SingleChildWidgetContainer.field_z;
          if (var6Lifetime2 > 0) {
            var7Lifetime3 = 256;
            if (20 > var6Lifetime2) {
              var7Lifetime3 = 256 * var6Lifetime2 / 20;
            }
            IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime3 >> 8);
          }
          return;
        }
        if (var6Lifetime2 < 20) {
          var7Lifetime4 = 256 * var6Lifetime2 / 20;
          LocalizedTextFormatter.field_c.drawAdditive(var3, var4, var7Lifetime4);
          var6Lifetime2 = -140 + SingleChildWidgetContainer.field_z;
          if (var6Lifetime2 > 0) {
            var7Lifetime4Lifetime1 = 256;
            if (20 > var6Lifetime2) {
              var7Lifetime4Lifetime1 = 256 * var6Lifetime2 / 20;
            }
            IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime4Lifetime1 >> 8);
          }
          return;
        }
        if (var6Lifetime2 < 30) {
          LocalizedTextFormatter.field_c.drawAdditive(var3, var4, 256);
          var6Lifetime2 = -140 + SingleChildWidgetContainer.field_z;
          if (var6Lifetime2 > 0) {
            var7Lifetime5 = 256;
            if (20 > var6Lifetime2) {
              var7Lifetime5 = 256 * var6Lifetime2 / 20;
            }
            IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime5 >> 8);
          }
          return;
        }
        var7Lifetime6 = (12800 - 256 * var6Lifetime2) / 20;
        LocalizedTextFormatter.field_c.drawAdditive(var3, var4, var7Lifetime6);
        var6Lifetime3 = -140 + SingleChildWidgetContainer.field_z;
        if (var6Lifetime3 > 0) {
          var7Lifetime7 = 256;
          if (20 > var6Lifetime3) {
            var7Lifetime7 = 256 * var6Lifetime3 / 20;
          }
          IntroAndMenuResources.field_a.drawWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime7 >> 8);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 < 34) {
          return;
        }
        field_b = null;
        field_c = null;
        field_a = null;
    }

    static {
        field_c = new LoginMethod("");
        field_b = "More suggestions";
        field_a = new Sprite(540, 140);
    }
}
