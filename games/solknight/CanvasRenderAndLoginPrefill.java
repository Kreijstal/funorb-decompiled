/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CanvasRenderAndLoginPrefill {
    final static LoginIdentifier createActiveLoginIdentifier(boolean param0) {
        String var1 = null;
        if (param0) {
          var1 = NameValidationAndGameOverResources.a(0);
          if (var1 != null &&
            var1.indexOf('@') >= 0) {
            var1 = "";
          }
          return new LoginIdentifier(NameValidationAndGameOverResources.a(0), Bzip2State.a(true));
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
            AccountServiceResult.a((byte) -128);
          }
          DisplayMode.a(SecondaryNodeDequeIterator.field_e, WeightedCacheEntry.field_m, AppletInputAndLoginRandomState.field_o, (byte) -77);
          InsetInputFieldRenderer.drawRasterToCanvas((byte) 99, 0, 0, param1);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ih.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
