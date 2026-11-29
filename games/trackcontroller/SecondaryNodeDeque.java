/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    static ArchiveRequestConnection field_d;
    DualLinkNode sentinel;
    static int field_b;
    static int mouseButton;
    static volatile long field_c;
    static String field_f;

    final DualLinkNode removeFirst(int param0) {
        DualLinkNode var2 = null;
        DualLinkNode var2Lifetime1;
        if (param0 != 65) {
          this.iterator();
          var2 = this.sentinel.field_k;
          if (this.sentinel != var2) {
            var2.unlinkSecondary(param0 - 65);
            return var2;
          }
          return null;
        }
        var2Lifetime1 = this.sentinel.field_k;
        if (this.sentinel != var2Lifetime1) {
          var2Lifetime1.unlinkSecondary(param0 - 65);
          return var2Lifetime1;
        }
        return null;
    }

    final static void updateBrowserNavigationLinks(java.applet.Applet param0, byte param1) {
        try {
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          String var3 = null;
          java.net.URL var4 = null;
          try {
            try {
              if (param1 >= -52) {
                return;
              }
              var4 = param0.getCodeBase();
              var3 = AlternateBase37LoginCredentials.applySessionOverridesToUrl(param0, var4, false).getFile();
              JavaScriptBridge.callWithArguments(param0, new Object[]{"home", var3 + "home.ws"}, 7648, "updatelinks");
              JavaScriptBridge.callWithArguments(param0, new Object[]{"gamelist", var3 + "togamelist.ws"}, 7648, "updatelinks");
              JavaScriptBridge.callWithArguments(param0, new Object[]{"serverlist", var3 + "toserverlist.ws"}, 7648, "updatelinks");
              JavaScriptBridge.callWithArguments(param0, new Object[]{"options", var3 + "options.ws"}, 7648, "updatelinks");
              JavaScriptBridge.callWithArguments(param0, new Object[]{"terms", var3 + "terms.ws"}, 7648, "updatelinks");
              JavaScriptBridge.callWithArguments(param0, new Object[]{"privacy", var3 + "privacy.ws"}, 7648, "updatelinks");
              return;
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref;
            stackIn_8_1 = new StringBuilder().append("rj.D(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw LevelGrid.toClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private SecondaryNodeDeque() throws Throwable {
        throw new Error();
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    final void addLast(DualLinkNode param0, int param1) {
        try {
          if (null != param0.field_j) {
            param0.unlinkSecondary(0);
          }
          param0.field_j = this.sentinel.field_j;
          param0.field_k = this.sentinel;
          param0.field_j.field_k = param0;
          if (param1 != 8466) {
            java.applet.Applet var4 = (java.applet.Applet) null;
            SecondaryNodeDeque.updateBrowserNavigationLinks((java.applet.Applet) null, (byte) -6);
          }
          param0.field_k.field_j = param0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "rj.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        field_f = null;
        if (param0 != 59) {
          mouseButton = -62;
          field_d = null;
          return;
        }
        field_d = null;
    }

    final static boolean isAsciiLetter(char param0, int param1) {
        if (param1 != 122) {
          SecondaryNodeDeque.resetStaticState((byte) -18);
          if (param0 < 65) {
            if (param0 < 97) {
              return false;
            }
            if (param0 <= 122) {
              return true;
            }
            return false;
          }
          if (param0 <= 90) {
            return true;
          }
          if (param0 < 97) {
            return false;
          }
          if (param0 <= 122) {
            return true;
          }
          return false;
        }
        if (param0 >= 65) {
          if (param0 <= 90) {
            return true;
          }
          if (param0 < 97) {
            return false;
          }
          if (param0 <= 122) {
            return true;
          }
          return false;
        }
        if (param0 < 97) {
          return false;
        }
        if (param0 <= 122) {
          return true;
        }
        return false;
    }

    static {
        field_c = 0L;
        mouseButton = 0;
        field_f = "Unpacking levels";
    }
}
