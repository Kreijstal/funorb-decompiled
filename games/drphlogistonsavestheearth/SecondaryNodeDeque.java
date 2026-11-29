/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    static int field_c;
    static int field_e;
    DualLinkNode sentinel;
    static String field_a;
    static int field_d;

    final static void increaseSoundEffectsVolume(byte param0) {
        if (70 > field_e) {
          PendingReflectionCheck.setSoundEffectsVolume(field_e + 10, (byte) 24);
          if (param0 != 34) {
            field_a = (String) null;
            return;
          }
          return;
        }
        PendingReflectionCheck.setSoundEffectsVolume(80, (byte) 24);
        if (param0 != 34) {
          field_a = (String) null;
          return;
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    public static void clearConnectionErrorText(boolean param0) {
        field_a = null;
        if (!param0) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          SecondaryNodeDeque.readRememberedLoginMethod((java.applet.Applet) null, (byte) -57);
        }
    }

    final static int sampleFixedPointSine(int param0, int param1) {
        if (param0 != -20870) {
          return -28;
        }
        param1 = param1 & 8191;
        if (4096 > param1) {
          return param1 >= 2048 ? IterableNodeHashTable.field_a[-param1 + 4096] : IterableNodeHashTable.field_a[param1];
        }
        return param1 < 6144 ? -IterableNodeHashTable.field_a[param1 - 4096] : -IterableNodeHashTable.field_a[-param1 + 8192];
    }

    final DualLinkNode removeFirst(boolean param0) {
        DualLinkNode var2 = this.sentinel.secondaryNext;
        if (this.sentinel == var2) {
          return null;
        }
        var2.unlinkSecondary(64);
        if (!param0) {
          return var2;
        }
        return (DualLinkNode) null;
    }

    final static void attachMouseListeners(byte param0, java.awt.Component param1) {
        try {
          param1.addMouseListener(DequeWidgetContainer.field_G);
          param1.addMouseMotionListener(DequeWidgetContainer.field_G);
          param1.addFocusListener(DequeWidgetContainer.field_G);
          if (param0 != 50) {
            field_d = -106;
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "dg.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void addLast(DualLinkNode param0, byte param1) {
        try {
          int var3_int = -94 % ((10 - param1) / 40);
          if (param0.secondaryPrevious != null) {
            param0.unlinkSecondary(64);
          }
          param0.secondaryPrevious = this.sentinel.secondaryPrevious;
          param0.secondaryNext = this.sentinel;
          param0.secondaryPrevious.secondaryNext = param0;
          param0.secondaryNext.secondaryPrevious = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "dg.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static LoginMethod readRememberedLoginMethod(java.applet.Applet param0, byte param1) {
        int var4 = 0;
        String var2 = null;
        RuntimeException var2_ref = null;
        LoginMethod[] var3 = null;
        LoginMethod var5 = null;
        int var6 = 0;
        LoginMethod stackIn_6_0 = null;
        LoginMethod stackIn_12_0 = null;
        LoginMethod stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var2 = GameLoginPacketSupport.getCookieValue(param0, "jagex-last-login-method", 43);
          if (param1 >= -25) {
            SecondaryNodeDeque.sampleFixedPointSine(-9, -29);
          }
          if (var2 == null) {
            stackIn_6_0 = SpriteGeometry.field_A;
            return stackIn_6_0;
          }
          var3 = ClientSocketSupport.getSupportedLoginMethods((byte) -128);
          for (var4 = 0; var3.length > var4; var4++) {
            var5 = var3[var4];
            if (var5.matchesLoginMethod(var2, 125)) {
              stackIn_12_0 = var5;
              return stackIn_12_0;
            }
          }
          stackIn_15_0 = SpriteGeometry.field_A;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_18_0 = var2_ref;
          stackIn_18_1 = new StringBuilder().append("dg.D(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    private SecondaryNodeDeque() throws Throwable {
        throw new Error();
    }

    static {
        field_e = 80;
        field_a = "Connection timed out. Please try using a different server.";
    }
}
