/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceSpriteRenderer {
    private Sprite[] field_c;
    static boolean field_a;
    static PacketBuffer field_b;

    final void drawNineSlice(int param0, int param1, int param2, byte param3, int param4) {
        ArchiveSourceManager.drawNineSliceFrame(param4, this.field_c, -28018, param2, param1, param0);
        int var6 = 110 / ((-9 - param3) / 42);
    }

    final static void resetOverlayPresentation(int param0) {
        if (param0 != 0) {
          NineSliceSpriteRenderer.clearStaticReferences((byte) -65);
          if (null != ResourceArchive.field_f) {
            ResourceArchive.field_f.snapAndPruneDialogs(param0 + 127);
            if (QueuedPayloadRequest.field_m != null) {
              QueuedPayloadRequest.field_m.freezeNormalProgressAnimation(-96);
            }
            FullscreenFocusCanvas.resetOverlayState(-1);
            return;
          }
          if (QueuedPayloadRequest.field_m != null) {
            QueuedPayloadRequest.field_m.freezeNormalProgressAnimation(-96);
          }
          FullscreenFocusCanvas.resetOverlayState(-1);
          return;
        }
        if (null == ResourceArchive.field_f) {
          if (QueuedPayloadRequest.field_m != null) {
            QueuedPayloadRequest.field_m.freezeNormalProgressAnimation(-96);
          }
          FullscreenFocusCanvas.resetOverlayState(-1);
          return;
        }
        ResourceArchive.field_f.snapAndPruneDialogs(param0 + 127);
        if (QueuedPayloadRequest.field_m != null) {
          QueuedPayloadRequest.field_m.freezeNormalProgressAnimation(-96);
        }
        FullscreenFocusCanvas.resetOverlayState(-1);
    }

    final static void sleepMillis(long param0, int param1) {
        if (param0 <= 0L) {
          return;
        }
        if (param0 % 10L == 0L) {
          DecodedSpritePixels.sleepIgnoringInterrupts(-1L + param0, -23850);
          DecodedSpritePixels.sleepIgnoringInterrupts(1L, -23850);
          if (param1 > -76) {
            field_a = false;
            return;
          }
          return;
        }
        DecodedSpritePixels.sleepIgnoringInterrupts(param0, -23850);
        if (param1 > -76) {
          field_a = false;
          return;
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -15) {
          field_b = (PacketBuffer) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    NineSliceSpriteRenderer(Sprite[] param0) {
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "pg.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = false;
    }
}
