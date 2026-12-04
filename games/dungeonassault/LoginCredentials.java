/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static RgbSprite field_h;
    static ClientWidgetTheme field_a;
    static DungeonImageButton field_b;
    static volatile int field_g;
    static QuickChatParameterType field_c;
    static int[] field_e;
    static String field_d;
    static int field_f;
    static AsyncUrlDownload field_i;
    static String field_k;
    static String field_j;

    final static void writeHighscoreLookupPacket(int param0, int param1, HighscoreLookupRequest param2) {
        CipherPacketBuffer var3 = null;
        RuntimeException var3_ref = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = DungeonRoomType.field_B;
          var3.writeCipheredByte((byte) -118, param0);
          var3.writeByte(6, 5);
          var3.writeByte(6, 0);
          var3.writeShort(param2.field_k, -125);
          var3.writeByte(6, param2.field_l);
          var3.writeByte(6, param2.field_p);
          if (param1 < -122) {
            return;
          }
          field_d = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_5_0 = var3_ref;
          stackIn_5_1 = new StringBuilder().append("hl.I(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final static int parseSignedIntInRadix(int param0, CharSequence param1, int param2) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -119) {
            LoginCredentials.showLoginProgressNotice(true);
          }
          stackIn_3_0 = ProgressUpdateRequest.parseIntInRadix(param1, true, param2, 3703);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("hl.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearLoginSupportReferences(int param0) {
        field_b = null;
        field_d = null;
        field_a = null;
        field_i = null;
        field_c = null;
        field_e = null;
        field_k = null;
        if (param0 > 49) {
          field_j = null;
          field_h = null;
          return;
        }
        HighscoreLookupRequest var2 = (HighscoreLookupRequest) null;
        LoginCredentials.writeHighscoreLookupPacket(110, 75, (HighscoreLookupRequest) null);
        field_j = null;
        field_h = null;
    }

    abstract void writeLoginCredentials(PacketBuffer param0, byte param1);

    abstract LoginRequestType getLoginRequestType(int param0);

    final static void showLoginProgressNotice(boolean param0) {
        IndexedParticleEmitter.field_w.closeAllDialogs(1);
        if (param0) {
          if (MusicPatchPcmStream.field_r == null) {
            MusicPatchPcmStream.field_r = new ProgressDialog(IndexedParticleEmitter.field_w, DecodedSpritePixelBuffers.field_o);
          }
          IndexedParticleEmitter.field_w.showDialog(MusicPatchPcmStream.field_r, -1);
          return;
        }
        field_a = (ClientWidgetTheme) null;
        if (MusicPatchPcmStream.field_r == null) {
          MusicPatchPcmStream.field_r = new ProgressDialog(IndexedParticleEmitter.field_w, DecodedSpritePixelBuffers.field_o);
        }
        IndexedParticleEmitter.field_w.showDialog(MusicPatchPcmStream.field_r, -1);
    }

    static {
        field_g = 0;
        field_c = new QuickChatParameterType(0, 2, 2, 1);
        field_k = "Enter the name of the player you wish to find in the Dragons of Renown table";
        field_e = new int[]{45, 210, 490, 630, 850, 1010, 1305, 1475, 1665};
        field_j = "The pit in this room may be shallow, but it's full of metal nails waiting to shred a careless raider.<br><br>Trapped raiders permanently lose 1 <%defence>. (If <%defence> reduced to 0, the raider dies)";
        field_d = "<%col_detect>Detect +1 to all monsters.</col>";
    }
}
