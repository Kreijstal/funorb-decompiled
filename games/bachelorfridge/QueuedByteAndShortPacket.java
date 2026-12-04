/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class QueuedByteAndShortPacket extends IntrusiveNode {
    static String field_i;
    int field_g;
    int field_h;
    static String[] field_f;
    static String field_j;

    final static void drawStyledInterfaceCaption(int param0, int param1, int param2, int param3, boolean param4, String param5) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int[] var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        try {
          TextureOperator.saveSoftwareRasterClipBounds(param3 + 3685);
          var12 = SoftwareRasterizer.field_e;
          var11 = var12;
          var10 = var11;
          var6 = var10;
          var7 = SoftwareRasterizer.field_i;
          var8 = SoftwareRasterizer.field_c;
          if (null != WrappedAngleInterpolator.field_i &&
            null != AlphaWidgetContainer.field_C) {
            param1 = param1 - (-AlphaWidgetContainer.field_C.field_B + AlphaWidgetContainer.field_C.field_u);
            var9 = AlphaWidgetContainer.field_C.stringWidth(param5);
            var9 += 10;
            WrappedAngleInterpolator.field_i.bindAsRenderTarget();
            if ((var9 & 1) == 1) {
              var9++;
            }
            SoftwareRasterizer.clear();
            AlphaWidgetContainer.field_C.drawText(param5, 5, 3 + AlphaWidgetContainer.field_C.field_u, param3, -1);
            SoftwareRasterizer.setTarget(var12, var7, var8);
            HomingMissileEvent.restoreSavedRasterClipBounds((byte) -121);
            if (param4) {
              FoodDefinitionTableState.drawRasterFrameWithMask(param0, WrappedAngleInterpolator.field_i, var9, param2, true, ChatInputPrompt.field_Bb, param1);
            } else {
              EmbossOperator.drawSpriteIntensityMask(param2, (byte) 11, var9, param0, param1, WrappedAngleInterpolator.field_i);
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_12_0 = var6_ref;
          stackIn_12_1 = new StringBuilder().append("gb.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void layoutSlidingLobbyOverlay(int param0, int param1) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = BachelorFridge.field_y;
        int var2_int = param0 > 0 ? (param0 + 0 << 8) / 255 : 0;
        int var3 = 137 * var2_int >> 8;
        ColorGradientOperator.field_p.drawOpaque(-var3, 0);
        LobbyChatEntry.field_f.drawFridgeInterface(param1 ^ 16777213, -var3 + 137, false);
        if (LeaderboardAndTutorialState.field_b) {
          if (!MatchResultCreatureEntry.field_f) {
            var4 = 20;
            var5 = 20;
            var6 = var5 / 2;
            for (var7 = 0; var7 < 24; var7++) {
              var4 = var4 + (var6 + DiveBomberAnimation.nextIntBelowBound(var5, BacteriumVerticalStepAnimation.field_n, param1 ^ -2130706433));
              LobbyChatEntry.field_c[var7] = var4;
              TextureRectangle.field_h[var7] = DiveBomberAnimation.nextIntBelowBound(120, BacteriumVerticalStepAnimation.field_n, param1 + 2130706433) + 70;
              FridgeGridCell.field_b[var7] = DiveBomberAnimation.nextIntBelowBound(120, BacteriumVerticalStepAnimation.field_n, -2147483648) + 70;
            }
            MatchResultCreatureEntry.field_f = true;
          }
          for (var4 = 0; var4 < LobbyChatEntry.field_c.length; var4++) {
            SoftwareRasterizer.fillCircleAlpha((FridgeGridCell.field_b[var4] * var3 >> 9) + 362 - var3 + 137, -(param0 * TextureRectangle.field_h[var4] * param0 >> 17) + LobbyChatEntry.field_c[var4], 30 + (param0 * FridgeGridCell.field_b[var4] >> 12), 16777215, 128 <= param0 ? 256 - param0 >> 1 : param0 >> 1);
          }
        }
        var4 = (var2_int * 53 >> 8) + 84;
        var5 = 6144 + (1400 * param0 >> 8);
        var6 = RadialSelectorPainter.sampleFixedPointSine(4096 - var5 & 8191, (byte) 97);
        if (param1 != 16777215) {
          return;
        }
        try {
          var7 = ManifestFileEntry.lookupFixedPointCosine(8191 & 4096 - var5, (byte) -128);
          TextInputWidget.field_G = new int[]{-var4, 90, -42, var6, 0, -var7, 0, 65536, 0, var7, 0, var6};
          BacteriumLandingAnimation.field_l.projectAndDrawWithTransforms(FridgePlayerProfile.field_j, TextInputWidget.field_G);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gb.B(" + param0 + ',' + param1 + ')');
        }
    }

    final static void decreaseSoundEffectVolume(int param0) {
        int var1 = 0;
        if (param0 != -9372) {
          String var2 = (String) null;
          QueuedByteAndShortPacket.drawStyledInterfaceCaption(47, -38, 38, -128, true, (String) null);
        }
        if (AnimatedSpriteParticle.field_u > 32) {
          var1 = AnimatedSpriteParticle.field_u % 32;
          if (var1 == 0) {
            var1 = 32;
          }
          MembershipBenefitsAssets.setSoundEffectsVolume(true, AnimatedSpriteParticle.field_u - var1);
        } else {
          MembershipBenefitsAssets.setSoundEffectsVolume(true, 0);
        }
    }

    private QueuedByteAndShortPacket() throws Throwable {
        throw new Error();
    }

    public static void releaseStatics(int param0) {
        if (param0 != -22615) {
          field_j = (String) null;
        }
        field_j = null;
        field_f = null;
        field_i = null;
    }

    final static void handlePointerOutsideInteractionBounds(int param0, int param1, int param2, int param3, int param4, int param5) {
        String var7;
        if (param0 != 0) {
          var7 = (String) null;
          QueuedByteAndShortPacket.drawStyledInterfaceCaption(-60, 62, -68, 126, true, (String) null);
        }
        if (DualLinkNode.field_l > param4) {
          TileTargetIndicator.fillClippedRasterRectangle(param4, param1, param3, param2, 69, param5);
        } else {
          if (param1 > SnowAnimation.field_x) {
            TileTargetIndicator.fillClippedRasterRectangle(param4, param1, param3, param2, 69, param5);
          } else {
            if (param3 < SpriteTileOperator.field_q) {
              TileTargetIndicator.fillClippedRasterRectangle(param4, param1, param3, param2, 69, param5);
            } else {
              if (param5 > GreenCreatureParticleBurst.field_n) {
                TileTargetIndicator.fillClippedRasterRectangle(param4, param1, param3, param2, 69, param5);
              } else {
                AgeValidator.fillRasterRectangle(param4, -1, param5, param3, param1, param2);
              }
            }
          }
        }
    }

    static {
        field_i = "Raised!";
        field_f = new String[]{"idle", "walk", "jump", "sprint", "attack", "death", "react", "happy", "kick", "range"};
        field_j = "Players";
    }
}
