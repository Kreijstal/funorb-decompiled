/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAndNoticeHitTesting {
    static AccountNameEncodingAndStartupState field_c;
    static String field_b;
    static int field_a;

    public static void resetStaticState(byte param0) {
        field_c = null;
        field_b = null;
        if (param0 < 66) {
          field_a = -92;
        }
    }

    final static String normalizeRegistrationPassword(CharSequence param0, int param1) {
        int var4 = 0;
        int var2_int = 0;
        char[] var3 = null;
        int var5 = 0;
        int var6 = 0;
        char[] var7 = null;
        char[] var8 = null;
        String stackIn_23_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var2_int = param0.length();
          if (var2_int > 20) {
            var2_int = 20;
          }
          var8 = new char[var2_int];
          var7 = var8;
          var3 = var7;
          for (var4 = 0; var2_int > var4; var4++) {
            var5 = param0.charAt(var4);
            if (var5 >= 65 &&
              90 >= var5) {
              var3[var4] = (char)(var5 + 32);
            } else if ((var5 < 97 ||
              var5 > 122) &&
              (var5 < 48 ||
              var5 > 57)) {
              var3[var4] = (char)95;
            } else {
              var3[var4] = (char)var5;
            }
          }
          if (param1 != 20) {
            field_b = (String) null;
          }
          stackIn_23_0 = new String(var8);
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_26_0 = var2;
          stackIn_26_1 = new StringBuilder().append("q.B(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean isValidDisplayName(CharSequence param0, boolean param1) {
        RuntimeException var2 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            AccountNameAndNoticeHitTesting.findNoticeActionAt(111, (byte) -112, -29);
          }
          stackIn_3_0 = EditableTextField.hasValidDisplayNameCharacters(false, param0, (byte) 20);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("q.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static int findNoticeActionAt(int param0, byte param1, int param2) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_10_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var8 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var3_int = 0;
          if (param1 != -36) {
            field_c = (AccountNameEncodingAndStartupState) null;
          }
          var4 = ArchiveRequest.field_k;
          while (BoundedRandomAccessFile.field_k.length > var3_int) {
            var5 = ArchiveIndexAndRegistrationSupport.field_a[var3_int];
            if (var5 >= 0) {
              var6 = AccountNameAvailabilityValidator.measureSelectedFontTextWidthWithIntGuard(74, BoundedRandomAccessFile.field_k[var3_int], true);
              var7 = EmailQueryAndPieceConnectionSupport.field_b - (var6 >> 1);
              var4 = var4 + SoundCache.field_a;
              if (ArchiveConnectionSupport.containsPointInRectangle(param1 - 19828, param2, param0, GamePacketBuffer.field_n + (RasterStateSupport.field_b << 1), (BoundedRandomAccessFile.field_h << 1) + var6, -BoundedRandomAccessFile.field_h + var7, var4)) {
                stackIn_10_0 = var5;
                return stackIn_10_0;
              }
              var4 = var4 + (GamePacketBuffer.field_n + SoundCache.field_a + (RasterStateSupport.field_b << 1));
            } else {
              var4 = var4 + WhirlpoolHasher.field_a;
            }
            var3_int++;
          }
          stackIn_15_0 = -1;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var3), "q.C(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_c = new AccountNameEncodingAndStartupState();
        field_b = "Unpacking levels";
        field_a = 0;
    }
}
