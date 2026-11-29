/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayMode {
    static QuickChatParameterType field_h;
    int field_a;
    int field_j;
    int field_i;
    static MusicTrack[] field_e;
    static String field_f;
    int field_c;
    static int[] field_d;
    static int field_b;
    static PcmSample field_g;

    public static void clearStaticReferences(int param0) {
        field_g = null;
        if (param0 >= -105) {
          return;
        }
        field_d = null;
        field_f = null;
        field_e = null;
        field_h = null;
    }

    final static boolean containsTextOrReverseInNameWithoutUnderscores(byte param0, String param1, String param2) {
        String var3 = null;
        int var4 = 0;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var4 = -38 % ((-19 - param0) / 39);
          param2 = LoginCredentialType.replaceCharacter('_', param2, 1, "");
          var3 = SpriteToggleButton.reverseString(param1, 5);
          stackIn_5_0 = (param2.indexOf(param1) != -1) || (param2.indexOf(var3) != -1);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("hf.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static void openQuitPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          String var3 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              if (param1 >= -5) {
                var3 = (String) null;
                DisplayMode.containsTextOrReverseInNameWithoutUnderscores((byte) 119, (String) null, (String) null);
              }
              var2 = new java.net.URL(param0.getCodeBase(), "quit.ws");
              param0.getAppletContext().showDocument(MarkerSliderPainter.applySessionOverridesToUrl(param0, var2, -5441), "_top");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("hf.A(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_e = new MusicTrack[3];
        field_f = "At the bottom of the screen, there are counters showing how many fleas are currently in the level, and how many you need to save. On some levels, you must save all the fleas; on other levels, only some must be saved.";
        field_h = new QuickChatParameterType(7, 0, 1, 1);
        field_d = new int[40];
    }
}
