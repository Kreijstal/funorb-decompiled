/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatMessage {
    int field_a;
    int field_h;
    private boolean field_d;
    private String field_c;
    int[] field_f;
    int field_k;
    static String field_b;
    private long field_g;
    String field_i;
    static int[] field_e;
    private int field_j;

    final static String getLoginPassword(int param0) {
        if (param0 > -34) {
          field_e = (int[]) null;
        }
        if (MultiplayerLeaderboardRequest.field_g == DialWidget.field_B) {
          return AccountServiceResponseHandler.field_b;
        }
        return SingleChildWidgetContainer.field_w;
    }

    final int getVisibilityLevel(byte param0) {
        int var2;
        var2 = 35 % ((-36 - param0) / 53);
        if (!this.field_d && (this.field_h != 2 ||
          this.field_j <= 0)) {
          if (SoundCache.field_c == this.field_g) {
            return 1;
          }
          if (ProgressDialog.field_V != 2) {
            return 0;
          }
          if (WidgetTheme.hasKnownPlayerName(this.field_c, (byte) 126)) {
            return 1;
          }
          return 0;
        }
        return 2;
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 3 / ((param0 + 51) / 53);
        field_e = null;
        field_b = null;
    }

    ChatMessage(boolean param0) {
        this.field_i = AlphaWidgetContainer.field_D;
        this.field_k = MusicPatchPcmStream.field_n;
        this.field_j = DirectByteStorage.field_c;
        this.field_c = ArchiveIndex.field_i;
        this.field_g = AlternateUsernameLoginCredentials.field_f;
        this.field_a = ImageProducerRasterBuffer.field_n;
        this.field_h = WeightedCacheEntry.field_o;
        if (!param0) {
          this.field_f = null;
        } else {
          this.field_f = LoginHandshakeStage.field_c;
        }
        this.field_d = EditableTextField.field_I;
    }

    static {
    }
}
