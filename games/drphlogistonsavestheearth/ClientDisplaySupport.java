/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientDisplaySupport {
    static IndexedSprite[] field_e;
    static int[] field_f;
    static ProgressDialog field_g;
    static String field_c;
    static int field_d;
    static String field_a;
    static int field_b;

    final static CoverageBitmapFont createBitmapFontFromDecodedGlyphs(int param0, byte[] param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        CoverageBitmapFont var3 = null;
        CoverageBitmapFont stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -19 % ((param0 - 22) / 63);
          if (param1 == null) {
            return null;
          }
          var3 = new CoverageBitmapFont(param1, ArchiveIndex.field_i, EmailValidationError.field_b, LevelProjectile.field_o, RichTextWidget.field_J, MouseInput.field_a, AccountCredentialValue.field_e);
          Bzip2State.clearDecodedSpriteWorkspace((byte) -21);
          stackIn_4_0 = var3;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("af.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void exitFullscreen(int param0) {
        if (param0 != 6) {
          ClientDisplaySupport.clearStaticReferences(-44);
          if (null == ArchiveSourceManager.field_l) {
            return;
          }
          CheckboxPainter.detachCanvasInputListeners(-5, ArchiveSourceManager.field_l);
          ArchiveSourceManager.field_l.exitFullscreen(ResourceLoadingProgress.field_d, true);
          ArchiveSourceManager.field_l = null;
          if (null != DraggableWidgetContainer.field_V) {
            DraggableWidgetContainer.field_V.restoreWindowedSize((byte) -7);
          }
          DiskCacheWorker.field_g.requestFocus();
          return;
        }
        if (null == ArchiveSourceManager.field_l) {
          return;
        }
        CheckboxPainter.detachCanvasInputListeners(-5, ArchiveSourceManager.field_l);
        ArchiveSourceManager.field_l.exitFullscreen(ResourceLoadingProgress.field_d, true);
        ArchiveSourceManager.field_l = null;
        if (null != DraggableWidgetContainer.field_V) {
          DraggableWidgetContainer.field_V.restoreWindowedSize((byte) -7);
        }
        DiskCacheWorker.field_g.requestFocus();
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_c = null;
        if (param0 == 4) {
          field_e = null;
          field_g = null;
          field_a = null;
          return;
        }
        field_c = (String) null;
        field_e = null;
        field_g = null;
        field_a = null;
    }

    final static void discardProgressQueryReply(byte param0) {
        ProgressQuery var1 = (ProgressQuery) (StrongCacheEntry.field_C.beginForward(-11151));
        if (var1 == null) {
          ClientSocketSupport.closeClientSocket((byte) 126);
          return;
        }
        BitPacketBuffer var2 = LabeledWidgetContainer.field_N;
        var2.readInt(23);
        var2.readInt(97);
        var2.readInt(-104);
        if (param0 == 59) {
          var2.readInt(param0 ^ 74);
          var1.unlink(-16175);
          return;
        }
        field_c = (String) null;
        var2.readInt(param0 ^ 74);
        var1.unlink(-16175);
    }

    final static RgbSprite[] buildSolidNineSliceFrame(int param0, int param1, int param2, byte param3, int param4) {
        RgbSprite[] var6 = new RgbSprite[9];
        RgbSprite[] var5 = var6;
        RgbSprite dupTemp$0 = TextLineMetrics.createSolidSquareSprite(param1, (byte) -96, param0);
        var6[6] = dupTemp$0;
        var5[3] = dupTemp$0;
        var5[2] = dupTemp$0;
        var5[1] = dupTemp$0;
        var5[0] = dupTemp$0;
        RgbSprite dupTemp$1 = TextLineMetrics.createSolidSquareSprite(param1, (byte) -85, param2);
        var6[8] = dupTemp$1;
        var5[7] = dupTemp$1;
        var5[5] = dupTemp$1;
        if (param3 == 32) {
          if (param4 != 0) {
            var6[4] = TextLineMetrics.createSolidSquareSprite(64, (byte) -109, param4);
          }
          return var5;
        }
        return (RgbSprite[]) null;
    }

    static {
        field_c = " of ";
        field_a = "Click icon to start";
        field_f = new int[]{1, 0, 5, 0, 13, 2, 2, 0, 0, 0, 2, 30, 15, 15, 10, 10, 2, 2, 1, 3, 60, 1, 60, 200, 4, 5, 4, 1, 11, 1};
    }
}
