/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchNode extends IntrusiveNode {
    int field_r;
    int field_z;
    int field_u;
    int field_B;
    static int field_g;
    int field_v;
    int field_j;
    int field_k;
    int field_q;
    MusicPatchEnvelope field_s;
    int field_x;
    int field_C;
    int field_i;
    PcmSampleStream field_y;
    MusicPatch field_h;
    int field_n;
    int field_p;
    PcmSample field_t;
    int field_o;
    int field_m;
    static boolean field_D;
    int field_w;
    int field_l;

    final static void showGuestPlayConfirmationForm(byte param0) {
        LogoPoseCalculator.field_d.replaceContent(-56, new GuestPlayConfirmationForm());
        if (param0 >= -126) {
          MusicPatchNode.showGuestPlayConfirmationForm((byte) -99);
        }
    }

    final static void notifyAppletResize(int param0, int param1) {
        try {
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          try {
            if (param0 != -14226) {
              return;
            }
            JavaScriptBridge.callWithArguments(param0 + 36328, "resizing", new Object[]{new Integer(param1)}, AppletHostLookup.getActiveApplet(param0 + 14293));
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void detachMouseListeners(byte param0, java.awt.Component param1) {
        try {
          if (param0 != 104) {
            field_D = false;
          }
          param1.removeMouseListener(ClientConnectionState.field_e);
          param1.removeMouseMotionListener(ClientConnectionState.field_e);
          param1.removeFocusListener(ClientConnectionState.field_e);
          MatchingFieldValidator.field_k = 0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "kc.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void releaseReferences(boolean param0) {
        this.field_s = null;
        if (param0) {
          return;
        }
        this.field_t = null;
        this.field_y = null;
        this.field_h = null;
    }

    MusicPatchNode() {
    }

    static {
        field_g = 256;
    }
}
