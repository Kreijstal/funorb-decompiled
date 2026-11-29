/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CanvasRenderAndLoginPrefill {
    final static LoginIdentifier createActiveLoginIdentifier(boolean param0) {
        String var1 = null;
        if (param0) {
          var1 = NameValidationAndGameOverResources.getCurrentAccountOrSessionValue(0);
          if (var1 != null &&
            var1.indexOf('@') >= 0) {
            var1 = "";
          }
          return new LoginIdentifier(NameValidationAndGameOverResources.getCurrentAccountOrSessionValue(0), Bzip2State.isUsernameLookupPending(true));
        }
        return (LoginIdentifier) null;
    }

    final static void presentGameFrame(int param0, java.awt.Canvas param1) {
        try {
          if (param0 != 20753) {
            java.awt.Canvas var3 = (java.awt.Canvas) null;
            CanvasRenderAndLoginPrefill.presentGameFrame(-65, (java.awt.Canvas) null);
          }
          if (LevelIntroAndArchiveRecord.field_i == 11) {
            AccountServiceResult.runProgressFrameCleanupHook((byte) -128);
          }
          DisplayMode.drawLoadingDialog(SecondaryNodeDequeIterator.field_e, WeightedCacheEntry.field_m, AppletInputAndLoginRandomState.field_o, (byte) -77);
          InsetInputFieldRenderer.drawRasterToCanvas((byte) 99, 0, 0, param1);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ih.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
