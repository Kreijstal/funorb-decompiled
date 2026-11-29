/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MatchPointerControl {
    static String field_h;
    static boolean field_g;
    static boolean field_j;
    static BinaryBitmapFont field_a;
    boolean field_e;
    boolean field_f;
    boolean field_d;
    int field_i;
    int field_c;
    int field_k;
    int field_l;
    static int field_b;

    public static void clearStaticReferences(byte param0) {
        field_h = null;
        field_a = null;
        if (param0 != -100) {
          MatchPointerControl.clearStaticReferences((byte) -25);
        }
    }

    final static void writeHighscoreTableRequestPacket(int param0, int param1, HighscoreQuery param2) {
        BitPacketBuffer var3 = null;
        try {
          var3 = EditableTextField.field_U;
          var3.writeCipheredByte(param0, -126);
          var3.writeByte(5, (byte) -108);
          var3.writeByte(0, (byte) -120);
          int var4 = -54 / ((-22 - param1) / 58);
          var3.writeShort(param2.field_j, 114);
          var3.writeByte(param2.field_k, (byte) -111);
          var3.writeByte(param2.field_m, (byte) -62);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "pk.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    boolean containsPointer(byte param0) {
        if (param0 != -9) {
          return false;
        }
        if (BufferedSocket.field_k < this.field_i) {
          return false;
        }
        if (this.field_k > ClientAudioAndRenderSupport.field_b) {
          return false;
        }
        if (this.field_l + this.field_i < BufferedSocket.field_k) {
          return false;
        }
        if (this.field_c + this.field_k >= ClientAudioAndRenderSupport.field_b) {
          return true;
        }
        return false;
    }

    final static void updateChatPanelPosition(int param0, int param1) {
        int var3 = 0;
        int var4 = 0;
        int var2 = 101 / ((23 - param1) / 42);
        VertexNormalAccumulator.field_a = param0;
        if (CachedArchiveSource.field_F != LoginCredentialType.field_b) {
          var3 = LoginCredentialType.field_b * LoginCredentialType.field_b;
          var4 = var3 - CachedArchiveSource.field_F * CachedArchiveSource.field_F;
          param0 = param0 + var4 * (Chess.field_E - param0) / var3;
        }
        AccountNameAvailabilityValidator.field_m.setWidgetBounds(ReflectionCheckRequest.field_x, 640, -2147483648, 120, param0);
        ClientDisplaySupport.layoutLobbyChatAndQuickChat(5, 640, 0, 22478, BirthDateValidator.field_g, Chess.field_E - 24, QuickChatPhraseCache.field_e);
    }

    MatchPointerControl() {
        this.field_f = false;
        this.field_e = true;
        this.field_d = false;
    }

    static {
        field_h = "Best";
        field_b = -1;
    }
}
