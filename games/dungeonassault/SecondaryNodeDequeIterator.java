/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDequeIterator implements Iterator {
    private DualLinkNode lastReturned;
    static String field_k;
    static long[] field_b;
    private SecondaryNodeDeque deque;
    static DungeonWidget field_l;
    static String field_c;
    static String field_g;
    static IntrusiveDeque field_e;
    static int[] field_j;
    static String field_f;
    static RgbSprite[] field_m;
    static ResourceArchive field_i;
    private DualLinkNode nextNode;

    public final Object next() {
        Object var1 = this.nextNode;
        if (this.deque.sentinel == var1) {
          var1 = null;
          this.nextNode = null;
        } else {
          this.nextNode = ((DualLinkNode) (var1)).field_n;
        }
        this.lastReturned = (DualLinkNode) (var1);
        return var1;
    }

    public final void remove() {
        if (null == this.lastReturned) {
          throw new IllegalStateException();
        }
        this.lastReturned.unlinkSecondary((byte) -2);
        this.lastReturned = null;
    }

    static long bitwiseOr(long param0, long param1) {
        return param0 | param1;
    }

    final static void drawStartupLogoMeshes(int param0) {
        int var15 = 0;
        int var17_int = 0;
        int var18 = 0;
        int var1_int = 0;
        int[] var2 = null;
        int var3 = 0;
        TriangleMesh var4_ref_qh = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        double var10 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        TriangleMesh var17 = null;
        int var19 = 0;
        String var20 = null;
        int[] var21 = null;
        int[] var22 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        double var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = DungeonAssault.field_K;
        try {
          AlphaWidgetContainer.field_F = new int[]{0, 0, -8144, 65536, 0, 0, 0, -65536, 0, 0, 0, 65536};
          var1_int = RaiderRecruitmentScreen.field_w.length;
          var22 = new int[var1_int];
          var21 = var22;
          var2 = var21;
          for (var3 = 0; var1_int > var3; var3++) {
            var4_ref_qh = RaiderRecruitmentScreen.field_w[var3];
            var4_ref_qh.computeMeshBoundsIfNeeded((byte) -123);
            PcmOutputWorker.updateStartupLogoPieceTransform(7, var3);
            var5 = var4_ref_qh.field_i + var4_ref_qh.field_H >> 1;
            var6 = var4_ref_qh.field_p + var4_ref_qh.field_M >> 1;
            var7 = var4_ref_qh.field_a + var4_ref_qh.field_b >> 1;
            var8 = AlphaWidgetContainer.field_F[9] >> 2;
            var9 = AlphaWidgetContainer.field_F[10] >> 2;
            var10_int = AlphaWidgetContainer.field_F[11] >> 2;
            var11 = var10_int * CombatState.field_e[5] + (var8 * CombatState.field_e[3] + CombatState.field_e[4] * var9) >> 14;
            var12 = CombatState.field_e[8] * var10_int + var9 * CombatState.field_e[7] + CombatState.field_e[6] * var8 >> 14;
            var13 = var9 * CombatState.field_e[10] + var8 * CombatState.field_e[9] + CombatState.field_e[11] * var10_int >> 14;
            var2[var3] = var13 * var7 + (var5 * var11 + var6 * var12) >> 16;
          }
          var3Lifetime1 = AlphaWidgetContainer.field_F[9] >> 8;
          var4 = AlphaWidgetContainer.field_F[10] >> 8;
          var5Lifetime1 = AlphaWidgetContainer.field_F[11] >> 8;
          var6Lifetime1 = MouseWheelInput.field_d << 4;
          var7Lifetime1 = 0;
          var8Lifetime1 = MenuTextAndBackdropSupport.sampleFixedPointSine(var6Lifetime1, (byte) 51) >> 8;
          var9Lifetime1 = FixedPointCosineLookup.cosineWithAngleMask(8191, var6Lifetime1) >> 8;
          if (param0 != 439027688) {
            var20 = (String) null;
            SecondaryNodeDequeIterator.rejectNumericEmailDomainSuffix(-29, (String) null);
          }
          if (-1 != RaiderSelectionWidget.field_S &&
            SpriteAnimation.field_h != -1) {
            var8Lifetime1 = -SpriteAnimation.field_h + 240;
            var9Lifetime1 = -128;
            var7Lifetime1 = -320 + RaiderSelectionWidget.field_S;
          }
          var10 = 256.0 / Math.sqrt((double)(var8Lifetime1 * var8Lifetime1 + (var7Lifetime1 * var7Lifetime1 + var9Lifetime1 * var9Lifetime1)));
          var7Lifetime1 = (int)((double)var7Lifetime1 * var10);
          var8Lifetime1 = (int)((double)var8Lifetime1 * var10);
          var9Lifetime1 = (int)((double)var9Lifetime1 * var10);
          var12Lifetime1 = var7Lifetime1 - var3Lifetime1;
          var13Lifetime1 = -var4 + var8Lifetime1;
          var14 = var9Lifetime1 - var5Lifetime1;
          var10Lifetime1 = 256.0 / Math.sqrt((double)(var13Lifetime1 * var13Lifetime1 + var12Lifetime1 * var12Lifetime1 + var14 * var14));
          var14 = (int)((double)var14 * var10Lifetime1);
          var12Lifetime1 = (int)((double)var12Lifetime1 * var10Lifetime1);
          var13Lifetime1 = (int)((double)var13Lifetime1 * var10Lifetime1);
          for (var15 = 0; RaiderRecruitmentScreen.field_w.length > var15; var15++) {
            var16 = 0;
            for (var17_int = 1; var17_int < RaiderRecruitmentScreen.field_w.length; var17_int++) {
              if (var22[var16] < var22[var17_int]) {
                var16 = var17_int;
              }
            }
            var22[var16] = -2147483648;
            var17 = RaiderRecruitmentScreen.field_w[var16];
            PcmOutputWorker.updateStartupLogoPieceTransform(7, var16);
            for (var18 = 0; var18 < 3; var18++) {
              CombatState.field_e[var18] = CombatState.field_e[var18] + MasteryOrbWidget.field_R[var15][var18];
            }
            StrongCacheEntry.projectMeshAndBucketFaces(true, 0, AlphaWidgetContainer.field_F, false, var17, false, CombatState.field_e);
            QuickChatParameterType.drawLitStartupMeshFaces(var13Lifetime1, var8Lifetime1, var7Lifetime1, var14, -106, var12Lifetime1, var9Lifetime1, var17);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1), "id.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_g = null;
        field_c = null;
        field_b = null;
        if (param0 > -73) {
          field_m = (RgbSprite[]) null;
        }
        field_m = null;
        field_i = null;
        field_k = null;
        field_l = null;
        field_f = null;
        field_j = null;
    }

    public final boolean hasNext() {
        return this.nextNode != this.deque.sentinel;
    }

    final static EmailValidationError rejectNumericEmailDomainSuffix(int param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        EmailValidationError stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = DungeonAssault.field_K;
        try {
          var2_int = param1.length();
          if (param0 != -49) {
            SecondaryNodeDequeIterator.drawStartupLogoMeshes(51);
          }
          for (var3 = 0; var2_int > var3; var3++) {
            var4 = param1.charAt(var3);
            if (var4 < 48) {
              return null;
            }
            if (var4 > 57) {
              return null;
            }
          }
          stackIn_12_0 = DungeonWidgetContainer.field_E;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("id.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static void darkenRgbWithSpriteMask(int param0, int param1, byte param2, int param3, int param4, int[] param5, int param6, int param7, int[] param8, int param9) {
        int var12 = 0;
        int var13 = 0;
        int incrementValue$1 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var10_int = 0;
        RuntimeException var10 = null;
        int var11 = 0;
        int var14 = 0;
        var14 = DungeonAssault.field_K;
        try {
          if (param2 <= 86) {
            SecondaryNodeDequeIterator.clearStaticReferences((byte) -84);
          }
          for (var12 = -param3; var12 < 0; var12++) {
            for (var13 = -param7; 0 > var13; var13++) {
              param1 = param5[param6++];
              if (0 != param1 &&
                param1 != 255) {
                var10_int = param8[param0];
                var11 = 255 & param1;
                incrementValue$1 = param0;
                param0++;
                param8[incrementValue$1] = ClientSoundAndTextSupport.bitwiseOr(ChatMessageBuffer.bitwiseAnd(ChatMessageBuffer.bitwiseAnd(65280, var10_int) * var11 >> 8, 65280), ClientSoundAndTextSupport.bitwiseOr(ChatMessageBuffer.bitwiseAnd(ChatMessageBuffer.bitwiseAnd(16711935, var10_int) * var11 >> 8, 16711935), ChatMessageBuffer.bitwiseAnd(var10_int, -16777216)));
              } else {
                param0++;
              }
            }
            param0 = param0 + param9;
            param6 = param6 + param4;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_16_0 = var10;
          stackIn_16_1 = new StringBuilder().append("id.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param9).append(')').toString());
        }
    }

    SecondaryNodeDequeIterator(SecondaryNodeDeque param0) {
        this.lastReturned = null;
        try {
          this.deque = param0;
          this.nextNode = this.deque.sentinel.field_n;
          this.lastReturned = null;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "id.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = "MONSTER";
        field_c = "Names cannot contain consecutive spaces";
        field_g = "Fullscreen mode was cancelled after a delay of 10 seconds. If you were unable to accept fullscreen mode during this time, there may be a problem with your configuration. You could try restarting your browser and trying again.";
        field_b = new long[32];
        field_j = new int[]{};
        field_e = new IntrusiveDeque();
        field_f = "Waiting for music";
    }
}
