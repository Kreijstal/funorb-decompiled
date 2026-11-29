/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextValidationStatus {
    static double[] field_a;
    static String field_d;
    static RgbSprite field_f;
    static String field_b;
    static int[] field_c;
    static int[] field_e;

    public static void clearValidationAndRenderingResources(int param0) {
        field_e = null;
        field_a = null;
        field_f = null;
        field_d = null;
        field_b = null;
        field_c = null;
        if (param0 <= 66) {
          ResourceArchive var2 = (ResourceArchive) null;
          TextValidationStatus.loadRgbSpriteFramesById((ResourceArchive) null, -113, 38, -65);
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static RgbSprite[] loadRgbSpriteFramesById(ResourceArchive param0, int param1, int param2, int param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 > -15) {
            TextValidationStatus.clearValidationAndRenderingResources(-113);
          }
          if (DisplayMode.decodeSpriteSheetFromArchive(param3, param0, param1, (byte) -98)) {
            return StripedProgressWidget.buildDecodedRgbSpriteFrames(true);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("vh.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_b = "Player names can be up to 12 letters, numbers and underscores";
        field_a = new double[]{0.3, 0.3, 1.0, 0.5, 0.5, 0.5, 0.0, 0.5, 0.5, 0.5, 0.5, 0.5, 0.0, 0.5, 0.5, 0.5, 0.5, 0.5, 0.5, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 0.3, 0.0, 0.25, 0.3, 1.0, 0.3, 1.0, 0.5, 1.0, 1.0, 1.0, 0.5, 0.2, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0, 1.0};
        field_d = "Level complete!";
        field_f = new RgbSprite(270, 70);
        field_e = new int[]{0, 8, 8, 8, 8, 8, 12, 6, 5, 4, 6, -1, 8, 6};
    }
}
