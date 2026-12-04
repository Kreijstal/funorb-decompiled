/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaidRankingsRequest extends IntrusiveNode {
    int field_i;
    int field_j;
    static QuickChatParameterType field_l;
    static int field_p;
    static String field_o;
    static String[] field_k;
    static int field_m;
    static String field_n;

    public static void clearDeclaredStaticReferences(int param0) {
        field_k = null;
        field_l = null;
        field_n = null;
        if (param0 < 104) {
          return;
        }
        field_o = null;
    }

    final static MouseWheelInput createMouseWheelInput(byte param0) {
        try {
          Throwable var1 = null;
          MouseWheelInput stackIn_3_0 = null;
          Throwable decompiledCaughtException = null;
          if (param0 <= 83) {
            field_l = (QuickChatParameterType) null;
          }
          try {
            stackIn_3_0 = (MouseWheelInput) (Class.forName("MouseWheelHandler").newInstance());
            return stackIn_3_0;
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = decompiledCaughtException;
            return null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private RaidRankingsRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_l = new QuickChatParameterType(12, 0, 1, 0);
        field_p = 0;
        field_k = new String[]{"Fickle", "The <%0> will allow himself to be bound only to the greatest souls. Should you prove your inadequacy by failing any raid, he will abandon you and advance the power of chaos with one of your more worthy rivals."};
        field_n = "Dodge";
        field_o = "Return to the main menu without saving changes";
    }
}
