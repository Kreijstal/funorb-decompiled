/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ServiceLookupAndEmailCharacters {
    static PacketBuffer field_c;
    static int[] field_a;
    static String field_b;

    final static String[] splitOnCharacter(int param0, String param1, char param2) {
        int var7 = 0;
        int incrementValue$1 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        String[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        CharSequence var10 = null;
        String[] stackIn_3_0 = null;
        String[] stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = Terraphoenix.field_V;
        try {
          var10 = (CharSequence) ((Object) param1);
          var3_int = TextLayout.countCharacterOccurrences(param2, var10, 124);
          var4 = new String[var3_int + 1];
          var5 = 0;
          var6 = 0;
          if (param0 != 14352) {
            stackIn_3_0 = (String[]) null;
            return stackIn_3_0;
          }
          for (var7 = 0; var3_int > var7; var7++) {
            for (var8 = var6; param2 != param1.charAt(var8); var8++) {
            }
            incrementValue$1 = var5;
            var5++;
            var4[incrementValue$1] = param1.substring(var6, var8);
            var6 = var8 + 1;
          }
          var4[var3_int] = param1.substring(var6);
          stackIn_11_0 = var4;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_14_0 = var3;
          stackIn_14_1 = new StringBuilder().append("nc.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void resetOfflineLoginStage(int param0) {
        if (!ResizableModalDialog.field_R) {
          throw new IllegalStateException();
        }
        PunctuationKeyMappings.field_b = true;
        if (param0 == 0) {
          LoginCredentials.showOfflineLoginDialog(false, (byte) -126);
          ContactListEntry.field_Jb = 0;
          return;
        }
        ServiceLookupRequest var2 = (ServiceLookupRequest) null;
        ServiceLookupAndEmailCharacters.writeServiceLookupRequest((ServiceLookupRequest) null, -19, -66);
        LoginCredentials.showOfflineLoginDialog(false, (byte) -126);
        ContactListEntry.field_Jb = 0;
    }

    final static void writeServiceLookupRequest(ServiceLookupRequest param0, int param1, int param2) {
        BitPacketBuffer var3 = null;
        RuntimeException var3_ref = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = TextFieldValidator.field_l;
          var3.writeCipheredByte(-17410, param2);
          var3.writeByte(param0.field_i, 0);
          var3.writeShort(-1564407352, param0.field_h);
          if (param1 >= 36) {
            return;
          }
          ServiceLookupAndEmailCharacters.clearStaticReferences(78);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("nc.B(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 1) {
          return;
        }
        field_c = null;
        field_b = null;
        field_a = null;
    }

    static {
        field_c = new PacketBuffer(256);
        field_b = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
        field_a = new int[]{1, 3, 0, 2, 1, 0, 0, 3, 2, 2, 2, 2, 2, 3, 3, 3, 5, 4, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 3, 3, 3, 3, 5, 4, 3, 2, 2, 3, 3, 3, 3, 3, 2, 2, 3, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3};
    }
}
