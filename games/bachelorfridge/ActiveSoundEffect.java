/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ActiveSoundEffect extends IntrusiveNode {
    PcmSampleStream field_i;
    int field_f;
    static InputValidationResult field_g;
    IntrusiveNode field_h;

    public static void releaseStatics(byte param0) {
        field_g = null;
        int var1 = -118 / ((param0 - 24) / 34);
    }

    ActiveSoundEffect(PcmSampleStream param0, IntrusiveNode param1) {
        try {
          this.field_i = param0;
          this.field_f = param0.getTargetVolume();
          this.field_h = param1;
          this.field_i.setVolume(128 + AnimatedSpriteParticle.field_u * this.field_f >> 8);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "cq.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = new InputValidationResult();
    }
}
