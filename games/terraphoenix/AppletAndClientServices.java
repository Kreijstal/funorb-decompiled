/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletAndClientServices {
    static byte[][] field_e;
    static Sprite field_a;
    static boolean field_d;
    static InputValidationStatus field_c;
    static boolean field_b;

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
    }

    final static java.applet.Applet getHostApplet(boolean param0) {
        if (AgeValidator.field_r != null) {
          return AgeValidator.field_r;
        }
        if (param0) {
          AppletAndClientServices.clearAppletSupportStatics(false);
          return (java.applet.Applet) ((Object) MusicPatchEnvelope.field_f);
        }
        return (java.applet.Applet) ((Object) MusicPatchEnvelope.field_f);
    }

    public static void clearAppletSupportStatics(boolean param0) {
        if (param0) {
          field_e = (byte[][]) null;
          field_a = null;
          field_c = null;
          return;
        }
        AppletAndClientServices.getHostApplet(false);
        field_e = (byte[][]) null;
        field_a = null;
        field_c = null;
    }

    final static String getDiscardConfirmationText(boolean param0, boolean param1, byte param2, boolean param3) {
        int var4;
        int var4Lifetime1;
        if (param2 == -76) {
          var4 = 0;
          if (param0) {
            var4 += 4;
          }
          if (param1) {
            var4 += 2;
          }
          if (!param3) {
            return DebriefDiscardText.field_a[var4];
          }
          var4++;
          return DebriefDiscardText.field_a[var4];
        }
        field_c = (InputValidationStatus) null;
        var4Lifetime1 = 0;
        if (param0) {
          var4Lifetime1 += 4;
        }
        if (param1) {
          var4Lifetime1 += 2;
        }
        if (!param3) {
          return DebriefDiscardText.field_a[var4Lifetime1];
        }
        var4Lifetime1++;
        return DebriefDiscardText.field_a[var4Lifetime1];
    }

    final static void flushReadyReflectionReplies(int param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var3 = Terraphoenix.field_V;
        try {
          var1 = TextFieldValidator.field_l;
          if (param0 < 37) {
            field_c = (InputValidationStatus) null;
          }
          while (RandomAccessCacheFile.isPendingReflectionCheckReady((byte) -102)) {
            var1.writeCipheredByte(-17410, 8);
            fieldTemp$0 = var1.position + 1;
            var1.position = var1.position + 1;
            var2 = fieldTemp$0;
            ProxySocketConnector.writeReflectionCheckReply(-124, var1);
            TextFieldValidator.field_l.backpatchByteLength(var1.position - var2, -119);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1_ref), "dg.A(" + param0 + ')');
        }
    }

    static {
        field_d = false;
        field_e = new byte[50][];
        field_c = new InputValidationStatus();
    }
}
