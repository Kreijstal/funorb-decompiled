/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BrowserCookieSupport {
    static int field_a;
    static int[] field_b;
    static boolean field_c;
    static int[][] field_d;

    final static String decodeCp1252Bytes(int param0, byte[] param1) {
        RuntimeException var2 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 0) {
            stackIn_4_0 = SecondaryNodeDeque.decodeCp1252String((byte) -114, param1, param1.length, 0);
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ll.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void initializeHighscoreMenuSelection(byte param0, boolean param1) {
        ProgressSubmission.field_q = 0;
        ProgressSubmission.field_p = ByteStorage.field_c;
        ClientException.field_e = 0;
        ArchiveProvider.field_d = 0;
        ProgressMessageDialog.field_ob = new QuickChatMenu(2);
        if (param0 == 49) {
          ProgressMessageDialog.field_ob.initializeMenuSelection(-1, param1, MembershipMenuHelpers.findMembershipButtonAt(param0 + 10423, DisplayMode.field_j, MouseWheelInput.field_b), param0 - 134);
          return;
        }
    }

    public static void clearMenuLayoutReferences(int param0) {
        field_d = (int[][]) null;
        field_b = null;
        if (param0 != 1000) {
          BrowserCookieSupport.initializeHighscoreMenuSelection((byte) -104, false);
        }
    }

    final static void writeBrowserCookie(String param0, long param1, byte param2, java.applet.Applet param3, String param4) {
        try {
          RuntimeException stackIn_9_0 = null;
          StringBuilder stackIn_9_1 = null;
          String stackIn_10_2 = null;
          StringBuilder stackIn_12_1 = null;
          String stackIn_13_2 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          String var8Lifetime1;
          String var8Lifetime2;
          String var8Lifetime3;
          String var8Lifetime4;
          try {
            try {
              var9 = param3.getParameter("cookiehost");
              var8 = var9;
              var8Lifetime1 = var9;
              var7 = 27 % ((param2 - 35) / 56);
              var10 = param4 + "=" + param0 + "; version=1; path=/; domain=" + var9;
              var8Lifetime2 = var10;
              var8Lifetime3 = var10;
              if (param1 >= 0L) {
                var8Lifetime4 = var10 + "; Expires=" + WeightedCacheEntry.formatCookieExpiryDate(1000L * param1 + BrowserCookieSupport.correctedCurrentTimeMillis(1000), -1) + "; Max-Age=" + param1;
              } else {
                var8Lifetime4 = var10 + "; Discard;";
              }
              JavaScriptBridge.evaluate(param3, 13162, "document.cookie=\"" + var8Lifetime4 + "\"");
              return;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = decompiledCaughtException;
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_9_0 = var6_ref;
            stackIn_9_1 = new StringBuilder().append("ll.B(");
            if (param0 == null) {
              stackIn_10_2 = "null";
            } else {
              stackIn_10_2 = "{...}";
            }
            stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_13_2 = "null";
            } else {
              stackIn_13_2 = "{...}";
            }
            stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
            if (param4 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        long var1 = System.currentTimeMillis();
        if (var1 < MusicPatchNode.field_n) {
          HighscorePlayerEntry.field_i = HighscorePlayerEntry.field_i + (MusicPatchNode.field_n - var1);
          if (param0 != 1000) {
            BrowserCookieSupport.correctedCurrentTimeMillis(101);
            MusicPatchNode.field_n = var1;
            return var1 + HighscorePlayerEntry.field_i;
          }
          MusicPatchNode.field_n = var1;
          return var1 + HighscorePlayerEntry.field_i;
        }
        if (param0 == 1000) {
          MusicPatchNode.field_n = var1;
          return var1 + HighscorePlayerEntry.field_i;
        }
        BrowserCookieSupport.correctedCurrentTimeMillis(101);
        MusicPatchNode.field_n = var1;
        return var1 + HighscorePlayerEntry.field_i;
    }

    static {
        field_a = -1;
        field_c = true;
        field_b = new int[128];
    }
}
