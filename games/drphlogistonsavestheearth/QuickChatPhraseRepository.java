/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseRepository {
    private WeightedReferenceCache field_i;
    private ResourceArchive field_e;
    static int[] field_f;
    static java.awt.Image field_h;
    static PcmStreamMixer field_b;
    static HighscoreDisplayName[] field_d;
    static IndexedSprite[] field_g;
    static int[] field_j;
    private ResourceArchive field_c;
    static int field_a;

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_b = null;
        field_j = null;
        field_h = null;
        if (param0 < -52) {
          field_g = null;
          field_f = null;
          return;
        }
        QuickChatPhraseRepository.getLogoTimingOffset(115);
        field_g = null;
        field_f = null;
    }

    final QuickChatPhrase getQuickChatPhrase(int param0, byte param1) {
        byte[] var4 = null;
        QuickChatPhrase var3 = (QuickChatPhrase) (this.field_i.getAndTouchEntry(true, (long)param0));
        if (var3 != null) {
          return var3;
        }
        if (32768 > param0) {
          var4 = this.field_c.getFile(1, param0, (byte) 35);
        } else {
          var4 = this.field_e.getFile(1, 32767 & param0, (byte) 35);
        }
        QuickChatPhrase var5 = new QuickChatPhrase();
        if (var4 != null) {
          var5.decodeQuickChatPhrase(new PacketBuffer(var4), param1 + 74);
          if (32768 > param0) {
            if (param1 == -74) {
              this.field_i.putUnitWeight(var5, (long)param0, 117);
              return var5;
            }
            return (QuickChatPhrase) null;
          }
          var5.markResponseIdsAsGlobal((byte) 5);
          if (param1 == -74) {
            this.field_i.putUnitWeight(var5, (long)param0, 117);
            return var5;
          }
          return (QuickChatPhrase) null;
        }
        if (32768 <= param0) {
          var5.markResponseIdsAsGlobal((byte) 5);
          if (param1 == -74) {
            this.field_i.putUnitWeight(var5, (long)param0, 117);
            return var5;
          }
          return (QuickChatPhrase) null;
        }
        if (param1 == -74) {
          this.field_i.putUnitWeight(var5, (long)param0, 117);
          return var5;
        }
        return (QuickChatPhrase) null;
    }

    final static int getLogoTimingOffset(int param0) {
        if (param0 != -1) {
          field_h = (java.awt.Image) null;
          return AccountNameEncoding.field_b;
        }
        return AccountNameEncoding.field_b;
    }

    private QuickChatPhraseRepository() throws Throwable {
        throw new Error();
    }

    static {
        int var0 = 0;
        field_f = new int[128];
        field_j = new int[]{-1, -1, -1, -1, -1, 21, -1, 29, -1, -1, -1, 33, -1, -1, -1, 47, 51, 55, 61, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        field_d = new HighscoreDisplayName[255];
        for (var0 = 0; field_d.length > var0; var0++) {
          field_d[var0] = new HighscoreDisplayName();
        }
    }
}
