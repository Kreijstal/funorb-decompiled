/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAndChatSupport {
    static PlatformTaskDispatcher field_c;
    static GameMenuDialog field_d;
    static String field_a;
    static String field_b;

    final static boolean permitsLoginFormSubmission(int param0) {
        if (param0 != -13613) {
          field_d = (GameMenuDialog) null;
        }
        return IntrusiveNode.field_f;
    }

    final static String normalizeAccountName(int param0, CharSequence param1) {
        int var6 = 0;
        StringBuilder discarded$0 = null;
        Object stackIn_16_0 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        StringBuilder var5 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = Confined.field_J ? 1 : 0;
        try {
          if (param1 == null) {
            return null;
          }
          var2_int = param0;
          var3 = param1.length();
          while (var3 > var2_int) {
            if (KeyboardInput.isAccountNameSeparator(175, param1.charAt(var2_int))) {
              var2_int++;
              continue;
            }
            break;
          }
          while (var3 > var2_int) {
            if (KeyboardInput.isAccountNameSeparator(param0 + 175, param1.charAt(-1 + var3))) {
              var3--;
              continue;
            }
            break;
          }
          var4 = -var2_int + var3;
          if (var4 < 1) {
            return null;
          }
          if (var4 > 12) {
            stackIn_16_0 = null;
            return (String) (stackIn_16_0);
          }
          var5 = new StringBuilder(var4);
          for (var6 = var2_int; var6 < var3; var6++) {
            var7 = param1.charAt(var6);
            if (DequeCursor.isAllowedPlayerNameCharacter((byte) -37, (char) var7)) {
              var8 = NetworkGameClient.normalizeAccountNameCharacter((char) var7, (byte) -98);
              if (var8 != 0) {
                discarded$0 = var5.append((char) var8);
              }
            }
          }
          if (var5.length() != 0) {
            return var5.toString();
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_29_0 = var2;
          stackIn_29_1 = new StringBuilder().append("hh.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(')').toString());
        }
    }

    final static void appendBoundedChatHistory(IncomingChatMessage param0, int param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var4 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        int var6 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var6 = Confined.field_J ? 1 : 0;
        try {
          for (var2_int = 0; var2_int < 3; var2_int++) {
            ProgressDialog.field_lb[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; SolidFrameFactory.field_a > var2_intLifetime1; var2_intLifetime1++) {
            if (~param0.field_a == ~ParticleCloud.field_R[var2_intLifetime1].field_a) {
              dupTemp$3 = ParticleCloud.field_R[var2_intLifetime1].getChatVisibilityClass(-79);
              ProgressDialog.field_lb[dupTemp$3] = ProgressDialog.field_lb[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param0.getChatVisibilityClass(80);
          ProgressDialog.field_lb[dupTemp$0] = ProgressDialog.field_lb[dupTemp$0] + 1;
          var3 = -16 / ((4 - param1) / 48);
          var2_intLifetime2 = 0;
          for (var4 = 0; var4 < SolidFrameFactory.field_a; var4++) {
            boolean decompiledFrameRemainder0 = true;
            if (param0.field_a == ParticleCloud.field_R[var4].field_a) {
              var5 = ParticleCloud.field_R[var4].getChatVisibilityClass(-97);
              if (HudMessagesAndGuestAction.field_b < ProgressDialog.field_lb[var5]) {
                ProgressDialog.field_lb[var5] = ProgressDialog.field_lb[var5] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              ParticleCloud.field_R[incrementValue$2] = ParticleCloud.field_R[var4];
            }
          }
          SolidFrameFactory.field_a = var2_intLifetime2;
          fieldTemp$1 = SolidFrameFactory.field_a;
          SolidFrameFactory.field_a = SolidFrameFactory.field_a + 1;
          ParticleCloud.field_R[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_23_0 = var2;
          stackIn_23_1 = new StringBuilder().append("hh.B(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        field_d = null;
        if (param0 > -77) {
          field_d = (GameMenuDialog) null;
        }
    }

    final static DisplayMode[] enumerateDisplayModes(PlatformTaskDispatcher param0, int param1) {
        int var5 = 0;
        DisplayMode[] stackIn_4_0 = null;
        DisplayMode[] stackIn_13_0 = null;
        DisplayMode[] stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int[] var3 = null;
        DisplayMode[] var4 = null;
        DisplayMode var6 = null;
        int var7 = 0;
        PlatformTask var8 = null;
        int[] var9 = null;
        int[] var10 = null;
        var7 = Confined.field_J ? 1 : 0;
        try {
          if (!param0.isFullscreenAvailable(-123)) {
            stackIn_4_0 = new DisplayMode[]{};
            return stackIn_4_0;
          }
          if (param1 <= 65) {
            AccountNameAndChatSupport.clearStaticReferences((byte) -108);
          }
          var8 = param0.requestDisplayModes(5);
          while (var8.status == 0) {
            GameEffectAndFrameSupport.sleepMillis(1, 10L);
          }
          if (var8.status == 2) {
            stackIn_13_0 = new DisplayMode[]{};
            return stackIn_13_0;
          }
          var10 = (int[]) (var8.result);
          var9 = var10;
          var3 = var9;
          var4 = new DisplayMode[var10.length >> 2];
          for (var5 = 0; var4.length > var5; var5++) {
            var6 = new DisplayMode();
            var4[var5] = var6;
            var6.field_j = var3[var5 << 2];
            var6.field_c = var3[1 + (var5 << 2)];
            var6.field_h = var3[(var5 << 2) + 2];
            var6.field_k = var3[(var5 << 2) + 3];
          }
          stackIn_18_0 = var4;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_21_0 = var2;
          stackIn_21_1 = new StringBuilder().append("hh.C(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_a = "Orb points: ";
        field_b = "Achievements";
    }
}
