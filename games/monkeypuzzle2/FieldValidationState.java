/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FieldValidationState {
    final static Boolean takeEmailAvailabilityResponse(int param0) {
        int var1 = 120 % ((param0 + 46) / 45);
        Boolean var2 = LoginCredentials.field_b;
        LoginCredentials.field_b = null;
        return var2;
    }

    final static void queueSoundSamplePlayback(byte param0, PcmSampleStream param1) {
        if (param0 <= 17) {
          return;
        }
        try {
          LoginDialogAndPreviewState.field_c.addFirst(-8212, new ActiveSoundEffect(param1, param1));
          SoundEffectsAndAccountTextSupport.field_c.addChildStream(param1);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "na.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
    }
}
