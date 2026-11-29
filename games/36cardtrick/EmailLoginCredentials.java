/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailLoginCredentials extends LoginCredentials {
    private String field_d;
    static int field_h;
    static IntrusiveDeque field_e;
    private String field_f;
    static long field_c;
    static QuickChatDynamicCommand field_g;

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 < 123) {
          return;
        }
        field_g = null;
    }

    final void writeCredentials(int param0, PacketBuffer param1) {
        try {
          if (param0 != -1) {
            field_e = (IntrusiveDeque) null;
          }
          param1.writePrefixedString(744825352, this.field_f);
          param1.writeBase38String(this.field_d, 15045);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "jl.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void disposeDialogs(byte param0) {
        if (param0 != 22) {
          return;
        }
        if (null != RankingAndAccountDialogSupport.field_e) {
          RankingAndAccountDialogSupport.field_e.dispose();
        }
        if (null != GameConnectionState.field_g) {
          GameConnectionState.field_g.dispose();
        }
    }

    final LoginCredentialType getCredentialType(byte param0) {
        if (param0 != -24) {
          this.field_d = (String) null;
        }
        return StrongCacheEntry.field_o;
    }

    final static String getDisplayNameFormatError(boolean param0, CharSequence param1, boolean param2) {
        int var6 = 0;
        String stackIn_3_0 = null;
        String stackIn_8_0 = null;
        String stackIn_13_0 = null;
        String stackIn_18_0 = null;
        String stackIn_30_0 = null;
        String stackIn_35_0 = null;
        RuntimeException stackIn_38_0 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = Main.field_T;
        try {
          if (param1 == null) {
            stackIn_3_0 = IntHashTable.field_b;
            return stackIn_3_0;
          }
          var3_int = param1.length();
          if (1 <= var3_int &&
            12 >= var3_int) {
            var4 = LoginCredentials.normalizeAccountName((byte) 116, param1);
            if (var4 != null &&
              var4.length() >= 1) {
              if (!FlatCheckboxRenderer.isAccountNameSeparator((byte) -63, var4.charAt(0)) &&
                !FlatCheckboxRenderer.isAccountNameSeparator((byte) -63, var4.charAt(var4.length() - 1))) {
                var5 = 0;
                if (param0) {
                  EmailLoginCredentials.clearStaticReferences((byte) 94);
                }
                for (var6 = 0; var6 < param1.length(); var6++) {
                  var7 = param1.charAt(var6);
                  if (!FlatCheckboxRenderer.isAccountNameSeparator((byte) -63, (char) var7)) {
                    var5 = 0;
                  } else {
                    var5++;
                  }
                  if (2 <= var5 &&
                    !param2) {
                    stackIn_30_0 = DequeWidgetContainer.field_B;
                    return stackIn_30_0;
                  }
                }
                if (0 >= var5) {
                  return null;
                }
                stackIn_35_0 = AccountRegistrationPanel.field_P;
                return stackIn_35_0;
              }
              stackIn_18_0 = AccountRegistrationPanel.field_P;
              return stackIn_18_0;
            }
            stackIn_13_0 = IntHashTable.field_b;
            return stackIn_13_0;
          }
          stackIn_8_0 = IntHashTable.field_b;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_38_0 = var3;
          stackIn_38_1 = new StringBuilder().append("jl.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param2).append(')').toString());
        }
    }

    EmailLoginCredentials(String param0, String param1) {
        try {
          this.field_d = param1;
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "jl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = 20971555;
        field_g = new QuickChatDynamicCommand(15, 0, 1, 0);
    }
}
