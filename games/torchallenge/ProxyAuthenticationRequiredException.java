/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static int[] field_b;
    static volatile int mouseX;
    static int[] field_d;
    static int[] field_a;

    final static void submitRegistrationLogin(int param0) {
        SocketArchiveNetworkClient.setLoginCredentialsAndContinue(-128, true, GameKeyHandler.field_d, PacketBuffer.field_j);
        int var1 = 25 / ((param0 + 28) / 48);
        HighscoreQuery.field_C = true;
    }

    final static void resetTowerRunState(byte param0) {
        int var1_int = 0;
        int var2 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != 71) {
            field_a = (int[]) null;
          }
          if (null == ProgressMessageDialog.field_pb) {
            ProgressMessageDialog.field_pb = new boolean[5];
          }
          for (var1_int = 0; var1_int < 5; var1_int++) {
            AssetAndAccountSupport.field_d[var1_int] = -1;
            ProgressMessageDialog.field_pb[var1_int] = false;
          }
          ReflectionCheckRequest.field_m = false;
          TowerEntityRenderState.field_f = false;
          EmailValidationError.field_a = 0;
          CollectedSealAndAchievementState.field_d = false;
          ContactEntry.field_lb = 0;
          LevelProgressAndHelpState.field_a = 0;
          GuestPlayConfirmationForm.resetLevelSimulationState(param0 ^ 55);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "bj.B(" + param0 + ')');
        }
    }

    final static void queueQuitToWebsiteAction(boolean param0) {
        TextFieldFrameRenderer.setPendingAccountDialogAction(param0, 17);
    }

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        int var1 = 30 % ((param0 - 17) / 50);
        field_a = null;
        field_d = null;
    }

    final static int computeTowerStereoPan(int param0, boolean param1, int param2, int param3, int param4) {
        int stackIn_3_0 = 0;
        int stackIn_17_0 = 0;
        int stackIn_20_0 = 0;
        int stackIn_23_0 = 0;
        int stackIn_30_0 = 0;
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
        int var7Lifetime1;
        int var9Lifetime1;
        var12 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1) {
            stackIn_3_0 = -82;
            return stackIn_3_0;
          }
          var5_int = -param0 + param4;
          var6 = -param2 + param3;
          var7 = 0;
          var8 = 1;
          if (var5_int < 0) {
            var8 = -1;
            var5_int = -var5_int;
          }
          var9 = 0;
          if (var5_int > 32) {
            var9Lifetime1 = -var8;
          } else {
            var9Lifetime1 = var8;
          }
          if (var6 < 0) {
            var6 = -var6;
          }
          if (var5_int >= 32) {
            var5_int = -var5_int + 64;
          }
          if (var5_int > 64) {
            stackIn_17_0 = -1;
            return stackIn_17_0;
          }
          if (var5_int > 16) {
            stackIn_20_0 = -1;
            return stackIn_20_0;
          }
          if (var6 * 64 > 240) {
            stackIn_23_0 = -1;
            return stackIn_23_0;
          }
          var10 = var5_int * var5_int;
          var11 = 0;
          while (var10 > 0) {
            var11++;
            var10 = var10 >> 1;
          }
          var7Lifetime1 = -var11 + 9;
          var7Lifetime1 = var7Lifetime1 << 7;
          if (var9Lifetime1 > 0) {
            var7Lifetime1 = -var7Lifetime1 + 256;
          }
          stackIn_30_0 = var7Lifetime1;
          return stackIn_30_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var5), "bj.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        mouseX = -1;
        field_d = new int[]{28, 26, 24, 22, 20};
        field_a = new int[]{0, 5, 10};
    }
}
