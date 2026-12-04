/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreaturePartAnimationSequence {
    int field_d;
    int field_b;
    private CreaturePartKeyframe[] field_a;
    static String field_c;
    private CreaturePoseInterpolator field_e;

    final static boolean isDefaultChatComposerActive(int param0) {
        if (!CreatureSpriteRenderer.field_q) {
          return false;
        }
        int var1 = 114 % ((param0 - 0) / 55);
        if (ChatComposerState.field_d == 0) {
          return true;
        }
        return false;
    }

    final CreaturePartAnimationPose samplePoseAtTick(int param0, byte param1) {
        int var6 = 0;
        double var7 = 0.0;
        double var9 = 0.0;
        CurvePoint var16 = null;
        CurvePoint var17 = null;
        int var12 = 0;
        int var13 = BachelorFridge.field_y;
        CreaturePartAnimationPose var14 = new CreaturePartAnimationPose();
        CreaturePartAnimationPose var15 = var14;
        int var4 = -13 / ((param1 - 34) / 41);
        int var5 = this.findKeyframeBeforeOrAtTick(param0, 376);
        if (param0 == this.field_a[var5].field_a) {
          var14.copyKeyframePose(this.field_a[var5], true);
        } else {
          for (var6 = 0; var6 < 11; var6++) {
            var7 = (double)this.getKeyframeIntervalDuration((byte) -95, param0);
            var9 = (double)(param0 - this.field_a[var5].field_a);
            var16 = this.field_e.field_f[var6][var5].sampleCurvePoint(var9 / var7, 81);
            var15.field_g[var6].field_h = var16.field_c;
            var15.field_g[var6].field_l = var16.field_a;
            var17 = this.field_e.field_d[var6][var5].sampleCurvePoint(var9 / var7, 72);
            var15.field_g[var6].field_d = var17.field_c;
            var15.field_g[var6].field_e = var17.field_a;
            var12 = this.field_e.field_b[var6][var5].sampleAngle((int)var9, (byte) -52);
            var15.field_g[var6].field_j = var12;
          }
        }
        return var15;
    }

    private final int getKeyframeIntervalDuration(byte param0, int param1) {
        if (param0 != -95) {
          this.samplePoseAtTick(-51, (byte) 112);
        }
        int var3 = this.findKeyframeBeforeOrAtTick(param1, 376);
        if (null == this.field_a[var3] ||
          null == this.field_a[var3 + 1]) {
          return -1;
        }
        return this.field_a[var3 + 1].field_a - this.field_a[var3].field_a;
    }

    private final int findKeyframeBeforeOrAtTick(int param0, int param1) {
        int var3 = 0;
        int var4;
        var4 = BachelorFridge.field_y;
        if (param1 != 376) {
          return 113;
        }
        for (var3 = 0; var3 < this.field_a.length; var3++) {
          if (this.field_a[var3] != null &&
            this.field_a[var3].field_a > param0) {
            return -1 + var3;
          }
        }
        return 0;
    }

    final static boolean isAcceptedTextInputCharacter(char param0, int param1) {
        if (param0 >= 32 &&
          param0 <= 126) {
          return true;
        }
        if (param1 != 376) {
          return false;
        }
        if (param0 >= 160 &&
          param0 <= 255) {
          return true;
        }
        if (param0 != 8364 &&
          338 != param0 &&
          8212 != param0 &&
          param0 != 339 &&
          376 != param0) {
          return false;
        }
        return true;
    }

    final static boolean hasEnabledOption(boolean param0, int[] param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = BachelorFridge.field_y;
        try {
          var2_int = 0;
          if (param0) {
            return true;
          }
          while (var2_int < 8) {
            if (param1[var2_int] != 0) {
              return true;
            }
            var2_int++;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("hs.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    CreaturePartAnimationSequence(int param0, int param1, CreaturePartKeyframe[] param2, int param3) {
        try {
          this.field_a = param2;
          this.field_b = param3;
          this.field_d = param1;
          this.field_e = new CreaturePoseInterpolator(this.field_a);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hs.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        field_c = null;
        if (param0 != -127) {
          field_c = (String) null;
        }
    }

    static {
        field_c = "Cleared!";
    }
}
