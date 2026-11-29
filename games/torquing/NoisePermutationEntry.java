/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NoisePermutationEntry extends DualLinkNode {
    static String field_r;
    static int field_u;
    static int field_w;
    static int field_t;
    static String[] field_s;
    byte[] field_v;
    static volatile boolean field_x;
    static ResourceArchive field_q;

    public static void clearStaticReferences(int param0) {
        field_s = null;
        field_r = null;
        if (param0 != 0) {
          return;
        }
        field_q = null;
    }

    NoisePermutationEntry(byte[] param0) {
        try {
          this.field_v = param0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "n.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static int findMembershipButtonAtPoint(int param0, boolean param1, int param2) {
        if (ThresholdTextureOperation.field_t == null) {
          return -1;
        }
        if (param0 >= LabeledWidgetContainer.field_E &&
          param0 < LabeledWidgetContainer.field_E + ThresholdTextureOperation.field_t.field_s &&
          ScaledEllipse.field_h <= param2 &&
          ThresholdTextureOperation.field_t.field_t + ScaledEllipse.field_h > param2) {
          return 0;
        }
        if (param0 >= MenuSelectionInput.field_j &&
          param0 < MenuSelectionInput.field_j + ThresholdTextureOperation.field_t.field_s &&
          param2 >= ScrollingCircleRenderer.field_a &&
          ScrollingCircleRenderer.field_a + ThresholdTextureOperation.field_t.field_t > param2) {
          return 1;
        }
        if (!param1) {
          return -1;
        }
        field_x = true;
        return -1;
    }

    final static int getTargetFramesPerSecond(byte param0) {
        if (param0 != 57) {
          NoisePermutationEntry.clearStaticReferences(-55);
          return (int)(1000000000L / CrossGradientTextureOperation.field_u);
        }
        return (int)(1000000000L / CrossGradientTextureOperation.field_u);
    }

    static {
        field_w = 0;
        field_t = 0;
        field_r = "Friends can be added in multiplayer<nbsp>games";
        field_s = new String[]{null, "To store your progress, you<nbsp>must", "To store your score, you<nbsp>must", "To store your score and progress, you<nbsp>must", "To store your achievements, you<nbsp>must", "To store your achievements and progress, you<nbsp>must", "To store your achievements and score, you<nbsp>must", "To store your achievements, score and progress, you<nbsp>must"};
        field_x = false;
    }
}
