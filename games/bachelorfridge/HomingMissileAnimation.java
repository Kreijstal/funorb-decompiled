/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HomingMissileAnimation extends EventAnimation {
    private int field_D;
    private HomingMissileEvent field_C;
    private ActorAnimation field_v;
    private HomingMissilePhase field_z;
    private Sprite field_B;
    private MissileLaunchTileReveal field_A;
    static ResourceArchive field_w;
    static Sprite field_E;
    static ArchiveNetworkClient field_G;
    static String field_y;
    static InterfaceFrameSprites field_x;

    public static void clearMissileAndGraphicsResources(byte param0) {
        field_G = null;
        field_y = null;
        field_w = null;
        field_E = null;
        field_x = null;
        if (param0 >= -91) {
          HomingMissileAnimation.handleChatKeyInput(-64, -126, 88, (byte) 79);
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int var2;
        CreatureActor var3;
        if (this.field_v.isLinked((byte) -106)) {
          return false;
        }
        if (FridgeFoodTutorialLesson.field_l == this.field_z) {
          if (!this.field_A.field_h) {
            this.field_A.attachTileEffect(0);
            return false;
          }
          this.field_z = EmbossOperator.field_m;
          MartyrAnimation.playIndexedSoundEffect(28, (byte) 3);
        }
        if (this.field_z == EmbossOperator.field_m) {
          if (this.field_A.field_h) {
            return false;
          }
          if (75 == this.field_l) {
            var3 = this.field_C.creature.resolveCreatureView(-27449, this.screen);
            var3.field_s.removeDefeatedCreatureFromTile(-105);
            var3.field_s.field_A = false;
            var3.field_j = 0;
          }
        }
        fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 > 0) {
          return false;
        }
        if (EmbossOperator.field_m == this.field_z) {
          this.field_v = new ActorAnimation(this.screen, this.field_C.field_q, this.field_C.field_r);
          this.addChild(27799, this.field_v);
          this.field_z = TileTargetIndicator.field_i;
          this.field_l = 40;
          return false;
        }
        if (this.field_z == TileTargetIndicator.field_i) {
          this.field_z = ReportAbuseLabelAndAssets.field_a;
          this.field_A.startMissileTileFadeOut((byte) -19);
        }
        if (this.field_D >= MassPoisonSpecial.field_q.length) {
          this.checkHomingMissileAnimationGuard(14481);
          return true;
        }
        fieldTemp$1 = this.field_D;
        this.field_D = this.field_D + 1;
        this.placeHomingMissileImpactTiles(-1, fieldTemp$1);
        this.field_l = this.field_l + 30;
        var2 = 96 % ((71 - param0) / 47);
        return false;
    }

    private final void placeHomingMissileImpactTiles(int param0, int param1) {
        int var9 = 0;
        int var10 = 0;
        int stackIn_19_0 = 0;
        int stackIn_22_1 = 0;
        int var4;
        int var5;
        CreatureActor var6;
        int var7;
        int var8;
        int var11;
        int var12;
        int var13;
        Object var14;
        int var15;
        BattleState var16;
        var15 = BachelorFridge.field_y;
        var16 = this.screen.field_h;
        var4 = var16.width;
        var5 = var16.height;
        var6 = this.field_C.creature.resolveCreatureView(-27449, this.screen);
        var7 = GrayscaleOperator.field_l[param1];
        var8 = MassPoisonSpecial.field_q.length + param0;
        for (var9 = -var8; var8 >= var9; var9++) {
          for (var10 = -var8; var10 <= var8; var10++) {
            var11 = var9 + this.field_C.field_q;
            var12 = this.field_C.field_r + var10;
            if (0 <= var11 &&
              var4 > var11 &&
              var12 >= 0 &&
              var5 > var12) {
              if (var9 < 0) {
                stackIn_19_0 = -var9;
              } else {
                stackIn_19_0 = var9;
              }
              if (var10 >= 0) {
                stackIn_22_1 = var10;
              } else {
                stackIn_22_1 = -var10;
              }
              var13 = stackIn_19_0 + stackIn_22_1;
              if (var13 == param1) {
                if (var13 != 0) {
                  var14 = new ColoredTilePulseEffect(this.screen, var11, var12, var7);
                } else {
                  var14 = new CartoonExplosionAnimation(this.screen, var11, var12);
                }
                ((TileEffect) (var14)).attachTileEffect(param0 + 1);
                this.applyMatchingBattleEventAnimations(var11, var12, var6, param0 + 1);
              }
            }
          }
        }
    }

    private final void checkHomingMissileAnimationGuard(int param0) {
        if (param0 != 14481) {
          this.placeHomingMissileImpactTiles(-47, -111);
        }
    }

    final void drawBattleAnimation(int param0) {
        int var2 = 0;
        CreatureActor var3_ref_ad = null;
        IntPoint var4 = null;
        int var5 = 0;
        int var6 = 0;
        int[] var7 = null;
        int var8 = 0;
        IntPoint var10 = null;
        int var3 = 0;
        int var9 = BachelorFridge.field_y;
        if (EmbossOperator.field_m == this.field_z) {
          var2 = this.field_l;
          var3_ref_ad = this.field_C.creature.resolveCreatureView(-27449, this.screen);
          var4 = this.screen.field_s.getTileScreenPosition(var3_ref_ad.field_s.tileY, (byte) 33, var3_ref_ad.field_s.tileX);
          var5 = (-var2 + 150) * ((150 - var2) * 400) / 22500;
          SoftwareRasterizer.saveClip(LobbyConnectionMessages.field_p);
          var6 = 32 + var4.field_a;
          SoftwareRasterizer.setClip(0, 0, 640, var6);
          this.field_B.drawVerticalFlip(var4.field_c, 30 + (var4.field_a - var5));
          var7 = new int[]{35, 35, 36, 37, 38, 39, 41, 43, 45, 48, 52, 56};
          for (var8 = 0; var8 < var7.length; var8++) {
            SoftwareRasterizer.setClip(var4.field_c + var7[var8], var6 + var8, var4.field_c - (-128 + var7[var8]), 1 + (var8 + var6));
            this.field_B.drawVerticalFlip(var4.field_c, 30 + (var4.field_a - var5));
          }
          SoftwareRasterizer.restoreClip(LobbyConnectionMessages.field_p);
          return;
        }
        if (this.field_z == TileTargetIndicator.field_i) {
          var10 = this.screen.field_s.getTileScreenPosition(this.field_C.field_r, (byte) -112, this.field_C.field_q);
          var3 = 400 * this.field_l / 40;
          this.field_B.draw(var10.field_c, 60 - this.field_B.field_o - var3 + var10.field_a);
        }
        if (param0 > -10) {
          this.checkHomingMissileAnimationGuard(53);
        }
    }

    final static boolean handleChatKeyInput(int param0, int param1, int param2, byte param3) {
        if (param3 > -80) {
          HomingMissileAnimation.handleChatKeyInput(22, 90, 31, (byte) -58);
        }
        return QuickChatMenu.handleChatInputKeys(param1, param2, -106, param0);
    }

    HomingMissileAnimation(BattleScreen param0, HomingMissileEvent param1) {
        super(param0, param1);
        BattleCreature var3 = null;
        try {
          this.field_C = param1;
          this.field_v = this.field_m;
          this.field_z = FridgeFoodTutorialLesson.field_l;
          this.field_B = StripedProgressWidget.field_F.toRgbSprite();
          this.field_l = 150;
          var3 = this.field_C.creature.resolveCreature(34, this.screen.field_h);
          this.field_A = new MissileLaunchTileReveal(this.screen, var3.tileX, var3.tileY);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "aka.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_y = "Offline";
    }
}
