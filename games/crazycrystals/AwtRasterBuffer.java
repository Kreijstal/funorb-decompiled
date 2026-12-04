/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class AwtRasterBuffer {
    int[] field_c;
    int field_e;
    java.awt.Image field_b;
    static SpatialSoundEffect field_a;
    static MenuSelectionInput field_f;
    int field_d;

    final static void drawStartupLogoAnimation(int param0, int param1, int param2) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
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
        int var6Lifetime1Lifetime1;
        int var7Lifetime1Lifetime1;
        int var7Lifetime4Lifetime1;
        int var7Lifetime9;
        var8 = CrazyCrystals.field_B;
        if (param1 < 116) {
          field_f = (MenuSelectionInput) null;
          if (ClientTextEncoding.field_c < 0) {
            return;
          }
          var3 = param2 - 135;
          var4 = param0 - 35;
          var5 = 256;
          if (75 > ClientTextEncoding.field_c) {
            var5 = (ClientTextEncoding.field_c << 8) / 75;
          }
          if (ClientTextEncoding.field_c > 200) {
            var5 = (-ClientTextEncoding.field_c + 250 << 8) / 50;
          }
          PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, AccountDialogActions.field_a);
          RasterViewport.syncRasterClip();
          SoftwareRasterizer.clearRaster();
          LevelCompleteScene.drawModelsInDepthOrder((byte) -67);
          if (var5 < 256) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_l, SoftwareRasterizer.field_d, 0, 256 - var5);
          }
          QuickChatPhraseRepository.popRasterState(1);
          if (ClientTextEncoding.field_c < 150) {
            AccountDialogActions.field_a.drawHalfSize(var3, var4);
          } else {
            EarthTile.field_p.drawWithOpacity(15 + var3, 10 + var4, var5);
          }
          var6 = ClientTextEncoding.field_c - 125;
          if (var6 > 0) {
            if (var6 >= 50) {
              var6 = ClientTextEncoding.field_c - 140;
              if (0 < var6) {
                var7 = 256;
                if (var6 < 20) {
                  var7 = 256 * var6 / 20;
                }
                NameCheckAndPixelEffects.field_e.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7 >> 8);
              }
              return;
            }
            if (20 <= var6) {
              if (var6 < 30) {
                FirstCrystalCountStep.field_k.drawAdditive(var3, var4, 256);
              } else {
                var7Lifetime9 = 256 * (-var6 + 50) / 20;
                FirstCrystalCountStep.field_k.drawAdditive(var3, var4, var7Lifetime9);
              }
            } else {
              var7Lifetime9 = 256 * var6 / 20;
              FirstCrystalCountStep.field_k.drawAdditive(var3, var4, var7Lifetime9);
            }
          }
          var6Lifetime4 = ClientTextEncoding.field_c - 140;
          if (0 < var6Lifetime4) {
            var7Lifetime8 = 256;
            if (var6Lifetime4 < 20) {
              var7Lifetime8 = 256 * var6Lifetime4 / 20;
            }
            NameCheckAndPixelEffects.field_e.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7Lifetime8 >> 8);
          }
          return;
        }
        if (ClientTextEncoding.field_c < 0) {
          return;
        }
        var3Lifetime1 = param2 - 135;
        var4Lifetime1 = param0 - 35;
        var5Lifetime1 = 256;
        if (75 > ClientTextEncoding.field_c) {
          var5Lifetime1 = (ClientTextEncoding.field_c << 8) / 75;
        }
        if (ClientTextEncoding.field_c > 200) {
          var5Lifetime1 = (-ClientTextEncoding.field_c + 250 << 8) / 50;
        }
        PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, AccountDialogActions.field_a);
        RasterViewport.syncRasterClip();
        SoftwareRasterizer.clearRaster();
        LevelCompleteScene.drawModelsInDepthOrder((byte) -67);
        if (var5Lifetime1 < 256) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_l, SoftwareRasterizer.field_d, 0, 256 - var5Lifetime1);
        }
        QuickChatPhraseRepository.popRasterState(1);
        if (ClientTextEncoding.field_c >= 150) {
          EarthTile.field_p.drawWithOpacity(15 + var3Lifetime1, 10 + var4Lifetime1, var5Lifetime1);
          var6Lifetime1 = ClientTextEncoding.field_c - 125;
          if (var6Lifetime1 > 0 &&
            var6Lifetime1 < 50) {
            if (20 <= var6Lifetime1) {
              if (var6Lifetime1 < 30) {
                FirstCrystalCountStep.field_k.drawAdditive(var3Lifetime1, var4Lifetime1, 256);
              } else {
                var7Lifetime1 = 256 * (-var6Lifetime1 + 50) / 20;
                FirstCrystalCountStep.field_k.drawAdditive(var3Lifetime1, var4Lifetime1, var7Lifetime1);
              }
            } else {
              var7Lifetime1 = 256 * var6Lifetime1 / 20;
              FirstCrystalCountStep.field_k.drawAdditive(var3Lifetime1, var4Lifetime1, var7Lifetime1);
            }
          }
          var6Lifetime1Lifetime1 = ClientTextEncoding.field_c - 140;
          if (0 < var6Lifetime1Lifetime1) {
            var7Lifetime1Lifetime1 = 256;
            if (var6Lifetime1Lifetime1 < 20) {
              var7Lifetime1Lifetime1 = 256 * var6Lifetime1Lifetime1 / 20;
            }
            NameCheckAndPixelEffects.field_e.drawWithOpacity(var3Lifetime1 + 15, var4Lifetime1 + 10, var5Lifetime1 * var7Lifetime1Lifetime1 >> 8);
          }
          return;
        }
        AccountDialogActions.field_a.drawHalfSize(var3Lifetime1, var4Lifetime1);
        var6Lifetime2 = ClientTextEncoding.field_c - 125;
        if (var6Lifetime2 <= 0) {
          var6Lifetime2 = ClientTextEncoding.field_c - 140;
          if (0 < var6Lifetime2) {
            var7Lifetime2 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime2 = 256 * var6Lifetime2 / 20;
            }
            NameCheckAndPixelEffects.field_e.drawWithOpacity(var3Lifetime1 + 15, var4Lifetime1 + 10, var5Lifetime1 * var7Lifetime2 >> 8);
          }
          return;
        }
        if (var6Lifetime2 >= 50) {
          var6Lifetime2 = ClientTextEncoding.field_c - 140;
          if (0 < var6Lifetime2) {
            var7Lifetime3 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime3 = 256 * var6Lifetime2 / 20;
            }
            NameCheckAndPixelEffects.field_e.drawWithOpacity(var3Lifetime1 + 15, var4Lifetime1 + 10, var5Lifetime1 * var7Lifetime3 >> 8);
          }
          return;
        }
        if (20 > var6Lifetime2) {
          var7Lifetime4 = 256 * var6Lifetime2 / 20;
          FirstCrystalCountStep.field_k.drawAdditive(var3Lifetime1, var4Lifetime1, var7Lifetime4);
          var6Lifetime2 = ClientTextEncoding.field_c - 140;
          if (0 < var6Lifetime2) {
            var7Lifetime4Lifetime1 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime4Lifetime1 = 256 * var6Lifetime2 / 20;
            }
            NameCheckAndPixelEffects.field_e.drawWithOpacity(var3Lifetime1 + 15, var4Lifetime1 + 10, var5Lifetime1 * var7Lifetime4Lifetime1 >> 8);
          }
          return;
        }
        if (var6Lifetime2 < 30) {
          FirstCrystalCountStep.field_k.drawAdditive(var3Lifetime1, var4Lifetime1, 256);
          var6Lifetime2 = ClientTextEncoding.field_c - 140;
          if (0 < var6Lifetime2) {
            var7Lifetime5 = 256;
            if (var6Lifetime2 < 20) {
              var7Lifetime5 = 256 * var6Lifetime2 / 20;
            }
            NameCheckAndPixelEffects.field_e.drawWithOpacity(var3Lifetime1 + 15, var4Lifetime1 + 10, var5Lifetime1 * var7Lifetime5 >> 8);
          }
          return;
        }
        var7Lifetime6 = 256 * (-var6Lifetime2 + 50) / 20;
        FirstCrystalCountStep.field_k.drawAdditive(var3Lifetime1, var4Lifetime1, var7Lifetime6);
        var6Lifetime3 = ClientTextEncoding.field_c - 140;
        if (0 < var6Lifetime3) {
          var7Lifetime7 = 256;
          if (var6Lifetime3 < 20) {
            var7Lifetime7 = 256 * var6Lifetime3 / 20;
          }
          NameCheckAndPixelEffects.field_e.drawWithOpacity(var3Lifetime1 + 15, var4Lifetime1 + 10, var5Lifetime1 * var7Lifetime7 >> 8);
        }
        return;
    }

    abstract void initialize(int param0, int param1, java.awt.Component param2, int param3);

    final void setAsRasterTarget(int param0) {
        SoftwareRasterizer.setRasterBuffer(this.field_c, this.field_d, this.field_e);
        if (param0 != 6945) {
          java.awt.Component var3 = (java.awt.Component) null;
          this.initialize(-44, -26, (java.awt.Component) null, 65);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -26389) {
          field_f = (MenuSelectionInput) null;
          field_a = null;
          field_f = null;
          return;
        }
        field_a = null;
        field_f = null;
    }

    abstract void drawImage(java.awt.Graphics param0, int param1, byte param2, int param3);

    static {
    }
}
