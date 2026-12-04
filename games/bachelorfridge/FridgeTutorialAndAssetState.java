/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class FridgeTutorialAndAssetState extends LobbySpectateAndArchiveState {
    static Sprite field_n;
    static FullscreenNoticeType field_m;
    static UiComponent[] field_l;

    final static void configureLobbyInterfaceResources(int[] param0, int param1, ResourceArchive param2, String[][] param3, byte[] param4, byte[] param5, String[] param6, int param7, ResourceArchive param8, ResourceArchive param9, String[][] param10, Sprite[][] param11, boolean param12, Sprite[][] param13, int param14) {
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var15 = null;
        try {
          AirstrikeAnimation.initializeSharedLobbyInterface(param0, param8, param14, param1 + 1, param5, param9, param12, param2, (int[]) null, param7, (IndexedSprite[]) null, param11, param13, param4, param3, param10, param6);
          if (param1 != -1) {
            field_m = (FullscreenNoticeType) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var15 = decompiledCaughtException;
          stackIn_5_0 = var15;
          stackIn_5_1 = new StringBuilder().append("r.B(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_8_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param3 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param5 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param6 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param9 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param10 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',');
          if (param11 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param12).append(',');
          if (param13 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param14).append(')').toString());
        }
    }

    public static void clearFridgeInstructionSharedImages(int param0) {
        field_m = null;
        field_n = null;
        field_l = null;
        if (param0 != -1) {
          FridgeTutorialAndAssetState.configureLobbyInterfaceResources((int[]) null, -60, (ResourceArchive) null, (String[][]) null, (byte[]) null, (byte[]) null, (String[]) null, 7, (ResourceArchive) null, (ResourceArchive) null, (String[][]) null, (Sprite[][]) null, true, (Sprite[][]) null, 53);
        }
    }

    final static void updateBattleEffectParticles(int param0, int param1, Random param2, IntrusiveDeque param3) {
        int fieldTemp$0 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        BattleEffectParticle var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        var6 = BachelorFridge.field_y;
        try {
          var4 = (BattleEffectParticle) (param3.beginForward((byte) 90));
          while (var4 != null) {
            fieldTemp$0 = var4.field_n + var4.field_h;
            var4.field_n = var4.field_n + var4.field_h;
            if (fieldTemp$0 < 0) {
              var4.unlink(false);
            } else {
              var4.field_l = var4.field_l + var4.field_o;
              DiveBomberAnimation.nextIntBelowBound(50, param2, -2147483648);
            }
            var4 = (BattleEffectParticle) (param3.nextForward(0));
          }
          var5 = 47 / ((-36 - param0) / 62);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_12_0 = var4_ref;
          stackIn_12_1 = new StringBuilder().append("r.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    static {
        field_m = new FullscreenNoticeType();
    }
}
