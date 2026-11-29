/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LanguageLoadingAndAchievementSupport {
    static String[] field_a;
    static String field_c;
    static int field_b;

    final static void advanceBackgroundAnimation(int param0) {
        int var1 = 0;
        int var2 = Transmogrify.field_A ? 1 : 0;
        int var1Lifetime1;
        int var1Lifetime2;
        int var1Lifetime3;
        int var1Lifetime4;
        int var1Lifetime1Lifetime1;
        int var1Lifetime1Lifetime2;
        int var1Lifetime1Lifetime3;
        int var1Lifetime1Lifetime4;
        int var1Lifetime1Lifetime5;
        ResizableModalDialog.field_J = ResizableModalDialog.field_J + 1;
        PasswordValidator.field_m = PasswordValidator.field_m - 1;
        if (ResizableModalDialog.field_J != 10) {
          var1 = 60 % ((-44 - param0) / 35);
          return;
        }
        UpdateHandshakeAndSpriteResources.field_e = ClientConnectionState.field_a;
        ResizableModalDialog.field_J = 0;
        ClientConnectionState.field_a = ClientConnectionState.field_a + 1;
        if (ClientConnectionState.field_a != 1) {
          if (ClientConnectionState.field_a == 4) {
            ClientConnectionState.field_a = 0;
            var1Lifetime1 = 60 % ((-44 - param0) / 35);
            return;
          }
          if (9 == ClientConnectionState.field_a) {
            ClientConnectionState.field_a = 0;
            var1Lifetime1Lifetime1 = 60 % ((-44 - param0) / 35);
            return;
          }
          if (ClientConnectionState.field_a == 17) {
            ClientConnectionState.field_a = 0;
            var1Lifetime1Lifetime2 = 60 % ((-44 - param0) / 35);
            return;
          }
          if (ClientConnectionState.field_a == 28) {
            ClientConnectionState.field_a = 0;
            var1Lifetime1Lifetime3 = 60 % ((-44 - param0) / 35);
            return;
          }
          if (StartupMenuSupport.field_c.length == ClientConnectionState.field_a) {
            ClientConnectionState.field_a = 30;
            var1Lifetime1Lifetime4 = 60 % ((-44 - param0) / 35);
            return;
          }
          var1Lifetime1Lifetime5 = 60 % ((-44 - param0) / 35);
          return;
        }
        if (PasswordValidator.field_m > 0) {
          ClientConnectionState.field_a = 0;
          var1Lifetime2 = 60 % ((-44 - param0) / 35);
          return;
        }
        if (WhirlpoolAndFullscreenPrompt.submittedWordCount >= 10) {
          ClientConnectionState.field_a = 0;
          var1Lifetime3 = 60 % ((-44 - param0) / 35);
          return;
        }
        ClientConnectionState.field_a = 9;
        PasswordValidator.field_m = 2250;
        var1Lifetime4 = 60 % ((-44 - param0) / 35);
    }

    final static void writeAchievementSubmission(byte param0, AchievementNotice param1, int param2) {
        int var4 = 0;
        BitPacketBuffer var5 = LoginPanel.field_D;
        var5.writeCipheredByte(false, param2);
        if (param0 != 7) {
          return;
        }
        try {
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(6389, 1);
          var5.writeByte(6389, param1.field_h);
          var5.writeByte(param0 + 6382, param1.field_o);
          var5.writeInt(-106, param1.field_j);
          var5.writeInt(-104, param1.field_i);
          var5.writeInt(-128, param1.field_p);
          var5.writeInt(param0 - 108, param1.field_g);
          var5.appendCrc32(var4, -1323322296);
          var5.backpatchByteLength((byte) -42, var5.position - var4);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ne.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 38 / ((param0 + 6) / 43);
        field_c = null;
        field_a = null;
    }

    static {
        field_c = "Loading languages";
    }
}
