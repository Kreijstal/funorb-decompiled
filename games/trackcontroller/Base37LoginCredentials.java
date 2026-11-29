/*
 * Decompiled by CFR-JS 0.4.0.
 */
class Base37LoginCredentials extends LoginCredentials {
    private String field_c;
    static int[] field_d;
    private long field_e;

    final void writeCredentials(byte param0, PacketBuffer param1) {
        try {
          if (param0 != -6) {
            Base37LoginCredentials.clearDeclaredStaticReferences((byte) 6);
          }
          param1.writeLong(this.field_e, 2147483647);
          param1.writeBase38String(this.field_c, param0 + 27939);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ec.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static Sprite buildFirstDecodedRgbSprite(int param0) {
        int var4_int = 0;
        int var5 = TrackController.field_F ? 1 : 0;
        int var1 = PendingAchievementSubmission.field_p[0] * AccountNameValidationResult.field_f[0];
        byte[] var2 = SliderWidget.field_M[0];
        int[] var3 = new int[var1];
        for (var4_int = param0; var4_int < var1; var4_int++) {
          var3[var4_int] = CrossfadingMidiPcmStream.field_z[RandomAccessCacheFile.bitwiseAnd((int) var2[var4_int], 255)];
        }
        Sprite var4 = new Sprite(NamedRgbSpriteLoader.field_a, CrossfadingMidiPcmStream.field_p, PlayerNameAndScoreState.field_f[0], OverlayAndReflectionConfiguration.field_a[0], PendingAchievementSubmission.field_p[0], AccountNameValidationResult.field_f[0], var3);
        HuffmanTextDecoder.clearSpriteDecodeBuffers(76);
        return var4;
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_d = null;
        if (param0 > -12) {
          Base37LoginCredentials.clearDeclaredStaticReferences((byte) -1);
        }
    }

    LoginCredentialKind getCredentialKind(boolean param0) {
        if (param0) {
          return (LoginCredentialKind) null;
        }
        return DisplayMode.field_a;
    }

    Base37LoginCredentials(long param0, String param1) {
        try {
          this.field_e = param0;
          this.field_c = param1;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ec.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
