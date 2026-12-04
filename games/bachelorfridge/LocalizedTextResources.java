/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LocalizedTextResources extends LobbySpectateAndArchiveState {
    static UiComponent field_l;
    static VerticalScrollPane field_m;

    public static void releaseStatics(int param0) {
        field_m = null;
        field_l = null;
        if (param0 != 2753) {
          LocalizedTextResources.releaseStatics(-102);
        }
    }

    final static byte[] readNamedClientText(int param0, String param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 17602) {
            field_l = (UiComponent) null;
          }
          stackIn_3_0 = ManifestFileEntry.field_h.getFileByName((byte) 123, param1, "");
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qba.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
    }
}
