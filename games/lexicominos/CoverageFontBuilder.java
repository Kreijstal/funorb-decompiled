/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CoverageFontBuilder {
    static String field_b;
    static RgbSprite field_c;
    static String field_d;
    static String[] field_a;

    final static PalettedBitmapFont buildDecodedCoverageBitmapFont(byte[] param0, byte param1) {
        PalettedBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        PalettedBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            return null;
          }
          if (param1 != -116) {
            field_b = (String) null;
          }
          var2 = new PalettedBitmapFont(param0, SingleChildWidgetContainer.field_x, StartupLogoRenderer.field_c, PendingLookupQuery.field_h, IntegerDequeNode.field_m, DualLinkDeque.field_b, BufferedRandomAccessFile.field_f);
          GzipDecompressor.clearSpriteDecodingBuffers(12428);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("fl.B(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        field_a = null;
        field_d = null;
        field_c = null;
        if (param0) {
          CoverageFontBuilder.clearStaticReferences(false);
        }
    }

    static {
        field_b = "Friends can be added in multiplayer<nbsp>games";
        field_a = new String[]{"All scores", "My scores", "Best each"};
    }
}
