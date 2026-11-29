/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPacketMethod {
    static boolean field_b;
    static String field_a;
    static String[] field_e;
    static int field_h;
    static AccountConnectionPhase field_g;
    static String field_f;
    int field_c;
    static String field_d;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static RgbSprite[] buildDecodedRgbOrArgbSpriteFrames(byte param0) {
        int var2 = 0;
        int var7 = 0;
        int var8 = 0;
        RgbSprite[] var1;
        int var3;
        int var4;
        byte[] var6;
        int[] var7_ref_int__;
        int var9;
        byte[] var10;
        int[] var11;
        byte[] var12;
        int[] var14;
        byte[] var16;
        int[] var18;
        byte[] var22;
        int[] var23;
        var9 = Confined.field_J ? 1 : 0;
        var1 = new RgbSprite[BossShip.field_hc];
        var3 = 76 / ((param0 + 87) / 32);
        for (var2 = 0; var2 < BossShip.field_hc; var2++) {
          var4 = InteractiveWidget.field_I[var2] * TextLineMetrics.field_f[var2];
          var22 = AccountReconnectAndClientResources.field_f[var2];
          if (!ProjectedSpriteSupport.field_e[var2]) {
            var11 = new int[var4];
            var23 = var11;
            for (var7 = 0; var7 < var4; var7++) {
              var11[var7] = AchievementUnlockEvent.field_p[EmailValidationError.bitwiseAnd(255, (int) var22[var7])];
            }
            var1[var2] = new RgbSprite(IndexedSpriteLoader.field_a, LoginCredentials.field_e, DualLinkNode.field_p[var2], SkeletalAnimationRig.field_r[var2], InteractiveWidget.field_I[var2], TextLineMetrics.field_f[var2], var23);
          } else {
            var16 = EndgameTunnelEffect.field_i[var2];
            var12 = var16;
            var10 = var12;
            var6 = var10;
            var18 = new int[var4];
            var14 = var18;
            var7_ref_int__ = var14;
            for (var8 = 0; var4 > var8; var8++) {
              var7_ref_int__[var8] = DialogFrameAndTextSupport.bitwiseOr(EmailValidationError.bitwiseAnd((int) var16[var8], 255) << 24, AchievementUnlockEvent.field_p[EmailValidationError.bitwiseAnd((int) var22[var8], 255)]);
            }
            var1[var2] = (RgbSprite) ((Object) new ArgbSprite(IndexedSpriteLoader.field_a, LoginCredentials.field_e, DualLinkNode.field_p[var2], SkeletalAnimationRig.field_r[var2], InteractiveWidget.field_I[var2], TextLineMetrics.field_f[var2], var18));
          }
        }
        StageDirector.clearIndexedSpriteDecodeBuffers(false);
        return var1;
    }

    final static int sampleFixedPointCosine(int param0, int param1) {
        param0 = param0 & 8191;
        if (param1 > -121) {
          return 80;
        }
        if (4096 > param0) {
          return param0 >= 2048 ? -EmailAvailabilityQuery.field_e[param0 - 2048] : EmailAvailabilityQuery.field_e[-param0 + 2048];
        }
        return param0 >= 6144 ? EmailAvailabilityQuery.field_e[-6144 + param0] : -EmailAvailabilityQuery.field_e[-param0 + 6144];
    }

    public static void resetStaticState(boolean param0) {
        field_a = null;
        field_g = null;
        if (param0) {
          field_b = false;
        }
        field_e = null;
        field_f = null;
        field_d = null;
    }

    final static void exitFullscreenAndDisposeFrame(java.awt.Frame param0, PlatformTaskDispatcher param1, boolean param2) {
        PlatformTask var3 = null;
        int var4 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var4 = Confined.field_J ? 1 : 0;
        try {
          if (!param2) {
            field_a = (String) null;
          }
          while (true) {
            var3 = param1.requestFullscreenExit(param0, -89);
            while (0 == var3.status) {
              GameEffectAndFrameSupport.sleepMillis(1, 10L);
            }
            if (var3.status != 1) {
              GameEffectAndFrameSupport.sleepMillis(1, 100L);
              continue;
            }
            break;
          }
          param0.setVisible(false);
          param0.dispose();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("si.D(");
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
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    final static int calculateEnemyFighterScoreValue(int param0, EnemyFighter param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int stackIn_19_0 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 25;
          if (param1.field_vb) {
            var2_int = var2_int * 2;
          }
          if ((0 == param1.field_Qb ||
            1 == param1.field_Qb) &&
            (null == param1.field_Tb &&
            null == param1.field_eb)) {
            var2_int = var2_int * 4;
          }
          if (param1.field_Ob) {
            var2_int = var2_int * 2;
          }
          if (param0 <= 60) {
            LoginPacketMethod.buildDecodedRgbOrArgbSpriteFrames((byte) 115);
          }
          if (0 != param1.field_wb) {
            var2_int = var2_int * 2;
          }
          if (param1.field_Qb == 3) {
            var2_int = var2_int >> 1;
          }
          stackIn_19_0 = var2_int;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("si.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    LoginPacketMethod(int param0) {
        this.field_c = param0;
    }

    static {
        field_b = false;
        field_a = "Ctrl";
        field_e = new String[]{"bosses/sphere/", "bosses/cube/", "bosses/bird/", "bosses/humanoid/"};
        field_f = "Password is valid";
        field_g = new AccountConnectionPhase();
        field_d = "Email is valid";
    }
}
