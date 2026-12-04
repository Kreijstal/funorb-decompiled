/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HorizontalGradientOperator extends TextureOperator {
    static String field_k;

    final int[] getMonochromeRow(int param0, int param1) {
        if (param1 != 0) {
          return (int[]) null;
        }
        return MaskBlendOperator.field_k;
    }

    final static void drawClippedDottedRectangle(int param0, int param1, int param2, int param3, boolean param4) {
        int stackIn_4_0 = 0;
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        var13 = BachelorFridge.field_y;
        try {
          var5_int = param0 + param3;
          var6 = param1 + param2;
          if (param3 > SoftwareRasterizer.field_f) {
            stackIn_4_0 = param3;
          } else {
            stackIn_4_0 = SoftwareRasterizer.field_f;
          }
          var7 = stackIn_4_0;
          if (param1 <= SoftwareRasterizer.field_j) {
            stackIn_7_0 = SoftwareRasterizer.field_j;
          } else {
            stackIn_7_0 = param1;
          }
          var8 = stackIn_7_0;
          if (var5_int >= SoftwareRasterizer.field_h) {
            stackIn_10_0 = SoftwareRasterizer.field_h;
          } else {
            stackIn_10_0 = var5_int;
          }
          var9 = stackIn_10_0;
          if (SoftwareRasterizer.field_k <= var6) {
            stackIn_13_0 = SoftwareRasterizer.field_k;
          } else {
            stackIn_13_0 = var6;
          }
          var10 = stackIn_13_0;
          if (SoftwareRasterizer.field_f <= param3 &&
            param3 < SoftwareRasterizer.field_h) {
            var11 = SoftwareRasterizer.field_i * var8 + param3;
            var12 = -var8 + var10 + 1 >> 1;
            while (true) {
              var12--;
              if (var12 < 0) {
                break;
              }
              SoftwareRasterizer.field_e[var11] = 16777215;
              var11 = var11 + SoftwareRasterizer.field_i * 2;
            }
          }
          if (param1 >= SoftwareRasterizer.field_j &&
            SoftwareRasterizer.field_k > var6) {
            var11Lifetime1 = SoftwareRasterizer.field_i * param1 + var7;
            var12Lifetime1 = 1 + (var9 - var7) >> 1;
            while (true) {
              var12Lifetime1--;
              if (var12Lifetime1 < 0) {
                break;
              }
              SoftwareRasterizer.field_e[var11Lifetime1] = 16777215;
              var11Lifetime1 += 2;
            }
          }
          if (var5_int >= SoftwareRasterizer.field_f &&
            var5_int < SoftwareRasterizer.field_h) {
            var11Lifetime2 = SoftwareRasterizer.field_i * ((var5_int - param3 & 1) + var8) + var5_int;
            var12Lifetime2 = -var8 + 1 + var10 >> 1;
            while (true) {
              var12Lifetime2--;
              if (0 > var12Lifetime2) {
                break;
              }
              SoftwareRasterizer.field_e[var11Lifetime2] = 16777215;
              var11Lifetime2 = var11Lifetime2 + SoftwareRasterizer.field_i * 2;
            }
          }
          if (param4) {
            field_k = (String) null;
          }
          if (SoftwareRasterizer.field_j <= param1) {
            if (var6 >= SoftwareRasterizer.field_k) {
              return;
            }
            var11Lifetime3 = var6 * SoftwareRasterizer.field_i + var7 + (-param1 + var6 & 1);
            var12Lifetime3 = 1 + var9 - var7 >> 1;
            while (true) {
              var12Lifetime3--;
              if (var12Lifetime3 < 0) {
                break;
              }
              SoftwareRasterizer.field_e[var11Lifetime3] = 16777215;
              var11Lifetime3 += 2;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var5), "uv.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public HorizontalGradientOperator() {
        super(0, true);
    }

    final static boolean pollIncomingGamePacket(byte param0, int[] param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedGamePacket var4_ref_bs = null;
        int var4 = 0;
        DelayedGamePacket var5 = null;
        int var7 = 0;
        var7 = BachelorFridge.field_y;
        try {
          if (Crc32Table.field_a != ColorRowCache.field_a) {
            return false;
          }
          var2_long = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          if (param0 < 113) {
            return false;
          }
          if (DisableEvent.field_s != 0 &&
            0 > SpecialMoveDefinition.field_m) {
            var4_ref_bs = (DelayedGamePacket) (CartoonExplosionSprites.field_c.beginForward((byte) 90));
            if (var4_ref_bs != null &&
              var2_long > var4_ref_bs.field_f) {
              var4_ref_bs.unlink(false);
              CartoonExplosionAnimation.field_f = var4_ref_bs.field_h.length;
              BrickPatternOperator.field_m.position = 0;
              for (var5_int = 0; var5_int < CartoonExplosionAnimation.field_f; var5_int++) {
                BrickPatternOperator.field_m.payload[var5_int] = var4_ref_bs.field_h[var5_int];
              }
              MonotonicClientClock.field_b = RangeOperator.field_l;
              RangeOperator.field_l = AlternateUsernameCredentials.field_j;
              AlternateUsernameCredentials.field_j = IncomingGamePacketState.field_a;
              IncomingGamePacketState.field_a = var4_ref_bs.field_i;
              return true;
            }
          }
          while (true) {
            if (SpecialMoveDefinition.field_m < 0) {
              BrickPatternOperator.field_m.position = 0;
              if (!CreatureEvent.pollIncomingBytes(1, 0)) {
                return false;
              }
              SpecialMoveDefinition.field_m = BrickPatternOperator.field_m.readCipheredByte(694);
              BrickPatternOperator.field_m.position = 0;
              CartoonExplosionAnimation.field_f = param1[SpecialMoveDefinition.field_m];
            }
            if (!StickyEvent.pollLengthPrefixedAccountPacket((byte) -67)) {
              return false;
            }
            if (0 == DisableEvent.field_s) {
              MonotonicClientClock.field_b = RangeOperator.field_l;
              RangeOperator.field_l = AlternateUsernameCredentials.field_j;
              AlternateUsernameCredentials.field_j = IncomingGamePacketState.field_a;
              IncomingGamePacketState.field_a = SpecialMoveDefinition.field_m;
              SpecialMoveDefinition.field_m = -1;
              return true;
            }
            var4 = DisableEvent.field_s;
            if (0.0 != CreaturePartAnimationPose.field_d) {
              var4 = (int)((double)var4 + TimedCreatureActionAnimation.field_k.nextGaussian() * CreaturePartAnimationPose.field_d);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedGamePacket(var2_long + (long)var4, SpecialMoveDefinition.field_m, new byte[CartoonExplosionAnimation.field_f]);
            for (var6 = 0; var6 < CartoonExplosionAnimation.field_f; var6++) {
              var5.field_h[var6] = BrickPatternOperator.field_m.payload[var6];
            }
            CartoonExplosionSprites.field_c.addLast(var5, true);
            SpecialMoveDefinition.field_m = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_42_0 = var2;
          stackIn_42_1 = new StringBuilder().append("uv.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(')').toString());
        }
    }

    final static void showAccountPrompt(boolean param0, String param1, boolean param2) {
        try {
          UiComponent.field_s = param2;
          ChatVisibilityState.field_b = true;
          if (param0) {
            field_k = (String) null;
          }
          AccountDialogAndTextJoinState.field_b = new ProgressMessageDialog(DirectionalCreatureSpriteReveal.field_m, GameConnectionPhase.field_a, param1, CreaturePartTransform.field_i, UiComponent.field_s);
          DirectionalCreatureSpriteReveal.field_m.showDialog((UiWidget) (AccountDialogAndTextJoinState.field_b), (byte) 73);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "uv.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        if (param0 != -12) {
          field_k = (String) null;
        }
        field_k = null;
    }

    static {
        field_k = "This password contains repeated characters, and would be easy to guess";
    }
}
