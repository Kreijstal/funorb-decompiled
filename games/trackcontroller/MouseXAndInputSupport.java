/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseXAndInputSupport {
    static int field_c;
    static int mouseX;
    static Sprite[] field_d;
    static int field_a;

    public static void resetStaticState(int param0) {
        field_d = null;
        if (param0 != -1688814815) {
          field_c = -121;
        }
    }

    final static MidiInstrumentPatch loadMusicPatch(int param0, Archive param1, int param2) {
        byte[] var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        Object stackIn_2_0 = null;
        MidiInstrumentPatch stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = param1.getFlatFile(param2, 20095);
          var3 = var4;
          if (var4 == null) {
            stackIn_2_0 = null;
            return (MidiInstrumentPatch) (stackIn_2_0);
          }
          if (param0 > -45) {
            MouseXAndInputSupport.configureClientKeyCodeTable(false);
          }
          stackIn_6_0 = new MidiInstrumentPatch(var4);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("kf.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    final static EmailValidationResult validateEmailDomainLabel(String param0, boolean param1) {
        int var3 = 0;
        int var2_int = 0;
        int var4 = 0;
        int var5 = 0;
        EmailValidationResult stackIn_4_0 = null;
        EmailValidationResult stackIn_8_0 = null;
        EmailValidationResult stackIn_11_0 = null;
        EmailValidationResult stackIn_20_0 = null;
        EmailValidationResult stackIn_24_0 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var5 = TrackController.field_F ? 1 : 0;
        try {
          var2_int = param0.length();
          if (var2_int == 0) {
            stackIn_4_0 = PackedTrackCellDirection.field_j;
            return stackIn_4_0;
          }
          if (var2_int > 63) {
            stackIn_8_0 = LoginMethod.field_c;
            return stackIn_8_0;
          }
          if (!param1) {
            stackIn_11_0 = (EmailValidationResult) null;
            return stackIn_11_0;
          }
          for (var3 = 0; var2_int > var3; var3++) {
            var4 = param0.charAt(var3);
            if (var4 == 45) {
              if (var3 == 0 ||
                -1 + var2_int == var3) {
                stackIn_20_0 = ByteStorage.field_e;
                return stackIn_20_0;
              }
            } else {
              if (-1 == PasswordLengthRules.field_a.indexOf(var4)) {
                stackIn_24_0 = ByteStorage.field_e;
                return stackIn_24_0;
              }
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_29_0 = var2;
          stackIn_29_1 = new StringBuilder().append("kf.E(");
          if (param0 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void showProgressDialogAndSetAction(int param0) {
        CanvasInputAndProgressSupport.showProgressNotice(-635);
        ProxySocketConnector.setPendingAccountAction(param0, (byte) -42);
    }

    final static void configureClientKeyCodeTable(boolean param0) {
        KeyCodeAndFontSupport.field_c[520] = 59;
        KeyCodeAndFontSupport.field_c[222] = 58;
        KeyCodeAndFontSupport.field_c[192] = 28;
        KeyCodeAndFontSupport.field_c[47] = 73;
        if (!param0) {
          KeyCodeAndFontSupport.field_c[61] = 27;
          KeyCodeAndFontSupport.field_c[93] = 43;
          KeyCodeAndFontSupport.field_c[44] = 71;
          KeyCodeAndFontSupport.field_c[59] = 57;
          KeyCodeAndFontSupport.field_c[45] = 26;
          KeyCodeAndFontSupport.field_c[91] = 42;
          KeyCodeAndFontSupport.field_c[92] = 74;
          KeyCodeAndFontSupport.field_c[46] = 72;
          return;
        }
        MouseXAndInputSupport.showProgressDialogAndSetAction(93);
        KeyCodeAndFontSupport.field_c[61] = 27;
        KeyCodeAndFontSupport.field_c[93] = 43;
        KeyCodeAndFontSupport.field_c[44] = 71;
        KeyCodeAndFontSupport.field_c[59] = 57;
        KeyCodeAndFontSupport.field_c[45] = 26;
        KeyCodeAndFontSupport.field_c[91] = 42;
        KeyCodeAndFontSupport.field_c[92] = 74;
        KeyCodeAndFontSupport.field_c[46] = 72;
    }

    static {
        mouseX = 0;
    }
}
