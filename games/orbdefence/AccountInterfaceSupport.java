/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountInterfaceSupport {
    static IntrusiveDeque field_a;
    static RgbSprite[] field_f;
    static int field_h;
    static String field_d;
    static int field_g;
    static volatile int field_c;
    static StagedArchiveLoader field_b;
    static int[] field_e;

    final static String getDiscardResultsPromptPrefix(boolean param0, boolean param1, boolean param2, int param3) {
        int var4 = 0;
        if (param1) {
          var4 += 4;
        }
        if (param2) {
          var4 += 2;
        }
        if (param3 != 30775) {
          AccountInterfaceSupport.getDiscardResultsPromptPrefix(false, false, false, -6);
        }
        if (param0) {
          var4++;
        }
        return InteractiveWidget.field_E[var4];
    }

    public static void resetStaticState(byte param0) {
        field_e = null;
        field_a = null;
        field_b = null;
        if (param0 != -30) {
          field_c = 11;
        }
        field_f = null;
        field_d = null;
    }

    final static void initializeAccountInterface(int param0) {
        WidgetThemeState.field_a = DefaultWidgetThemeSupport.getDefaultWidgetTheme(0);
        AccountModalState.field_d = new ModalDialogHost();
        int var1 = 113 / ((param0 - 25) / 55);
        ArchiveRequest.showLoginDialogWithOptions(-118, true, true);
    }

    final static int computeCrc32(int param0, byte[] param1, int param2, int param3) {
        int var5 = 0;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var6 = 0;
        int stackIn_3_0 = 0;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = OrbDefence.field_D ? 1 : 0;
        try {
          if (param3 != 0) {
            stackIn_3_0 = 4;
            return stackIn_3_0;
          }
          var4_int = -1;
          for (var5 = param0; var5 < param2; var5++) {
            var4_int = var4_int >>> 8 ^ EditableTextField.field_O[255 & (var4_int ^ param1[var5])];
          }
          var4_int = ~var4_int;
          stackIn_8_0 = var4_int;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("sd.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void completeAccountNameCheck(boolean param0, int param1) {
        RichTextLayout.field_u.completeValidation(param0, (byte) -89);
        if (param1 <= 15) {
          AccountInterfaceSupport.resetStaticState((byte) 74);
        }
    }

    static {
        field_a = new IntrusiveDeque();
        field_d = "Damage";
        field_g = 0;
        field_e = new int[8192];
        field_c = 0;
    }
}
