/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseRepository {
    static volatile int field_b;
    private ResourceArchive field_d;
    static ResourceArchive field_e;
    private ResourceArchive field_a;
    private WeightedLruCache field_c;

    final QuickChatPhrase getQuickChatPhrase(int param0, int param1) {
        byte[] var4 = null;
        QuickChatPhrase var3 = (QuickChatPhrase) (this.field_c.getCachedValueAndRefreshRecency((long)param1, (byte) 95));
        if (var3 != null) {
          return var3;
        }
        if (param1 >= 32768) {
          var4 = this.field_d.getFile(false, 1, 32767 & param1);
        } else {
          var4 = this.field_a.getFile(false, 1, param1);
        }
        var3 = new QuickChatPhrase();
        if (var4 != null) {
          var3.decodePhrase(param0 + 7307, new PacketBuffer(var4));
        }
        if (32768 <= param1) {
          var3.markLinkedPhrasesGlobal(60);
        }
        this.field_c.putUnitWeightCacheValue(6565, (long)param1, var3);
        if (param0 == 25461) {
          return var3;
        }
        return (QuickChatPhrase) null;
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        int var1 = 97 / ((-10 - param0) / 39);
    }

    final static Sprite createSolidSquareSprite(int param0, int param1, int param2) {
        Sprite var6 = null;
        Sprite var3 = null;
        int var4 = 0;
        int var5 = MinerDisturbance.field_ab;
        if (param1 == 32768) {
          var6 = new Sprite(param0, param0);
          var3 = var6;
          for (var4 = 0; var3.field_D.length > var4; var4++) {
            var6.field_D[var4] = param2;
          }
          return var3;
        }
        return (Sprite) null;
    }

    private QuickChatPhraseRepository() throws Throwable {
        throw new Error();
    }

    static {
        field_b = 0;
    }
}
