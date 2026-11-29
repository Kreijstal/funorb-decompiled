/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class RememberedLoginMethod {
    static java.util.zip.CRC32 field_e;
    private String field_f;
    static String field_a;
    static String field_b;
    static int field_d;
    static String field_c;

    final void rememberLoginMethod(java.applet.Applet param0, byte param1) {
        try {
          TunnelStarfield.writeBrowserCookie(126, param0, 31536000L, this.field_f, "jagex-last-login-method");
          if (param1 != 49) {
            field_e = (java.util.zip.CRC32) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "al.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean matchesLoginMethodToken(String param0, int param1) {
        RuntimeException var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -5851) {
            field_a = (String) null;
          }
          stackIn_3_0 = this.field_f.equals(param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("al.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static String getVisibleTooltipText(byte param0) {
        int var1 = -81 % ((21 - param0) / 63);
        if (DampedProjectile.field_R) {
          return null;
        }
        if (UiTheme.field_t > LightningArc.field_qb) {
          return null;
        }
        if (!(LightningArc.field_qb >= UiTheme.field_t + LightningArc.field_nb)) {
          return DefaultTextWidgetRenderer.field_o;
        }
        return null;
    }

    RememberedLoginMethod(String param0) {
        try {
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "al.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 > 9) {
          field_c = null;
          field_a = null;
          field_b = null;
          return;
        }
        field_e = (java.util.zip.CRC32) null;
        field_c = null;
        field_a = null;
        field_b = null;
    }

    static {
        field_b = "Good old-fashioned physical#explosives, these missiles can#add an edge to your attack.";
        field_a = "Yes";
        field_e = new java.util.zip.CRC32();
        field_c = "Quit to website";
    }
}
