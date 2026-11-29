/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class TypeZeroEncodedNameCredentials extends EncodedNameLoginCredentials {
    static Random field_n;
    static boolean field_p;
    static String field_o;
    static String field_s;
    static String field_u;
    static int[] field_r;
    static String field_q;
    static LobbyWidget field_v;
    static int field_t;

    TypeZeroEncodedNameCredentials(long param0, String param1) {
        super(param0, param1);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_u = null;
        field_v = null;
        field_n = null;
        field_r = null;
        field_q = null;
        field_s = null;
        if (param0 == 10) {
          field_o = null;
          return;
        }
        field_u = (String) null;
        field_o = null;
    }

    final LoginCredentialType getCredentialType(byte param0) {
        if (param0 <= 27) {
          field_s = (String) null;
          return LobbyWidgetNode.field_t;
        }
        return LobbyWidgetNode.field_t;
    }

    final static String formatCookieExpiryDate(int param0, long param1) {
        MusicPatchPcmStream.field_u.setTime(new Date(param1));
        int var3 = MusicPatchPcmStream.field_u.get(7);
        int var4 = MusicPatchPcmStream.field_u.get(param0);
        int var5 = MusicPatchPcmStream.field_u.get(2);
        int var6 = MusicPatchPcmStream.field_u.get(1);
        int var7 = MusicPatchPcmStream.field_u.get(11);
        int var8 = MusicPatchPcmStream.field_u.get(12);
        int var9 = MusicPatchPcmStream.field_u.get(13);
        return HuffmanCodec.field_f[var3 - 1] + ", " + var4 / 10 + var4 % 10 + "-" + FullscreenNoticeType.field_a[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var8 / 10 + var8 % 10 + ":" + var9 / 10 + var9 % 10 + " GMT";
    }

    static {
        field_o = "<%0> has withdrawn the request to join.";
        field_n = new Random();
        field_s = "Accept";
        field_r = new int[256];
        field_q = "There are no valid types of game that match your preferences.";
        field_u = "Waiting for instruments";
    }
}
