/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntHashTable {
    static String field_d;
    private int[] field_a;
    static AccountCreationStage field_e;
    static boolean field_f;
    static RgbSprite field_b;
    static char[][] field_c;

    final static void openLoginDialog(boolean param0, boolean param1, String param2, int param3) {
        QuickChatParameterType.resetLoginDialogState(-55);
        if (param3 != -22175) {
          return;
        }
        try {
          AccountDialogState.field_a.closeAllDialogs(param3 ^ 22250);
          ClientMusicAndChatSupport.field_b = new LoginPanel(OutlinedTextPainter.field_s, (String) null, MouseWheelInput.field_d, param1, param0);
          AccountCreationStage.field_a = new StandardContentDialog(AccountDialogState.field_a, ClientMusicAndChatSupport.field_b);
          AccountDialogState.field_a.showDialog(AccountCreationStage.field_a, (byte) -35);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "fl.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void preloadStartupLogoAudio(byte param0, ResourceArchive param1) {
        VorbisSample var2 = null;
        try {
          if (param0 < 90) {
            ResourceArchive var3 = (ResourceArchive) null;
            IntHashTable.preloadStartupLogoAudio((byte) 103, (ResourceArchive) null);
          }
          VorbisSample.decodeSetup(param1.getFileByName(0, "", "headers.packvorbis"));
          var2 = VorbisSample.loadByName(param1, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "fl.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_c = (char[][]) null;
        field_b = null;
        if (param0 != 26113) {
          return;
        }
        field_d = null;
    }

    final int findIndex(int param0, byte param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = fleas.field_A ? 1 : 0;
        var3 = (this.field_a.length >> 1) - 1;
        if (param1 <= 114) {
          this.findIndex(82, (byte) 96);
        }
        var4 = param0 & var3;
        while (true) {
          var5 = this.field_a[1 + var4 + var4];
          if (var5 == -1) {
            return -1;
          }
          if (param0 == this.field_a[var4 + var4]) {
            return var5;
          }
          var4 = var3 & 1 + var4;
        }
    }

    IntHashTable(int[] param0) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3Lifetime1;
        try {
          var2_int = 1;
          while (var2_int <= (param0.length >> 1) + param0.length) {
            var2_int = var2_int << 1;
          }
          this.field_a = new int[var2_int + var2_int];
          for (var3 = 0; var3 < var2_int + var2_int; var3++) {
            this.field_a[var3] = -1;
          }
          for (var3Lifetime1 = 0; var3Lifetime1 < param0.length; var3Lifetime1++) {
            var4 = param0[var3Lifetime1] & -1 + var2_int;
            while (this.field_a[1 + (var4 + var4)] != -1) {
              var4 = 1 + var4 & -1 + var2_int;
            }
            this.field_a[var4 + var4] = param0[var3Lifetime1];
            this.field_a[var4 + var4 + 1] = var3Lifetime1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("fl.<init>(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
        field_d = "<%0>The entrance:<%1> the fleas will fall from the bottom of this after a short delay at the start of each level.";
        field_e = new AccountCreationStage();
        field_f = true;
        field_c = new char[40][21];
    }
}
