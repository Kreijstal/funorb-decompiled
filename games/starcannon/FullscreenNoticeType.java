/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static int[] field_b;
    static String field_a;

    final static void clearFaceDepthBucketOffsets(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        String var5 = null;
        int[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = StarCannon.field_A;
        try {
          var6 = IsaacRandom.field_h;
          var1 = var6;
          var2 = 0;
          if (param0 != -5607) {
            var5 = (String) null;
            FullscreenNoticeType.showAccountLoginPanel((String) null, true, -70, true);
          }
          var3 = var6.length;
          while (var3 > var2) {
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
            var6[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1_ref), "ae.B(" + param0 + ')');
        }
    }

    final static void notifyBrowserOfResize(int param0, byte param1) {
        try {
          Throwable decompiledCaughtException = null;
          int var2_int = 0;
          Throwable var2 = null;
          try {
            var2_int = 31 / ((param1 + 46) / 45);
            JavaScriptBridge.callWithArguments(new Object[]{new Integer(param0)}, DelayedPacketAndLoginHelpers.getActiveApplet(105), "resizing", -27504);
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

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -55 % ((param0 + 17) / 41);
        field_b = null;
        field_a = null;
    }

    final static void showAccountLoginPanel(String param0, boolean param1, int param2, boolean param3) {
        AccountValidationResult.resetAccountFlowState(-1);
        ArchiveProvider.field_b.closeAllDialogs(26756);
        if (param2 != 0) {
          return;
        }
        try {
          EmailValidationAndDialogState.field_c = new LoginPanel(StandardContentDialog.field_hb, (String) null, ModalDialogHost.field_x, param1, param3);
          CachedArchiveSource.field_h = new StandardContentDialog(ArchiveProvider.field_b, EmailValidationAndDialogState.field_c);
          ArchiveProvider.field_b.showDialog((byte) 102, (UiWidget) (CachedArchiveSource.field_h));
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ae.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_b = new int[8192];
        field_a = "Loading graphics";
    }
}
