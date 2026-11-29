/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreRequest extends IntrusiveNode {
    int field_q;
    int[][] field_n;
    boolean field_t;
    static Sprite field_u;
    static String field_o;
    static int field_s;
    int field_r;
    int field_v;
    String[][] field_p;

    final static Sprite[] createSolidColorNineSlice(int param0, int param1, int param2, int param3, byte param4) {
        Sprite[] var7 = new Sprite[9];
        Sprite[] var5 = var7;
        Sprite dupTemp$0 = QuickChatPhraseRepository.createSolidSquareSprite(param1, 32768, param2);
        var7[6] = dupTemp$0;
        var5[3] = dupTemp$0;
        var5[2] = dupTemp$0;
        var5[1] = dupTemp$0;
        var5[0] = dupTemp$0;
        Sprite dupTemp$1 = QuickChatPhraseRepository.createSolidSquareSprite(param1, 32768, param3);
        var7[8] = dupTemp$1;
        var5[7] = dupTemp$1;
        var5[5] = dupTemp$1;
        int var6 = -81 % ((param4 - 40) / 61);
        if (param0 != 0) {
          var7[4] = QuickChatPhraseRepository.createSolidSquareSprite(64, 32768, param0);
        }
        return var5;
    }

    public static void resetStaticState(int param0) {
        if (param0 >= -36) {
          field_s = 80;
          field_u = null;
          field_o = null;
          return;
        }
        field_u = null;
        field_o = null;
    }

    final static void writeHighscoreRequestPacket(byte param0, int param1, HighscoreRequest param2) {
        CipherPacketBuffer var3 = null;
        try {
          var3 = OutgoingGamePacketState.field_c;
          var3.writeCipheredByte((byte) -111, param1);
          var3.writeByte(5, param0 + 25438);
          var3.writeByte(0, 25564);
          var3.writeShort(param0, param2.field_q);
          var3.writeByte(param2.field_r, 25564);
          var3.writeByte(param2.field_v, 25564);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "lc.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    HighscoreRequest() {
    }

    static {
        field_u = new Sprite(270, 70);
        field_o = "The Super Volcano Expansion";
        field_s = -1;
    }
}
