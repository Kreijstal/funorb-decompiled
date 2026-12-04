/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SavedGameListAndBlendState {
    static BlendFactorAndModelDecodeSupport field_a;

    final static void insertAndTrimRecentSessions(SavedGameEntry param0, int param1) {
        String stackIn_25_2 = null;
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          for (int var2_int = 0; var2_int < 3; var2_int++) {
            GlyphMask.field_c[var2_int] = 0;
          }
          if (param1 > -85) {
            field_a = (BlendFactorAndModelDecodeSupport) null;
          }
          for (int var2_intLifetime1 = 0; var2_intLifetime1 < AgeAndCancelLabels.field_a; var2_intLifetime1++) {
            if (param0.field_f == LoginIdentifierAndAudioState.field_b[var2_intLifetime1].field_f) {
              int dupTemp$3 = LoginIdentifierAndAudioState.field_b[var2_intLifetime1].getRecentSessionCategory(0);
              GlyphMask.field_c[dupTemp$3] = GlyphMask.field_c[dupTemp$3] + 1;
            }
          }
          int dupTemp$0 = param0.getRecentSessionCategory(0);
          GlyphMask.field_c[dupTemp$0] = GlyphMask.field_c[dupTemp$0] + 1;
          int var2_intLifetime2 = 0;
          for (int var3 = 0; AgeAndCancelLabels.field_a > var3; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (LoginIdentifierAndAudioState.field_b[var3].field_f == param0.field_f) {
              int var4 = LoginIdentifierAndAudioState.field_b[var3].getRecentSessionCategory(0);
              if (WeightedObjectCache.field_a < GlyphMask.field_c[var4]) {
                GlyphMask.field_c[var4] = GlyphMask.field_c[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              int incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              LoginIdentifierAndAudioState.field_b[incrementValue$2] = LoginIdentifierAndAudioState.field_b[var3];
            }
          }
          AgeAndCancelLabels.field_a = var2_intLifetime2;
          int fieldTemp$1 = AgeAndCancelLabels.field_a;
          AgeAndCancelLabels.field_a = AgeAndCancelLabels.field_a + 1;
          LoginIdentifierAndAudioState.field_b[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_24_0 = var2;
          StringBuilder stackIn_24_1 = new StringBuilder().append("tr.B(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > -67) {
          SavedGameListAndBlendState.clearStaticReferences(118);
        }
        field_a = null;
    }

    final static void loadStartupFinalFrameSlices(ResourceArchive param0, byte param1) {
        Sprite var2 = new Sprite(param0.getFileByName("final_frame.jpg", (byte) -71, ""), (java.awt.Component) ((Object) OpenGlFoamWaterReflectionEffect.field_f));
        int var3 = var2.width;
        int var4 = var2.height;
        FixedCapacityNodeCache.pushSoftwareRasterState((byte) -92);
        HighscoreNameEntry.field_d = new Sprite(var3, 3 * var4 / 4);
        HighscoreNameEntry.field_d.makeRasterTarget();
        var2.drawOpaque(0, 0);
        OpenGlPbuffer.field_o = new Sprite(var3, var4 - HighscoreNameEntry.field_d.height);
        OpenGlPbuffer.field_o.makeRasterTarget();
        var2.drawOpaque(0, -HighscoreNameEntry.field_d.height);
        OpenGlPbuffer.field_o.trimY = HighscoreNameEntry.field_d.height;
        if (param1 > -64) {
          return;
        }
        try {
          FramedTextFieldPainter.popSoftwareRasterState(2765);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "tr.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void writeClientHandshakePreamble(PacketBuffer param0, int param1, int param2, int param3, int param4) {
        try {
          param0.writeByte(-1336879960, 12);
          param0.writeShort(17, 23385);
          param0.writeShort(param3, 23385);
          param0.writeShort(param2, 23385);
          param0.writeByte(-1336879960, param1);
          if (param4 != 0) {
            PacketBuffer var6 = (PacketBuffer) null;
            SavedGameListAndBlendState.writeClientHandshakePreamble((PacketBuffer) null, 50, -109, 117, 45);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "tr.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_a = new BlendFactorAndModelDecodeSupport();
    }
}
