/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    static String field_e;
    DualLinkNode sentinel;
    static int field_c;
    static String field_d;
    static ResourceArchive field_b;

    final static FrameTimer createFrameClock(int param0) {
        if (param0 != 0) {
          SecondaryNodeDeque.createFrameClock(120);
          return (FrameTimer) ((Object) new NanoFrameTimer());
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    final void addLast(int param0, DualLinkNode param1) {
        try {
          if (param1.field_m != null) {
            param1.unlinkSecondary(-122);
          }
          int var3_int = -53 % ((param0 - 9) / 32);
          param1.field_p = this.sentinel;
          param1.field_m = this.sentinel.field_m;
          param1.field_m.field_p = param1;
          param1.field_p.field_m = param1;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "wf.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean pollKeyboardEvent(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        boolean stackIn_8_0 = false;
        Throwable decompiledCaughtException = null;
        if (param0 >= -90) {
          field_d = (String) null;
        }
        var1 = ResourceArchive.field_f;
        synchronized (var1) {
          if (MatchingFieldValidator.field_o == ArchiveLoadStep.field_h) {
            return false;
          }
          FireworkParticle.field_a = LevelUnlockState.field_b[MatchingFieldValidator.field_o];
          GrowableIntArray.field_b = GameAppletSupport.field_d[MatchingFieldValidator.field_o];
          MatchingFieldValidator.field_o = 1 + MatchingFieldValidator.field_o & 127;
          stackIn_8_0 = true;
        }
        return stackIn_8_0;
    }

    final DualLinkNode removeFirst(int param0) {
        if (param0 != -27593) {
          return (DualLinkNode) null;
        }
        DualLinkNode var2 = this.sentinel.field_p;
        if (this.sentinel != var2) {
          var2.unlinkSecondary(123);
          return var2;
        }
        return null;
    }

    private SecondaryNodeDeque() throws Throwable {
        throw new Error();
    }

    final static FullscreenFocusCanvas createFullscreenCanvas(int param0, int param1, int param2, PlatformTaskDispatcher param3, int param4, int param5) {
        java.awt.Frame var6 = null;
        RuntimeException var6_ref = null;
        FullscreenFocusCanvas var7 = null;
        java.awt.Frame var8 = null;
        Object stackIn_2_0 = null;
        FullscreenFocusCanvas stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = GameAppletSupport.enterFullscreenFrame(param0 + 18316, param2, param5, param3, param1, param4);
          var6 = var8;
          if (var8 == null) {
            stackIn_2_0 = null;
            return (FullscreenFocusCanvas) (stackIn_2_0);
          }
          var7 = new FullscreenFocusCanvas();
          var7.fullscreenFrame = var8;
          var7.fullscreenFrame.add((java.awt.Component) ((Object) var7));
          var7.setBounds(param0, 0, param1, param5);
          var7.addFocusListener(var7);
          var7.requestFocus();
          stackIn_4_0 = var7;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_7_0 = var6_ref;
          stackIn_7_1 = new StringBuilder().append("wf.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static void showLoginProgressDialog(String param0, boolean param1, boolean param2) {
        try {
          SectorCacheStore.field_c = true;
          OutgoingPacketState.field_c = param2 ? true : false;
          FadingTooltip.field_x = new ProgressMessageDialog(AccountDialogState.field_a, AlternateUsernameLoginCredentials.field_o, param0, MouseWheelInput.field_d, OutgoingPacketState.field_c);
          AccountDialogState.field_a.showDialog(FadingTooltip.field_x, (byte) -35);
          if (param1) {
            field_e = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "wf.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_b = null;
        field_d = null;
        field_e = null;
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    static {
        field_e = "Names cannot contain consecutive spaces";
    }
}
