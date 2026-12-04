/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class TextTemplateBinding {
    static ConnectionStage field_e;
    static SoundEffect field_f;
    TextTemplateBinding field_d;
    String field_g;
    static SpriteAnimation field_c;
    String field_i;
    static String field_b;
    static AwtRasterBuffer field_h;
    static String[] field_a;

    TextTemplateBinding(String param0, String param1, TextTemplateBinding param2) {
        try {
          this.field_g = param0;
          this.field_d = param2;
          this.field_i = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "k.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static String formatGameTimestamp(byte param0, int param1, int param2, int param3) {
        long var4 = 0L;
        String var6 = null;
        String var6Lifetime1;
        long var4Lifetime1;
        if (param0 == -122) {
          var4 = 60000L * ((long)param3 + 16912800L);
          var6 = java.text.DateFormat.getDateTimeInstance(param2, param1).format(new Date(var4));
          return var6;
        }
        TextTemplateBinding.formatGameTimestamp((byte) 65, -82, -76, 109);
        var4Lifetime1 = 60000L * ((long)param3 + 16912800L);
        var6Lifetime1 = java.text.DateFormat.getDateTimeInstance(param2, param1).format(new Date(var4Lifetime1));
        return var6Lifetime1;
    }

    public static void clearStaticReferences(boolean param0) {
        field_f = null;
        field_a = null;
        field_h = null;
        field_c = null;
        field_e = null;
        if (param0) {
          field_b = null;
          return;
        }
        field_e = (ConnectionStage) null;
        field_b = null;
    }

    static {
        field_e = new ConnectionStage();
        field_a = new String[]{null, "Remember that you will need a varied set of raiders: some with good <%sneak> and <%dodge> levels to handle <%traps>, and some with good <%attack> and <%defence> levels to deal with <%monsters>.<br><br><%command>Recruit a party of raiders, then save your stable and exit this page by clicking on the 'Confirm' button at the top-left of the screen.</col>"};
    }
}
