/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BacteriumTimedPoseAnimation extends BacteriumAnimation {
    static UiComponent field_l;
    static EmailValidationError field_j;
    static int[] field_k;
    static MouseInputHandler field_m;

    private final void resetBacteriumPose(byte param0) {
        this.field_f.field_y = -1;
        if (param0 <= 95) {
          BacteriumTimedPoseAnimation.releaseStatics((byte) -111);
        }
    }

    final static void pushRasterState(int param0) {
        SavedRasterState var1 = (SavedRasterState) (CreatureEvent.field_m.removeLast((byte) -124));
        if (var1 == null) {
          var1 = new SavedRasterState();
        }
        if (param0 >= 9) {
          var1.captureRasterState(SoftwareRasterizer.field_f, SoftwareRasterizer.field_c, SoftwareRasterizer.field_k, SoftwareRasterizer.field_j, SoftwareRasterizer.field_h, SoftwareRasterizer.field_e, (byte) -92, SoftwareRasterizer.field_i);
          TextureSampleOperator.field_o.addLast(var1, true);
          return;
        }
        BacteriumTimedPoseAnimation.releaseStatics((byte) -24);
        var1.captureRasterState(SoftwareRasterizer.field_f, SoftwareRasterizer.field_c, SoftwareRasterizer.field_k, SoftwareRasterizer.field_j, SoftwareRasterizer.field_h, SoftwareRasterizer.field_e, (byte) -92, SoftwareRasterizer.field_i);
        TextureSampleOperator.field_o.addLast(var1, true);
    }

    final boolean advanceBacteriumAnimation(boolean param0) {
        if (!param0) {
          return true;
        }
        int fieldTemp$0 = this.field_g + 1;
        this.field_g = this.field_g + 1;
        if (fieldTemp$0 > this.getPoseDurationTicks(-31460)) {
          this.resetBacteriumPose((byte) 100);
          return true;
        }
        if (this.field_g != 1) {
          return false;
        }
        this.field_f.field_v.setCreatureAnimationState((byte) 107, this.field_f.field_g.field_o.field_b, 2);
        HoveringStatusVisual.playCreatureSoundVariant(1220394217, this.field_f.field_g.field_o.field_e);
        return false;
    }

    final static void clearStaticReferences(int param0) {
        if (param0 >= -4) {
          field_j = (EmailValidationError) null;
        }
    }

    public static void releaseStatics(byte param0) {
        field_l = null;
        field_j = null;
        int var1 = -100 / ((param0 + 36) / 61);
        field_m = null;
        field_k = null;
    }

    BacteriumTimedPoseAnimation(FridgeCreature param0) {
        try {
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "uc.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final int getPoseDurationTicks(int param0) {
        if (param0 != -31460) {
          return 70;
        }
        return 240;
    }

    static {
        field_j = new EmailValidationError();
        field_m = new MouseInputHandler();
    }
}
