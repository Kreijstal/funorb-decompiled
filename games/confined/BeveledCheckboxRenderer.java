/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BeveledCheckboxRenderer implements WidgetRenderer {
    static int[] field_b;
    static String field_c;
    static boolean field_d;
    static RgbSprite[] field_a;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        if (param0 > -80) {
          return;
        }
        field_b = null;
    }

    final static void rampScaledVolumeAndPan(int param0, int param1, int param2, RawPcmStream param3, int param4) {
        synchronized (param3) {
          param3.setScaledVolumeAndPan(AnimatedStoryPanel.field_i * param0 * CheckboxWidget.field_S >> 11, param4);
          param3.rampScaledVolumeAndPan(param2 * AudioOutput.field_k / param1, 0, 128);
        }
    }

    final static BinaryBitmapFont loadBitmapFontFromArchives(int param0, int param1, ResourceArchive param2, int param3, ResourceArchive param4) {
        RuntimeException var5 = null;
        ResourceArchive var6 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 20748) {
            var6 = (ResourceArchive) null;
            BeveledCheckboxRenderer.loadBitmapFontFromArchives(-84, -90, (ResourceArchive) null, -34, (ResourceArchive) null);
          }
          if (!RankingAndClientResources.decodeSpriteSheetFromArchive(param0, param1, param4, (byte) 119)) {
            return null;
          }
          stackIn_6_0 = FrameTimer.buildDecodedBinaryBitmapFont(2563, param2.getFile((byte) -2, param1, param0));
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("cj.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public final void paintWidget(byte param0, int param1, boolean param2, UiWidget param3, int param4) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        RgbSprite var8 = null;
        try {
          if (param0 >= -97) {
            BeveledCheckboxRenderer.clearStaticReferences((byte) -62);
          }
          var6_int = param3.field_q + param1;
          var7 = param4 + param3.field_m;
          FaceNormal.drawBeveledBarFrame(true, var7, var6_int, param3.field_z, param3.field_F);
          var8 = BytePayloadWriteRequest.field_q[1];
          if (param3 instanceof InteractiveWidget &&
            ((InteractiveWidget) (param3)).field_O) {
            var8.drawAdditive((-var8.field_t + param3.field_F >> 1) + (1 + var6_int), (param3.field_z - var8.field_x >> 1) + 1 + var7, 256);
          }
          if (!param3.isFocused((byte) -1)) {
            return;
          }
          CachedArchiveSource.drawClippedDottedRectangle(-4 + param3.field_z, 1, var6_int + 2, var7 + 2, param3.field_F - 4);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_12_0 = var6;
          stackIn_12_1 = new StringBuilder().append("cj.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_b = new int[8192];
        PrimaryNodeDeque discarded$0 = new PrimaryNodeDeque();
        field_c = "Warning: if you quit, you will lose any game you are in the middle of!";
    }
}
