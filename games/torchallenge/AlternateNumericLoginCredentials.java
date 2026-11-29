/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateNumericLoginCredentials extends NumericLoginCredentials {
    static int field_i;
    static Sprite field_j;
    static String field_k;

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_j = null;
        if (param0 != 12) {
          field_k = (String) null;
        }
    }

    final static ContactEntry findContactByNormalizedName(int param0, String param1) {
        String var2 = null;
        ContactEntry var3 = null;
        String var4 = null;
        int var5 = 0;
        CharSequence var6 = null;
        CharSequence var7 = null;
        ContactEntry stackIn_10_0 = null;
        ContactEntry stackIn_19_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          if (SocketConnector.field_e == null) {
            return null;
          }
          if (param1 == null) {
            return null;
          }
          if (param1.length() == 0) {
            return null;
          }
          var6 = (CharSequence) ((Object) param1);
          var2 = EmailFormatValidator.normalizeAccountName(var6, (byte) 21);
          if (param0 != 0) {
            stackIn_10_0 = (ContactEntry) null;
            return stackIn_10_0;
          }
          if (var2 == null) {
            return null;
          }
          var3 = (ContactEntry) (SocketConnector.field_e.findFirstForKey(true, (long)var2.hashCode()));
          while (true) {
            if (var3 == null) {
              return null;
            }
            var7 = (CharSequence) ((Object) var3.field_F);
            var4 = EmailFormatValidator.normalizeAccountName(var7, (byte) 21);
            if (!var4.equals(var2)) {
              var3 = (ContactEntry) (SocketConnector.field_e.findNextForKey((byte) 125));
              continue;
            }
            break;
          }
          stackIn_19_0 = var3;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_24_0 = var2_ref;
          stackIn_24_1 = new StringBuilder().append("ri.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final LoginCredentialKind getCredentialKind(boolean param0) {
        if (!param0) {
          AlternateNumericLoginCredentials.clearStaticReferences(-27);
          return ValidationStatusWidget.field_V;
        }
        return ValidationStatusWidget.field_V;
    }

    final static void finishTimedSoundLoop(int param0) {
        int var2 = 0;
        int var2Lifetime1;
        if (MusicPatchPcmStream.field_p != null) {
          WeightedLruCache.removeChildAudioStream((byte) 15, MusicPatchPcmStream.field_p);
        }
        MusicPatchPcmStream.field_p = null;
        OverlayLayoutState.field_a = null;
        PcmSample var1 = LevelSelectionAndSoundState.field_h[10];
        if (param0 >= 122) {
          var2 = MusicPatchEnvelope.field_g[10];
          ClientTimingAndPlayback.playSoundEffectAtRate(-118, var1, var2);
          return;
        }
        field_j = (Sprite) null;
        var2Lifetime1 = MusicPatchEnvelope.field_g[10];
        ClientTimingAndPlayback.playSoundEffectAtRate(-118, var1, var2Lifetime1);
    }

    final static void queueAccountPageAction(String param0, byte param1) {
        try {
          WidgetStyleProperties.field_P = param0;
          TextFieldFrameRenderer.setPendingAccountDialogAction(true, 12);
          int var2_int = -108 / ((param1 + 3) / 57);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ri.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    AlternateNumericLoginCredentials(long param0, String param1) {
        super(param0, param1);
    }

    static {
        field_i = -1;
        field_k = "Confirm Password: ";
    }
}
