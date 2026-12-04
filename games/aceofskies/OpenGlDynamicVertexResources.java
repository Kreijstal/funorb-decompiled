/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlDynamicVertexResources {
    static String field_c;
    static ResourceArchive synthesizedSoundArchive;
    private OpenGlVertexSource field_a;

    public static void clearDynamicVertexResourceStatics(int param0) {
        synthesizedSoundArchive = null;
        field_c = null;
        if (param0 != 29770) {
          OpenGlDynamicVertexResources.isAllowedPlayerNameCharacter('>', 104);
        }
    }

    final static boolean isAllowedPlayerNameCharacter(char param0, int param1) {
        try {
          if (Character.isISOControl(param0)) {
            return false;
          }
          if (OpenGlTextureMask.isAsciiAlphaNumeric((byte) -119, param0)) {
            return true;
          }
          char[] var5 = RasterStateSnapshot.field_l;
          char[] var2 = var5;
          for (int var3 = 0; var5.length > var3; var3++) {
            int var4 = var5[var3];
            if (param0 == var4) {
              return true;
            }
          }
          char[] var6 = WhirlpoolHasher.field_b;
          char[] var2Lifetime1 = var6;
          if (param1 != -26024) {
            synthesizedSoundArchive = (ResourceArchive) null;
          }
          int var7 = 0;
          int var3Lifetime1 = var7;
          while (var6.length > var7) {
            int var4Lifetime1 = var6[var7];
            if (var4Lifetime1 == param0) {
              return true;
            }
            var7++;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2_ref), "jk.C(" + param0 + ',' + param1 + ')');
        }
    }

    final void allocateDynamicVertexBuffer(byte param0, OpenGlRenderer param1) {
        this.field_a = param1.createVertexArrayBuffer((byte) -49, 24, (byte[]) null, 196584, true);
        OpenGlVertexAttributeDescription discarded$0 = new OpenGlVertexAttributeDescription(this.field_a, 5126, 2, 0);
        OpenGlVertexAttributeDescription discarded$3 = new OpenGlVertexAttributeDescription(this.field_a, 5126, 3, 8);
        if (param0 < 34) {
          return;
        }
        try {
          OpenGlVertexAttributeDescription discarded$4 = new OpenGlVertexAttributeDescription(this.field_a, 5121, 4, 20);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jk.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    OpenGlDynamicVertexResources() {
        VertexDataBuffer discarded$0 = new VertexDataBuffer(786336);
        NameSuggestionsPanel.bitLength((byte) 108, 1600);
    }

    static {
        field_c = "Orb Points";
    }
}
