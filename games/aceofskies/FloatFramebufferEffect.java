/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FloatFramebufferEffect extends FramebufferEffect {
    static PcmSample[] field_i;
    static java.math.BigInteger field_j;
    static int field_h;

    final static void ignoreCountryListResponse(byte param0, String param1) {
        try {
          if (param0 >= -110) {
            field_j = (java.math.BigInteger) null;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hp.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void releaseEffectResources(byte param0) {
        int var2 = -21 / ((param0 - 63) / 61);
    }

    public static void clearStaticReferences(byte param0) {
        field_i = null;
        field_j = null;
        int var1 = -45 % ((param0 - 2) / 40);
    }

    final boolean supportsFloatFramebufferEffects(int param0) {
        if (param0 != 0) {
          return true;
        }
        if (!this.field_g.field_A) {
          return false;
        }
        if (this.field_g.field_lc) {
          return this.field_g.field_J ? true : false;
        }
        return false;
    }

    FloatFramebufferEffect(OpenGlRenderer param0) {
        super(param0);
    }

    static {
        field_j = new java.math.BigInteger("65537");
        field_h = 0;
    }
}
