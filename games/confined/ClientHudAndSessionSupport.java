/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientHudAndSessionSupport {
    static PcmSample field_c;
    static String field_b;
    static PlatformTask field_a;

    final static StringBuilder resizeBuilderWithPadding(StringBuilder param0, int param1, int param2, char param3) {
        int var5 = 0;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var6 = 0;
        StringBuilder stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Confined.field_J ? 1 : 0;
        try {
          var4_int = param0.length();
          param0.setLength(param1);
          for (var5 = var4_int; var5 < param1; var5++) {
            param0.setCharAt(var5, param3);
          }
          if (param2 != -1046) {
            ClientHudAndSessionSupport.drawHudIconCount(81, 67, -16, -58, 110);
          }
          stackIn_7_0 = (StringBuilder) (param0);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("ol.E(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void drawHudIconCount(int param0, int param1, int param2, int param3, int param4) {
        if (param1 != 30613) {
          field_b = (String) null;
        }
        TextHotspotBounds.field_t[param3].draw(param0, param4);
        WidgetAppearance.field_a.drawRightAligned(Integer.toString(param2), param0 + 39, 38 + param4, 16777215, -1);
    }

    final static void startLoginScreen(byte param0) {
        int var1 = -89 / ((param0 + 59) / 35);
        if (!WhirlpoolHasher.field_j) {
          throw new IllegalStateException();
        }
        ByteStorage.field_g = true;
        ArchiveAndAccountStartup.openLoginDialog((byte) -113, true);
        IntrusiveNode.field_e = 0;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_c = null;
        if (param0 != 0) {
          field_c = (PcmSample) null;
        }
        field_a = null;
    }

    final static void requestGameModeChange(int param0, byte param1, boolean param2) {
        FieldValidationStatus.field_a = param0;
        DialWidgetRenderer.field_l = param2 ? true : false;
        if (param1 < 84) {
          field_a = (PlatformTask) null;
        }
        BeveledCheckboxRenderer.field_d = true;
    }

    static {
        field_b = "Use the keyboard for your upgrades.";
    }
}
