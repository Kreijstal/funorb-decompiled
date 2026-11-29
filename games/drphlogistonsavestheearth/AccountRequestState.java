/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestState {
    static long[] field_e;
    static long[][] field_c;
    static IndexedSprite[] field_a;
    static IndexedSprite[] field_b;
    static IndexedSprite field_d;

    final static void openLoginDialog(int param0, boolean param1) {
        FullscreenFocusCanvas.showLoginDialog((byte) -50, param1, false);
        int var2 = -4 / ((-61 - param0) / 60);
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static String replaceTextOccurrences(String param0, byte param1, String param2, String param3) {
        int var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param1 != 127) {
          field_e = (long[]) null;
        }
        int var4 = param3.indexOf(param0);
        while (-1 != var4) {
          param3 = param3.substring(0, var4) + param2 + param3.substring(param0.length() + var4);
          var4 = param3.indexOf(param0, var4 + param2.length());
        }
        return param3;
    }

    final static void compactFaceDepthBuckets(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var1_int = ConnectionTimingSupport.field_w[param0];
          for (var2 = 1; ConnectionTimingSupport.field_w.length > var2; var2++) {
            var3 = ConnectionTimingSupport.field_w[var2];
            ArrayBlockSupport.copyIntRange(Cp1252TextSupport.field_c, var2 << 4, Cp1252TextSupport.field_c, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "qb.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        field_a = null;
        if (param0) {
          return;
        }
        field_d = null;
        field_c = (long[][]) null;
        field_b = null;
    }

    static {
        int var1 = 0;
        long var2 = 0L;
        long var4 = 0L;
        long var6 = 0L;
        long var8 = 0L;
        long var10 = 0L;
        long var12 = 0L;
        int var14 = 0;
        field_e = new long[11];
        field_c = new long[8][256];
        int var0 = 0;
        while (var0 < 256) {
            var1 = "ᠣ웨螸ŏ㚦틵祯酒悼鮎ꌌ笵ᷠퟂ⹋﹗ᕷ㟥鿰䫚壉⤊놠殅뵝ჴ쬾է䆋Ᵹ闘ﯮ籦\udd17䞞쨭뼇굚茳挂ꩱ젙䧙守騦㊰햀뻍㑈ｺ遟⁨᪮둔錢擱猒䀈쏬\udba1贽需켫皂혛떯橐䗳ワ㽕ꋪ斺⿀\ude1c﵍鉵ڊ닦ฟ拔ꢖ暈╙葲㥌幸㢌톥댡鰞䏇ﰄ写洍﫟縤㮫츑轎럫㲁铷뤓ⳓ쐃噄義⪻셓\udc0b鵬ㅴ겉ᓡᘺ椉炶탭챂颤⡜".charAt(var0 / 2);
            var2 = (var0 & 1) != 0 ? (long)(255 & var1) : (long)(var1 >>> 8);
            var4 = var2 << 1;
            if (!(var4 < 256L)) {
                var4 = var4 ^ 285L;
            }
            var6 = var4 << 1;
            if (var6 >= 256L) {
                var6 = var6 ^ 285L;
            }
            var8 = var2 ^ var6;
            var10 = var6 << 1;
            if (var10 >= 256L) {
                var10 = var10 ^ 285L;
            }
            var12 = var10 ^ var2;
            field_c[0][var0] = ArchiveNetworkClient.bitwiseOr(var12, ArchiveNetworkClient.bitwiseOr(var4 << 8, ArchiveNetworkClient.bitwiseOr(var8 << 16, ArchiveNetworkClient.bitwiseOr(ArchiveNetworkClient.bitwiseOr(ArchiveNetworkClient.bitwiseOr(var6 << 40, ArchiveNetworkClient.bitwiseOr(var2 << 48, var2 << 56)), var2 << 32), var10 << 24))));
            for (var14 = 1; var14 < 8; var14++) {
                field_c[var14][var0] = ArchiveNetworkClient.bitwiseOr(field_c[var14 - 1][var0] >>> 8, field_c[-1 + var14][var0] << 56);
            }
            var0++;
        }
        field_e[0] = 0L;
        for (var0 = 1; var0 <= 10; var0++) {
            var1 = (var0 - 1) * 8;
            field_e[var0] = GuestPlayConfirmationForm.bitwiseXor(GuestPlayConfirmationForm.bitwiseXor(GuestPlayConfirmationForm.bitwiseXor(GuestPlayConfirmationForm.bitwiseXor(SocialContact.bitwiseAnd(4278190080L, field_c[4][4 + var1]), GuestPlayConfirmationForm.bitwiseXor(SocialContact.bitwiseAnd(1095216660480L, field_c[3][var1 + 3]), GuestPlayConfirmationForm.bitwiseXor(GuestPlayConfirmationForm.bitwiseXor(SocialContact.bitwiseAnd(71776119061217280L, field_c[1][1 + var1]), SocialContact.bitwiseAnd(field_c[0][var1], -72057594037927936L)), SocialContact.bitwiseAnd(280375465082880L, field_c[2][2 + var1])))), SocialContact.bitwiseAnd(field_c[5][5 + var1], 16711680L)), SocialContact.bitwiseAnd(65280L, field_c[6][6 + var1])), SocialContact.bitwiseAnd(field_c[7][var1 + 7], 255L));
        }
    }
}
