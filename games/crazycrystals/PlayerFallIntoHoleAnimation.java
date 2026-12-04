/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerFallIntoHoleAnimation extends PlayerTileAnimation {
    static String field_g;
    private int field_j;
    private int field_i;
    static RgbSprite[] field_f;
    private HoleTile field_h;

    final void drawPlayerAnimation(boolean param0, int param1, int param2, byte param3, boolean param4, int param5, int param6) {
        int var15 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        RasterClipSnapshot var14;
        int var16;
        var16 = CrazyCrystals.field_B;
        if (24 <= this.field_i) {
          if (this.field_i < 48) {
            if (24 == param1 &&
              24 == param2) {
              PlayerAnimationSprites.field_a[4 + (1 ^ this.field_j)][this.field_i % 12].drawGrayModulatedScaled(param5, -param2 + param6, 2 * param1, 3 * param2, LevelCompleteEntrancePhase.field_f[this.field_a.field_u]);
            } else {
              PlayerAnimationSprites.field_a[4 + (this.field_j ^ 1)][this.field_i % 12].drawGrayModulated(param5, param6 - param2, LevelCompleteEntrancePhase.field_f[this.field_a.field_u]);
            }
          } else {
            var8 = (72 - this.field_i) * param1 / 24;
            var9 = -var8 + (param5 + param1);
            var10 = (this.field_i - 24) * param2 / 24;
            var11 = -(var10 * 2) + (param2 + param6);
            var11 = var11 + (-48 + this.field_i) * (var10 * ((this.field_i - 48) * (-48 + this.field_i))) / 4608;
            if (param0) {
              stackIn_9_0 = param2 + param6;
            } else {
              stackIn_9_0 = 0;
            }
            var12 = stackIn_9_0;
            if (param0) {
              stackIn_12_0 = 480;
            } else {
              stackIn_12_0 = param2 + param6;
            }
            var13 = stackIn_12_0;
            if (param4) {
              var13 = param6 + 2 * param2;
            }
            var14 = RasterClipManager.pushClippedRasterArea(var13, 0, 0, 640, var12);
            if (var14 == null) {
              return;
            }
            PlayerAnimationSprites.field_a[(1 ^ this.field_j) + 4][this.field_i % 12].drawGrayModulatedScaled(var9, var11, var8 * 2, 3 * var10, LevelCompleteEntrancePhase.field_f[this.field_a.field_u]);
            var14.restoreClip((byte) -99);
            if (param4) {
              for (var15 = param2 + param6; var15 < param6 + 2 * param2; var15++) {
                SoftwareRasterizer.drawHorizontalLineAlpha(var9, var15, 2 * var8, 0, (-param2 + var15 - param6) * 256 / param2);
              }
            }
          }
        } else {
          if (param1 == 24 &&
            param2 == 24) {
            PlayerAnimationSprites.field_a[4 + this.field_j][0].drawGrayModulated(param5, param6 - param2, LevelCompleteEntrancePhase.field_f[this.field_a.field_u]);
          } else {
            PlayerAnimationSprites.field_a[4 + this.field_j][0].drawGrayModulatedScaled(param5, -param2 + param6, 2 * param1, param2 * 3, LevelCompleteEntrancePhase.field_f[this.field_a.field_u]);
          }
        }
        if (param3 > -59) {
          this.field_j = 30;
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          PlayerFallIntoHoleAnimation.clearStaticReferences(-100);
        }
        field_f = null;
        field_g = null;
    }

    final PlayerTileAnimation advancePlayerAnimation(int param0) {
        this.field_i = this.field_i + 1;
        if (this.field_i == 24) {
          SecondaryNodeDeque.field_d.accumulateSpatialSound(96, 12 * this.field_a.field_A, this.field_a.field_t * 12, 0, (byte) -111);
        }
        if (this.field_i == 48) {
          this.field_h.field_j = (PositionedTileEntity) ((Object) this.field_a);
        }
        if (this.field_i < 72) {
          return (PlayerTileAnimation) (this);
        }
        int var2 = 116 / ((param0 - 36) / 62);
        this.field_h.field_j = null;
        return null;
    }

    PlayerFallIntoHoleAnimation(PlayerTileEntity param0, PuzzleTile[][] param1) {
        super(param0);
        PuzzleTile var3 = null;
        this.field_i = 0;
        try {
          var3 = param0.field_l;
          while (!(var3 instanceof HoleTile)) {
            var3 = ((TileOverlay) (var3)).field_l;
          }
          this.field_j = param0.field_w & 3;
          this.field_h = (HoleTile) (var3);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "nl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void predecodeStartupLogoSound(ResourceArchive param0, int param1) {
        VorbisSample var2 = null;
        try {
          VorbisSample.decodeSetup(param0.getFileByName(7693, "", "headers.packvorbis"));
          if (param1 != 640) {
            PlayerFallIntoHoleAnimation.clearStaticReferences(100);
          }
          var2 = VorbisSample.loadByName(param0, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "nl.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_g = "Friends can be added in multiplayer<nbsp>games";
    }
}
