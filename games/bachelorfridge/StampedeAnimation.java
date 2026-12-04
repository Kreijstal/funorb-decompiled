/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StampedeAnimation extends EventAnimation {
    static String[] field_C;
    static int field_A;
    private IntrusiveDeque field_v;
    private boolean field_w;
    private int field_D;
    private int field_E;
    private int field_x;
    private StampedeEvent field_z;
    private int field_y;
    private CreatureActor field_B;

    private final void applyStampedeCreatureMovement(int param0) {
        this.screen.moveCreatureByTiles(-124, this.field_x, this.field_B, this.field_z.field_r);
        this.field_B.restoreCreatureRestingPose(false);
        this.field_B.field_k = 0;
        this.field_B.field_o = 0;
        this.field_B.field_s.field_s = this.field_z.field_r;
        this.field_B.field_r = param0;
    }

    final static void checkInterfaceArtworkSetupGuard(int param0) {
        if (param0 != -21522) {
          ResourceArchive var2 = (ResourceArchive) null;
          StampedeAnimation.loadCommonInterfaceArtwork((ResourceArchive) null, (ResourceArchive) null, -95, (ResourceArchive) null);
        }
    }

    final static void loadCommonInterfaceArtwork(ResourceArchive param0, ResourceArchive param1, int param2, ResourceArchive param3) {
        Sprite var17 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var19 = null;
        int[][] var16 = null;
        int[][] var7 = null;
        int var9 = 0;
        int var10_int = 0;
        IndexedSprite[] var14 = null;
        int var12_int = 0;
        Sprite var10 = null;
        Sprite var15 = null;
        Sprite var18 = null;
        Sprite var12 = null;
        int var8 = 0;
        int var13 = BachelorFridge.field_y;
        int var9Lifetime1;
        int var8Lifetime1;
        try {
          StrongWeightedCacheEntry.field_s = CubicBezierCurve.loadRgbSpriteFramesByName("commonui", "frame_top", param1, -107);
          LevitateAnimation.field_v = CubicBezierCurve.loadRgbSpriteFramesByName("commonui", "frame_bottom", param1, -84);
          RandomBrickOperator.field_s = BoardMessagePanel.loadFirstRgbSpriteByName("commonui", param1, -59, "jagex_logo_grey");
          DamageTileEffect.field_k = CubicBezierCurve.loadRgbSpriteFramesByName("commonui", "button", param1, -61);
          LobbyConnectionMessages.field_q = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "commonui", "validation");
          LoginBrowserState.field_l = (BitmapFont) ((Object) InvertOperator.loadNamedAntialiasedBitmapFont(param3, (byte) 113, param1, "arezzo12", "commonui"));
          InterfaceFontState.field_a = (BitmapFont) ((Object) InvertOperator.loadNamedAntialiasedBitmapFont(param3, (byte) 113, param1, "arezzo14", "commonui"));
          GameConnectionPhase.field_a = (BitmapFont) ((Object) InvertOperator.loadNamedAntialiasedBitmapFont(param3, (byte) 113, param1, "arezzo14bold", "commonui"));
          var17 = new Sprite(param0.getFileByName((byte) 123, "", "button.gif"), (java.awt.Component) ((Object) TBomberAnimation.field_y));
          BagpipeSpecial.loadFirstIndexedSpriteByName(param1, -1, "commonui", "dropdown");
          var5 = RageSpecial.loadIndexedSpriteFramesByName(29611, "commonui", "screen_options", param1);
          DateInputWidget.field_G = new IndexedSprite[4];
          StartupStatusTranslations.field_l = new IndexedSprite[4];
          SocialContactListRow.field_Bb = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{StartupStatusTranslations.field_l, SocialContactListRow.field_Bb, DateInputWidget.field_G};
          var19 = new int[4][];
          var16 = var19;
          var7 = var16;
          var7[0] = var5[0].field_h;
          for (var8 = 1; var8 < var19.length; var8++) {
            var7[var8] = (int[]) ((Object) var19[0].clone());
          }
          var8Lifetime1 = var5[0].field_g[0];
          var19[2][var8Lifetime1] = 16777215;
          var19[1][var8Lifetime1] = 2394342;
          var19[3][var8Lifetime1] = 4767999;
          var9 = -29 % ((param2 - 6) / 43);
          for (var10_int = 0; 3 > var10_int; var10_int++) {
            var14 = var6[var10_int];
            IndexedSprite[] var11 = var14;
            for (var12_int = 0; var12_int < var14.length; var12_int++) {
              var14[var12_int] = BananarangSpecial.copyIndexedSpriteWithPalette(var5[var10_int], var19[var12_int], (byte) 117);
            }
          }
          var9Lifetime1 = var17.field_p;
          BacteriumTimedPoseAnimation.pushRasterState(39);
          var17.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c);
          var10 = new Sprite(var9Lifetime1, var9Lifetime1);
          var10.bindAsRenderTarget();
          var17.drawOpaque(0, 0);
          var15 = new Sprite(var9Lifetime1, var9Lifetime1);
          var18 = var15;
          var18.bindAsRenderTarget();
          var17.drawOpaque(var9Lifetime1 - var17.field_q, 0);
          var12 = new Sprite(-(2 * var9Lifetime1) + var17.field_q, var9Lifetime1);
          var12.bindAsRenderTarget();
          var17.drawOpaque(-var9Lifetime1, 0);
          StartupArchiveState.restoreRasterState(103);
          DamageTileEffect.field_k = new Sprite[]{var10, var12, var15};
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "nm.E(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        AnimationNode var7;
        var6 = BachelorFridge.field_y;
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        var7 = (AnimationNode) (this.field_v.beginForward((byte) 90));
        while (var7 != null) {
          if (var7.update(21807)) {
            var7.unlink(false);
          }
          var7 = (AnimationNode) (this.field_v.nextForward(0));
        }
        fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 < 0) {
          if (!this.field_v.isEmpty(12917)) {
            return false;
          }
          this.applyStampedeCreatureMovement(0);
          return true;
        }
        this.screen.field_s.centerBoardOnCreature(this.field_B, 97);
        var4 = 74 / ((param0 - 71) / 47);
        var3 = this.field_D * this.field_x - this.field_l;
        if (0 > var3) {
          var3 = 0;
        }
        if (var3 % this.field_D == this.field_D >> 1) {
          if (!this.field_w) {
            this.field_w = true;
            MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 56);
          }
          var5 = var3 / this.field_D + 1;
          this.queueStampedePathTiles(var5, 41);
        }
        this.field_B.field_r = var3 * this.field_y / this.field_D;
        this.field_B.field_o = var3 * this.field_E / this.field_D;
        return false;
    }

    private final void queueStampedeTile(int param0, int param1, int param2) {
        CreatureActor var4 = null;
        if (~param2 <= param0 &&
          param2 < this.screen.field_h.width &&
          param1 >= 0 &&
          param1 < this.screen.field_h.height) {
          var4 = this.screen.getCreatureActorAtTile(param1, false, param2);
          if (var4 != null) {
            this.field_v.addLast(new CreatureBounceAnimation(var4), true);
          }
        }
        this.applyMatchingBattleEventAnimations(param2, param1, this.field_B, 0);
    }

    public static void releaseStatics(int param0) {
        field_C = null;
        if (param0 != 25280) {
          field_C = (String[]) null;
        }
    }

    private final void queueStampedePathTiles(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = BachelorFridge.field_y;
        var3 = this.field_B.field_s.tileX;
        var4 = this.field_B.field_s.tileY;
        var5 = -18 % ((param1 + 29) / 34);
        if (this.field_z.field_r == 2 ||
          this.field_z.field_r == 4) {
          if (2 != this.field_z.field_r) {
            var3 = var3 + param0;
          } else {
            var3 = var3 - param0;
          }
          this.queueStampedeTile(-1, var4, var3);
          this.queueStampedeTile(-1, var4 - 1, var3);
          this.queueStampedeTile(-1, var4 + 1, var3);
        }
        if (this.field_z.field_r == 1 ||
          this.field_z.field_r == 3) {
          if (this.field_z.field_r == 1) {
            var4 = var4 - param0;
          } else {
            var4 = var4 + param0;
          }
          this.queueStampedeTile(-1, var4, var3);
          this.queueStampedeTile(-1, var4, var3 - 1);
          this.queueStampedeTile(-1, var4, 1 + var3);
        }
    }

    StampedeAnimation(BattleScreen param0, StampedeEvent param1) {
        super(param0, param1);
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        this.field_w = false;
        this.field_D = 8;
        try {
          this.field_z = param1;
          this.field_B = this.field_z.creature.resolveCreatureView(-27449, this.screen);
          this.field_B.playAnimation(-1, 3);
          this.field_y = 0;
          this.field_E = 0;
          if (this.field_z.field_r != 2) {
            if (1 == this.field_z.field_r) {
              this.field_y = -65536;
            } else {
              if (this.field_z.field_r != 4) {
                if (this.field_z.field_r == 3) {
                  this.field_y = 65536;
                }
              } else {
                this.field_E = 65536;
              }
            }
          } else {
            this.field_E = -65536;
          }
          this.field_x = this.field_z.getStampedeDistanceToBoardEdge(this.screen.field_h, -1);
          this.field_l = this.field_l + this.field_x * this.field_D;
          this.field_v = new IntrusiveDeque();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("nm.<init>(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
        field_C = new String[]{"Meaty", "Dairy", "Sugary", "Bready", "Spooky", "Bouncy", "Fizzy", "Fishy", "Spicy", "Savoury"};
        field_A = 0;
    }
}
