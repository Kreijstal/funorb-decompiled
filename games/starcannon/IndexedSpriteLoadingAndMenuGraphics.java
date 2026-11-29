/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IndexedSpriteLoadingAndMenuGraphics {
    static Sprite[] field_c;
    static MenuScreen[] field_a;
    static int[] field_b;

    final static IndexedSprite[] loadIndexedSpriteFramesByName(ResourceArchive param0, String param1, String param2, boolean param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        ResourceArchive stackIn_2_0 = null;
        String stackIn_2_1 = null;
        boolean stackIn_3_2 = false;
        IndexedSprite[] stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param0.getGroupIdByName(param2, param3);
          stackIn_2_0 = (ResourceArchive) (param0);
          stackIn_2_1 = (String) (param1);
          stackIn_3_2 = !(param3);
          var5 = ((ResourceArchive) (Object) stackIn_2_0).getFileIdByName(stackIn_2_1, stackIn_3_2, var4_int);
          stackIn_7_0 = RasterAndIndexedSpriteHelpers.loadIndexedSpriteFramesById(!param3, param0, var5, var4_int);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("fg.A(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != 6) {
          return;
        }
        field_b = null;
        field_c = null;
    }

    final static void setMenuFrameStyle(int param0, Sprite[] param1, int param2, int param3) {
        try {
          if (param0 != 32513) {
            field_b = (int[]) null;
          }
          AccountMenuAndOfferState.field_c = new HighscoreAndBackdropResources(param1);
          TextFieldValidator.field_g = param2;
          FullscreenFocusCanvas.field_g = param3;
          GzipDecompressor.drawSessionMenuOverlay((byte) 83);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "fg.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
    }
}
