/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientTimingAndSocketCleanupState extends IntrusiveNode {
    static long field_i;
    static char[] field_e;
    static int[] field_g;
    static boolean field_h;
    static ResourceArchive field_f;

    private ClientTimingAndSocketCleanupState() throws Throwable {
        throw new Error();
    }

    final static CoverageBitmapFont buildDecodedBitmapFont(byte[] param0, int param1) {
        String stackIn_11_2 = null;
        try {
          if (param0 == null) {
            Object stackIn_2_0 = null;
            return (CoverageBitmapFont) (stackIn_2_0);
          }
          CoverageBitmapFont var2 = new CoverageBitmapFont(param0, FullscreenNoticeType.field_a, RidgedNoiseVolume.field_j, SpriteWidthAndTextureCoordinateState.field_b, LegacyOpenGlCubeTextureProvider.field_e, ProceduralTextureNode.field_e, IndexedSpritePixelScratch.field_a);
          if (param1 > -75) {
            CoverageBitmapFont stackIn_5_0 = (CoverageBitmapFont) null;
            return stackIn_5_0;
          }
          OpenGlUnderwaterEffect.clearSpriteDecodeBuffers(1);
          CoverageBitmapFont stackIn_7_0 = var2;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var2_ref;
          StringBuilder stackIn_10_1 = new StringBuilder().append("te.C(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void resetFrameTiming(int obfuscationGuard) {
        int var2 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          OpenGlShaderProgram.field_c.resetTiming(0);
          for (int var1_int = 0; 32 > var1_int; var1_int++) {
            PcmOutputWorker.field_b[var1_int] = 0L;
          }
          if (obfuscationGuard < 31) {
            field_e = (char[]) null;
          }
          for (int var1_intLifetime1 = 0; 32 > var1_intLifetime1; var1_intLifetime1++) {
            SoundCache.field_c[var1_intLifetime1] = 0L;
          }
          Bullet.field_g = 0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "te.D(" + obfuscationGuard + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        field_f = null;
        if (param0) {
          return;
        }
        field_g = null;
    }

    final static void notifyBrowserResize(int param0, int param1) {
        try {
          int var2 = 112 % ((param1 - 8) / 34);
          try {
            JavaScriptBridge.callWithArguments("resizing", -15201, new Object[]{new Integer(param0)}, EditableTextField.getActiveApplet(110));
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            Throwable decompiledCaughtException = decompiledCaughtParameter0;
            Throwable var3 = decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void closeGameSocket(boolean param0) {
        if (!param0) {
          field_i = -60L;
          if (null != MidiNote.field_l) {
            MidiNote.field_l.close(1);
            MidiNote.field_l = null;
            return;
          }
          return;
        }
        if (null == MidiNote.field_l) {
          return;
        }
        MidiNote.field_l.close(1);
        MidiNote.field_l = null;
    }

    static {
        field_e = new char[]{(char)8364, (char)0, (char)8218, (char)402, (char)8222, (char)8230, (char)8224, (char)8225, (char)710, (char)8240, (char)352, (char)8249, (char)338, (char)0, (char)381, (char)0, (char)0, (char)8216, (char)8217, (char)8220, (char)8221, (char)8226, (char)8211, (char)8212, (char)732, (char)8482, (char)353, (char)8250, (char)339, (char)0, (char)382, (char)376};
    }
}
