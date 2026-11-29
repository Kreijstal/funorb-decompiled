/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginInterfaceSupport {
    static String field_b;
    static BitmapFont field_c;
    static String field_a;

    final static void initializeLoginInterface(int param0) {
        StartupLogoMesh.field_i = VertexNormal.getDefaultWidgetTheme(-20);
        IsaacRandom.field_d = new ModalDialogHost();
        LoginHandshakeStage.showLoginPanel(true, true, param0);
    }

    final static void handleRankingAcknowledgement(int param0) {
        PendingRankingRequest var1 = (PendingRankingRequest) (ByteStorage.field_c.beginForward(-103));
        if (var1 == null) {
          IntrusiveDeque.closeGameSocket(-2290);
          return;
        }
        CipheredBitPacketBuffer var2 = EditableTextField.field_N;
        var2.readInt(false);
        var2.readInt(false);
        var2.readInt(false);
        var2.readInt(false);
        if (param0 == 25214) {
          var1.unlink(param0 - 25194);
          return;
        }
        field_c = (BitmapFont) null;
        var1.unlink(param0 - 25194);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 2) {
          return;
        }
        field_c = null;
        field_b = null;
        field_a = null;
    }

    final static String getAlternativeButtonPromptPrefix(boolean param0, boolean param1, byte param2, boolean param3) {
        int var5 = 0;
        int var4 = 0;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        if (param3) {
          var4 += 4;
          if (param0) {
            var4 += 2;
          }
          if (param1) {
            var4++;
            var5 = -101 % ((25 - param2) / 39);
            return KeyboardMappingSupport.field_a[var4];
          }
          var5Lifetime3 = -101 % ((25 - param2) / 39);
          return KeyboardMappingSupport.field_a[var4];
        }
        if (param0) {
          var4 += 2;
        }
        if (!param1) {
          var5Lifetime1 = -101 % ((25 - param2) / 39);
          return KeyboardMappingSupport.field_a[var4];
        }
        var4++;
        var5Lifetime2 = -101 % ((25 - param2) / 39);
        return KeyboardMappingSupport.field_a[var4];
    }

    static {
        field_a = "Ship shield";
        field_b = "This password contains repeated characters, and would be easy to guess";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static String getAlternativeButtonPromptPrefixWithIntGuard(boolean param0, boolean param1, int param2, boolean param3) {
        int var5 = 0;
        int var4 = 0;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        if (param3) {
          var4 += 4;
          if (param0) {
            var4 += 2;
          }
          if (param1) {
            var4++;
            var5 = -101 % ((25 - param2) / 39);
            return KeyboardMappingSupport.field_a[var4];
          }
          var5Lifetime3 = -101 % ((25 - param2) / 39);
          return KeyboardMappingSupport.field_a[var4];
        }
        if (param0) {
          var4 += 2;
        }
        if (!param1) {
          var5Lifetime1 = -101 % ((25 - param2) / 39);
          return KeyboardMappingSupport.field_a[var4];
        }
        var4++;
        var5Lifetime2 = -101 % ((25 - param2) / 39);
        return KeyboardMappingSupport.field_a[var4];
    }
}
