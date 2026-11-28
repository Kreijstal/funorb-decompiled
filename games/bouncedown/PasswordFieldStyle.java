/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordFieldStyle extends TextFieldStyle {
    static GzipDecompressor field_u;
    static IntrusiveDeque field_v;

    PasswordFieldStyle(int param0) {
        this(FrameTimer.field_a, param0);
    }

    final String resolveDisplayText(boolean param0, UiWidget param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            field_u = (GzipDecompressor) null;
          }
          stackIn_3_0 = Platform.repeatCharacter(param1.field_h.length(), '*', -13810);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("wg.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static boolean hasActiveGameConnection(boolean param0) {
        if (!param0) {
          PasswordFieldStyle.hasActiveGameConnection(false);
          if (NodeHashTableIterator.field_a == null) {
            return false;
          }
          if (CheckboxStyle.field_a.isActiveLoginStage(-80)) {
            return true;
          }
          return false;
        }
        if (NodeHashTableIterator.field_a == null) {
          return false;
        }
        if (CheckboxStyle.field_a.isActiveLoginStage(-80)) {
          return true;
        }
        return false;
    }

    public static void clearStaticReferences(int param0) {
        field_u = null;
        field_v = null;
        if (param0 != 13922) {
          field_u = (GzipDecompressor) null;
        }
    }

    private PasswordFieldStyle(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    static {
        field_u = new GzipDecompressor();
    }
}
