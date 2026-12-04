/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class TileDamageParticleCloud extends TileEffect {
    private BattleCreature field_j;
    static LoginCredentials field_f;
    static UiComponent field_i;
    private IntrusiveDeque field_h;
    private DamageTileEffect field_g;

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        BattleSpriteParticle var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        Object var4 = null;
        int var7 = BachelorFridge.field_y;
        BattleSpriteParticle var4_refLifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        if (!param1) {
          TileDamageParticleCloud.getLocalPlayerDisplayNameOrEmpty((byte) -65);
        } else {
          var4_ref = (BattleSpriteParticle) (this.field_h.beginForward((byte) 90));
          while (var4_ref != null) {
            var5 = (var4_ref.field_i >> 4) + param2;
            var6 = -(var4_ref.field_h >> 4) + (param0 + (var4_ref.field_q >> 5));
            TextLineMetrics.field_b[var4_ref.field_v].draw(var5, var6);
            var4_ref = (BattleSpriteParticle) (this.field_h.nextForward(0));
          }
          return;
        }
        var4_refLifetime1 = (BattleSpriteParticle) (this.field_h.beginForward((byte) 90));
        while (var4_refLifetime1 != null) {
          var5Lifetime1 = (var4_refLifetime1.field_i >> 4) + param2;
          var6Lifetime1 = -(var4_refLifetime1.field_h >> 4) + (param0 + (var4_refLifetime1.field_q >> 5));
          TextLineMetrics.field_b[var4_refLifetime1.field_v].draw(var5Lifetime1, var6Lifetime1);
          var4_refLifetime1 = (BattleSpriteParticle) (this.field_h.nextForward(0));
        }
    }

    TileDamageParticleCloud(BattleScreen param0, DamageTileEffect param1, BattleCreature param2) {
        super(param0, param1.field_i, param1.field_l);
        int var4_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          this.field_h = new IntrusiveDeque();
          this.field_g = param1;
          this.field_j = param2;
          for (var4_int = 0; var4_int < 500; var4_int++) {
            this.emitDamageParticle(-22786);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("uaa.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final void emitDamageParticle(int param0) {
        int var2 = DiveBomberAnimation.nextIntBelowBound(1024, GasCloudAnimation.field_I, -2147483648);
        int var3 = DiveBomberAnimation.nextIntBelowBound(1024, GasCloudAnimation.field_I, -2147483648);
        if (param0 != -22786) {
          return;
        }
        int var4 = var3 + var2;
        int var5 = var2 - var3;
        int var6 = DiveBomberAnimation.nextIntBelowBound(1024, GasCloudAnimation.field_I, -2147483648);
        BattleSpriteParticle var7 = new BattleSpriteParticle(var4, var6, var5, DiveBomberAnimation.nextIntBelowBound(TextLineMetrics.field_b.length, GasCloudAnimation.field_I, param0 - 2147460862), 50 + DiveBomberAnimation.nextIntBelowBound(50, GasCloudAnimation.field_I, param0 ^ 2147460862));
        var7.field_p = -64 + (var7.field_i >> 4);
        var7.field_g = (var7.field_q >> 4) - 32;
        var7.field_k = var7.field_h >> 4;
        var7.field_l = -8;
        this.field_h.addLast(var7, true);
    }

    final static String getLocalPlayerDisplayNameOrEmpty(byte param0) {
        if (CreatureViewerTutorialLesson.field_l == null) {
          return "";
        }
        if (param0 >= -24) {
          TileDamageParticleCloud.initializeFridgeCheckoutPanel(false);
          return CreatureViewerTutorialLesson.field_l;
        }
        return CreatureViewerTutorialLesson.field_l;
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        if (param1 != 0) {
          field_f = (LoginCredentials) null;
        }
    }

    public static void releaseStatics(byte param0) {
        field_i = null;
        if (param0 != -126) {
          return;
        }
        field_f = null;
    }

    final boolean advanceTileEffect(int param0) {
        BattleSpriteParticle var2_ref = null;
        Object var2 = null;
        int var3 = BachelorFridge.field_y;
        BattleSpriteParticle var2_refLifetime1;
        if (null != this.field_g) {
          this.field_g.apply(this.field_j, this.field_e.field_h, 12);
          if (param0 <= 21) {
            return true;
          }
          var2_ref = (BattleSpriteParticle) (this.field_h.beginForward((byte) 90));
          while (var2_ref != null) {
            var2_ref.update(true);
            if (!(var2_ref.field_h >= 0)) {
              var2_ref.unlink(false);
            }
            var2_ref = (BattleSpriteParticle) (this.field_h.nextForward(0));
          }
          return this.field_h.isEmpty(12917);
        }
        if (param0 <= 21) {
          return true;
        }
        var2_refLifetime1 = (BattleSpriteParticle) (this.field_h.beginForward((byte) 90));
        while (var2_refLifetime1 != null) {
          var2_refLifetime1.update(true);
          if (!(var2_refLifetime1.field_h >= 0)) {
            var2_refLifetime1.unlink(false);
          }
          var2_refLifetime1 = (BattleSpriteParticle) (this.field_h.nextForward(0));
        }
        return this.field_h.isEmpty(12917);
    }

    final static void initializeFridgeCheckoutPanel(boolean param0) {
        UiComponent var3 = FridgeRouteNode.createStyledWidget(5222712, 9883516, 5222712, (byte) -121, TileCaptureFlash.field_g, 9883516, 16777215, 9883516);
        UiComponent var4 = var3;
        var4.field_Y = 1;
        var4.field_N = 1;
        var4.field_eb = QuickChatAndRetryState.field_j;
        if (param0) {
          TileDamageParticleCloud.getLocalPlayerDisplayNameOrEmpty((byte) -72);
        }
        BacteriumBubbleAnimation.field_p.field_Y = 1;
        IntrusiveNode.field_a = new UiComponent("checkout", BacteriumBubbleAnimation.field_p, 444, 324, 167, 38, "");
        CrossedSineBandsOperator.field_l = new UiComponent("back", BacteriumBubbleAnimation.field_p, 440, 428, 177, 28, "");
        EffectBatch.field_l = new UiComponent("up", BacteriumBubbleAnimation.field_p, 440, 137, 140, 16, "");
        LoginIdentifierType.field_c = new UiComponent("down", BacteriumBubbleAnimation.field_p, 440, 328, 140, 16, "");
        DiskCacheRequest.field_s = new UiComponent[8];
        CreatureBounceAnimation.field_l = new UiComponent("bakery", BacteriumBubbleAnimation.field_p, 14, 90, 73, 34, "Bakery");
        LocalizedTextResources.field_l = new UiComponent("meat", BacteriumBubbleAnimation.field_p, 91, 90, 73, 34, "Meat");
        FisticuffsModeAssets.field_b = new UiComponent("fish", BacteriumBubbleAnimation.field_p, 168, 90, 73, 34, "Fish");
        ClamsEvent.field_u = new UiComponent("dairy", BacteriumBubbleAnimation.field_p, 245, 90, 73, 34, "Dairy");
        ToggleBoxPainter.field_k = new UiComponent("fruitnveg", BacteriumBubbleAnimation.field_p, 322, 90, 73, 34, "Fruit & Veg");
        CreatureProfileDialog.field_h = new UiComponent("drinks", BacteriumBubbleAnimation.field_p, 399, 90, 73, 34, "Drinks");
        StampedeSpecial.field_q = new UiComponent("readymeal", BacteriumBubbleAnimation.field_p, 476, 90, 73, 34, "Ready Meal");
        MagnifierHoverSpriteState.field_b = new UiComponent("misc", BacteriumBubbleAnimation.field_p, 553, 90, 73, 34, "Misc.");
        DiskCacheRequest.field_s[3] = ClamsEvent.field_u;
        DiskCacheRequest.field_s[0] = CreatureBounceAnimation.field_l;
        DiskCacheRequest.field_s[4] = ToggleBoxPainter.field_k;
        DiskCacheRequest.field_s[6] = StampedeSpecial.field_q;
        DiskCacheRequest.field_s[7] = MagnifierHoverSpriteState.field_b;
        DiskCacheRequest.field_s[2] = FisticuffsModeAssets.field_b;
        DiskCacheRequest.field_s[1] = LocalizedTextResources.field_l;
        DiskCacheRequest.field_s[5] = CreatureProfileDialog.field_h;
    }

    static {
        field_f = null;
    }
}
