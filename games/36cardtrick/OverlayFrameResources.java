/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OverlayFrameResources {
    static int field_b;
    static RgbSprite[] field_a;
    static String field_c;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 < -82) {
          field_a = null;
          return;
        }
        ResourceArchive var2 = (ResourceArchive) null;
        OverlayFrameResources.decodeSpriteSheetFromArchive(51, -63, -35, (ResourceArchive) null);
        field_a = null;
    }

    final static void setOverlayFrameStyle(int param0, RgbSprite[] param1, int param2, int param3) {
        try {
          AchievementQueueAndOverlayResources.field_f = new NineSliceFrame(param1);
          ButtonSpritesAndOverlayState.field_d = param3;
          AchievementSubmission.field_k = param2;
          UiFontTextWidgetRenderer.updateOverlayFrameBounds(false);
          if (param0 != -17185) {
            OverlayFrameResources.clearStaticReferences((byte) 82);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "tc.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static boolean decodeSpriteSheetFromArchive(int param0, int param1, int param2, ResourceArchive param3) {
        byte[] var4 = null;
        RuntimeException var4_ref = null;
        byte[] var5 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 25479) {
            field_c = (String) null;
          }
          var5 = param3.getFile(param0, (byte) -115, param1);
          var4 = var5;
          if (var5 == null) {
            return false;
          }
          CheckboxRenderer.decodeSpriteSheet(true, var5);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_9_0 = var4_ref;
          stackIn_9_1 = new StringBuilder().append("tc.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    static {
        field_c = "Retry";
    }
}
