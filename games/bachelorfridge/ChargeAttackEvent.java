/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ChargeAttackEvent extends AttackEvent {
    static int field_t;
    static int[][] field_w;
    int field_v;
    static volatile int field_x;
    static boolean field_y;
    static int[] field_u;

    ChargeAttackEvent(int param0, CreatureRef param1, int param2, boolean param3, boolean param4, boolean param5, int param6) {
        super(param0, param1, param2, param6, param3, param4, param5);
        try {
          this.field_v = param6;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ce.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    ChargeAttackEvent(int param0, PacketBuffer param1) {
        super(param0, param1);
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_n) {
            return;
          }
          this.field_v = param1.readUnsignedByte(16711935);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ce.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void releaseStatics(byte param0) {
        field_u = null;
        if (param0 <= 17) {
          return;
        }
        field_w = (int[][]) null;
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        AnimationNode stackIn_2_0 = null;
        ChargeAttackAnimation stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 5) {
            stackIn_4_0 = new ChargeAttackAnimation(param1, this);
            return (AnimationNode) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (AnimationNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ce.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void renderCenteredMessageArtwork(boolean param0, int param1, int param2, String param3, int param4, boolean param5) {
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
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
          TextureOperator.saveSoftwareRasterClipBounds(3685);
          var12 = SoftwareRasterizer.field_e;
          var11 = var12;
          var10 = var11;
          var6 = var10;
          var7 = SoftwareRasterizer.field_i;
          var8 = SoftwareRasterizer.field_c;
          if (MouseWheelInput.field_a != null &&
            FullscreenNoticeType.field_b != null) {
            param2 = param2 - (FullscreenNoticeType.field_b.field_u - FullscreenNoticeType.field_b.field_B);
            var9 = FullscreenNoticeType.field_b.stringWidth(param3);
            var9 += 10;
            MouseWheelInput.field_a.bindAsRenderTarget();
            if ((1 & var9) == 1) {
              var9++;
            }
            SoftwareRasterizer.clear();
            if (!param0) {
              field_x = 120;
            }
            FullscreenNoticeType.field_b.drawText(param3, 5, 3 + FullscreenNoticeType.field_b.field_u, 0, -1);
            SoftwareRasterizer.setTarget(var12, var7, var8);
            HomingMissileEvent.restoreSavedRasterClipBounds((byte) 69);
            if (param5) {
              FoodDefinitionTableState.drawRasterFrameWithMask(param4, MouseWheelInput.field_a, var9, param1, true, ArchiveLoadingStep.field_c, param2);
              return;
            }
            EmbossOperator.drawSpriteIntensityMask(param1, (byte) 11, var9, param4, param2, MouseWheelInput.field_a);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_15_0 = var6_ref;
          stackIn_15_1 = new StringBuilder().append("ce.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void apply(BattleState param0, boolean param1) {
        RuntimeException runtimeException = null;
        BattleCreature var3 = null;
        BasicMoveDefinition var4 = null;
        int var5 = 0;
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.field_r &&
            !this.field_n) {
            var3 = this.creature.resolveCreature(69, param0);
            var4 = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(120, this.moveId));
            var5 = 0;
            if (var4.field_u == 15 ||
              var4.field_u == 45 ||
              var4.field_u == 46) {
              var5 = 1;
            }
            var6 = ShuffleAnimation.findValidChargeDistance(this.field_q, (byte) 25, var3.tileY, var5 != 0, this.field_v, var3, var3.tileX, param0);
            this.field_v = var6;
            var3.moveInDirection(param1, this.field_v, this.field_q);
            super.apply(param0, false);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_13_0 = runtimeException;
          stackIn_13_1 = new StringBuilder().append("ce.K(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void loadArenaLayoutManifest(ResourceArchive param0, int param1) {
        ArenaBoardLayout incrementValue$0 = null;
        int incrementValue$1 = 0;
        ArenaBoardLayout stackIn_9_0 = null;
        boolean stackIn_10_1 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        FridgeLevelManifest var3 = null;
        int var4 = 0;
        ManifestFileEntry var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        String var10 = null;
        byte[] var14 = null;
        var9 = BachelorFridge.field_y;
        try {
          var2_int = param0.getGroupId("", false);
          if (param1 != 15) {
            var10 = (String) null;
            ChargeAttackEvent.renderCenteredMessageArtwork(false, -81, -123, (String) null, 28, false);
          }
          var3 = new FridgeLevelManifest(param0.getFileByName((byte) 123, "", "manifest"));
          BananarangEvent.field_u = var3.field_c;
          StatusEffectInfo.field_g = new ArenaBoardLayout[BananarangEvent.field_u];
          var4 = 0;
          var5 = (ManifestFileEntry) (var3.field_b.beginForward((byte) 90));
          while (var5 != null) {
            var6 = var5.field_g;
            var7 = var5.field_f ? 1 : 0;
            var14 = param0.getFile(-102, var2_int, var6);
            StatusEffectInfo.field_g[var4] = new ArenaBoardLayout(new PacketBuffer(var14));
            if (var7 != 0) {
            }
            stackIn_9_0 = StatusEffectInfo.field_g[var4];
            stackIn_10_1 = (var7 != 0);
            stackIn_9_0.field_i = stackIn_10_1;
            incrementValue$0 = StatusEffectInfo.field_g[var4];
            incrementValue$1 = var4;
            var4++;
            incrementValue$0.field_g = incrementValue$1;
            var5 = (ManifestFileEntry) (var3.field_b.nextForward(0));
          }
          ReportRulesAndMenuArtworkState.field_o = new Random();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("ce.B(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final void writeEventData(byte param0, PacketBuffer param1) {
        RuntimeException var3 = null;
        String var4 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -12) {
            var4 = (String) null;
            ChargeAttackEvent.renderCenteredMessageArtwork(false, -33, 20, (String) null, -110, true);
          }
          super.writeEventData((byte) -95, param1);
          if (this.field_n) {
            return;
          }
          param1.writeByte(this.field_v, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ce.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_w = new int[11][];
        field_w[1] = new int[]{1, 16776960, 1};
        field_w[2] = new int[]{1, 16711680, 1};
        field_w[6] = new int[]{1, 65793, 1};
        field_w[0] = new int[]{1, 16777215, 1};
        field_w[5] = new int[]{1, 33243, 1};
        field_w[4] = new int[]{1, 16776960, 1};
        field_w[3] = new int[]{1, 6735384, 1};
        field_t = 0;
        field_x = 0;
        field_u = new int[]{45, 32, 28, 33, 14};
    }
}
