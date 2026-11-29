/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseLoader {
    private ResourceArchive field_d;
    private WeightedLruCache field_g;
    static EmailValidationError field_a;
    static int field_f;
    private ResourceArchive field_b;
    static String[] field_c;
    static String[] field_e;

    final QuickChatPhrase getPhrase(int param0, int param1) {
        QuickChatPhrase var3;
        byte[] var4;
        QuickChatPhrase var5;
        var3 = (QuickChatPhrase) (this.field_g.get((long)param1, 0));
        if (var3 != null) {
          return var3;
        }
        if (32768 > param1) {
          var4 = this.field_d.getFile(1, -27493, param1);
        } else {
          var4 = this.field_b.getFile(1, param0 ^ -48, 32767 & param1);
        }
        var5 = new QuickChatPhrase();
        if (param0 != 27467) {
          this.getPhrase(-98, 88);
        }
        if (var4 != null) {
          var5.decodeQuickChatPhrase(new PacketBuffer(var4), 0);
        }
        if (param1 >= 32768) {
          var5.markExtendedPhraseLinks((byte) -80);
        }
        this.field_g.putWithUnitWeight(var5, -25253, (long)param1);
        return var5;
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != 114) {
          QuickChatPhraseLoader.clearStaticReferences((byte) -124);
          field_c = null;
          field_e = null;
          return;
        }
        field_c = null;
        field_e = null;
    }

    private QuickChatPhraseLoader() throws Throwable {
        throw new Error();
    }

    static {
        field_c = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
        field_a = new EmailValidationError();
        field_e = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
    }
}
