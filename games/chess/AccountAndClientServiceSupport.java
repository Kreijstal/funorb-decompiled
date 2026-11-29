/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountAndClientServiceSupport {
    static String[][] field_b;
    static LobbyWidget field_c;
    static String field_a;

    final static int pollArchiveServices(byte param0) {
        int var1 = -116 % ((param0 - 50) / 52);
        FullscreenStatusDialog.field_fb.pollArchiveSources(32130);
        if (!IntHashTable.field_c.pollNetwork(-31259)) {
          return AccountAndArchiveBootstrapSupport.pollArchiveNetworkConnection(32288);
        }
        return 0;
    }

    final static void serviceAudioOutputs(int param0) {
        AccountNameCheck.field_d.serviceOutput();
        if (param0 != -49) {
          field_b = (String[][]) null;
          SingleChildWidgetContainer.field_F.serviceOutput();
          return;
        }
        SingleChildWidgetContainer.field_F.serviceOutput();
    }

    final static AccountNameCheck createAccountNameCheck(boolean param0, String param1) {
        RuntimeException var2 = null;
        AccountNameCheck stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            AccountAndClientServiceSupport.writeSpectateTableRequest(119, (byte) 66, 35);
          }
          stackIn_3_0 = new AccountNameCheck(param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("la.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        field_b = (String[][]) null;
        int var1 = 48 / ((-6 - param0) / 36);
    }

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    final static void writeSpectateTableRequest(int param0, byte param1, int param2) {
        BitPacketBuffer var3 = EditableTextField.field_U;
        var3.writeCipheredByte(param0, -103);
        var3.writeByte(3, (byte) 47);
        int var4 = 11 % ((75 - param1) / 50);
        var3.writeByte(10, (byte) -112);
        var3.writeShort(param2, 87);
    }

    final static boolean isAsciiLetterOrDigit(int param0, char param1) {
        boolean stackIn_28_0 = false;
        boolean stackIn_50_0 = false;
        boolean stackIn_64_0 = false;
        if (param0 != 0) {
          AccountAndClientServiceSupport.pollArchiveServices((byte) -24);
          if (param1 < 48) {
            if (param1 >= 65 &&
              param1 <= 90) {
              return true;
            }
            if (param1 < 97) {
              return false;
            }
            if (param1 > 122) {
              return false;
            }
            return true;
          }
          if (param1 <= 57) {
            return true;
          }
          if (param1 < 65) {
            if (param1 < 97) {
              return false;
            }
            if (param1 <= 122) {
              return true;
            }
            return false;
          }
          if (param1 <= 90) {
            return true;
          }
          stackIn_28_0 = (param1 >= 97) && (param1 <= 122);
          return stackIn_28_0;
        }
        if (param1 < 48) {
          if (param1 < 65) {
            if (param1 < 97) {
              return false;
            }
            if (param1 > 122) {
              return false;
            }
            return true;
          }
          if (param1 <= 90) {
            return true;
          }
          stackIn_64_0 = (param1 >= 97) && (param1 <= 122);
          return stackIn_64_0;
        }
        if (param1 <= 57) {
          return true;
        }
        if (param1 < 65) {
          if (param1 < 97) {
            return false;
          }
          if (param1 > 122) {
            return false;
          }
          return true;
        }
        if (param1 <= 90) {
          return true;
        }
        stackIn_50_0 = (param1 >= 97) && (param1 <= 122);
        return stackIn_50_0;
    }

    static {
        field_a = "By clicking Create, you agree to the <%0><hotspot=0>Terms of Use</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
    }
}
