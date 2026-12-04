/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogInputState {
    static TextureCoordinateGenerationMode field_b;
    static BitmapFont field_c;
    static int field_a;

    final static boolean readBooleanByte(boolean param0, PacketBuffer param1) {
        String stackIn_10_2 = null;
        try {
          int var2_int = param1.readUnsignedByte(119);
          if (!param0) {
            field_b = (TextureCoordinateGenerationMode) null;
          }
          boolean stackIn_5_0 = !(var2_int != 1);
          boolean var3 = stackIn_5_0;
          boolean stackIn_6_0 = var3;
          return (stackIn_6_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var2;
          StringBuilder stackIn_9_1 = new StringBuilder().append("b.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void clearAccountDialogInputReferences(byte param0) {
        field_c = null;
        field_b = null;
        if (param0 != 28) {
          AccountDialogInputState.pollAccountDialogResult(75, (byte) -109, false, 57);
        }
    }

    final static boolean isAccountInterfaceReady(byte param0) {
        boolean stackIn_7_0 = false;
        if (param0 > -41) {
          return false;
        }
        if (InstrumentPatch.field_p) {
          stackIn_7_0 = true;
        } else {
          if (RadialSelectorWidget.isOfflineEntrySelected(true)) {
            return true;
          }
          stackIn_7_0 = false;
        }
        return stackIn_7_0;
    }

    final static int pollAccountDialogResult(int param0, byte param1, boolean param2, int param3) {
        if (param1 != 72) {
          AccountDialogInputState.clearAccountDialogInputReferences((byte) 89);
          return RadialSelectorPainter.pollAccountDialogInputResult((byte) 92);
        }
        return RadialSelectorPainter.pollAccountDialogInputResult((byte) 92);
    }

    static {
        field_b = new TextureCoordinateGenerationMode();
        field_a = 2;
    }
}
