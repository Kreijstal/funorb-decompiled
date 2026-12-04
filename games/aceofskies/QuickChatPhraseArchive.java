/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseArchive {
    private ResourceArchive field_c;
    static int field_b;
    private WeightedObjectCache field_a;
    private ResourceArchive field_d;

    final static int getAccountBooleanReplyLength(int param0) {
        if (param0 != 1) {
          return 11;
        }
        return 1;
    }

    final static boolean openHttpUrlOnWindows(String param0, int param1) {
        String stackIn_23_2 = null;
        Throwable decompiledCaughtException = null;
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          try {
            if (!SystemTaskService.field_f.startsWith("win")) {
              return false;
            }
            if (!param0.startsWith("http://") &&
              !param0.startsWith("https://")) {
              return false;
            }
            String var2 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
            if (param1 != 1) {
              String var5 = (String) null;
              QuickChatPhraseArchive.openHttpUrlOnWindows((String) null, -68);
            }
            int var3 = 0;
            while (true) {
              if (param0.length() <= var3) {
                Runtime.getRuntime().exec("cmd /c start \"j\" \"" + param0 + "\"");
                return true;
              }
              if (-1 != var2.indexOf((int) param0.charAt(var3))) {
                var3++;
                continue;
              }
              break;
            }
            return false;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            Exception var2_ref = (Exception) (Object) decompiledCaughtException;
            return false;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          RuntimeException var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          RuntimeException stackIn_22_0 = var2_ref2;
          StringBuilder stackIn_22_1 = new StringBuilder().append("km.B(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
        }
    }

    final QuickChatPhraseDefinition getQuickChatPhrase(int param0, int param1) {
        byte[] var5;
        QuickChatPhraseDefinition var3 = (QuickChatPhraseDefinition) (this.field_a.getCachedValue((long)param0, -94));
        int var4 = -15 / ((36 - param1) / 45);
        if (var3 != null) {
          return var3;
        }
        if (param0 >= 32768) {
          var5 = this.field_c.getFile(1, -10470, param0 & 32767);
        } else {
          var5 = this.field_d.getFile(1, -10470, param0);
        }
        QuickChatPhraseDefinition var3Lifetime1 = new QuickChatPhraseDefinition();
        if (var5 != null) {
          var3Lifetime1.decodePhraseDefinition((byte) 111, new PacketBuffer(var5));
        }
        if (param0 >= 32768) {
          var3Lifetime1.markExtendedResponseIds(true);
        }
        this.field_a.putUnitWeightValue((long)param0, var3Lifetime1, -105);
        return var3Lifetime1;
    }

    private QuickChatPhraseArchive() throws Throwable {
        throw new Error();
    }

    static {
    }
}
