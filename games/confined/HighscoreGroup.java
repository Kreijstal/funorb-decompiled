/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class HighscoreGroup {
    String field_g;
    String field_b;
    static int field_e;
    boolean field_a;
    static int[] field_f;
    static String[] field_d;
    static int[] field_c;

    public static void clearChatSupportStatics(int param0) {
        if (param0 == 11) {
          field_d = null;
          field_c = null;
          field_f = null;
          return;
        }
        String var2 = (String) null;
        HighscoreGroup.readLocalizedMenuTextBytes((String) null, (byte) -33);
        field_d = null;
        field_c = null;
        field_f = null;
    }

    final static byte[] readLocalizedMenuTextBytes(String param0, byte param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < 15) {
            field_d = (String[]) null;
          }
          stackIn_3_0 = MouseInput.field_a.getFileByName(125, "", param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ha.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static String formatCookieExpiryDate(long param0, int param1) {
        FrameTimer.field_c.setTime(new Date(param0));
        int var3 = FrameTimer.field_c.get(7);
        int var4 = FrameTimer.field_c.get(5);
        int var5 = FrameTimer.field_c.get(2);
        int var6 = FrameTimer.field_c.get(1);
        int var7 = FrameTimer.field_c.get(11);
        int var8 = FrameTimer.field_c.get(12);
        int var9 = FrameTimer.field_c.get(param1);
        return TextHotspotBounds.field_p[-1 + var3] + ", " + var4 / 10 + var4 % 10 + "-" + DynamicLight.field_s[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var8 / 10 + var8 % 10 + ":" + var9 / 10 + var9 % 10 + " GMT";
    }

    static {
        field_d = new String[]{"Move back to the previous menu level.", "Return to the top level of the menu.", "Auto-respond to the last thing in your chat window.", "Open the Quick Chat menu.", "Repeat the last thing you said.", "Close the Quick Chat menu."};
        field_f = new int[]{10, 1, 1};
        field_c = new int[4];
    }
}
