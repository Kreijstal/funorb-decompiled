/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatDefinitionCache {
    private ResourceArchive field_b;
    private WeightedObjectCache field_f;
    static String field_a;
    static String field_c;
    static String field_d;
    static int field_e;
    private ResourceArchive field_h;
    static String field_g;

    public static void resetStaticState(int param0) {
        field_a = null;
        field_g = null;
        field_d = null;
        field_c = null;
        if (param0 != -32769) {
          field_e = -110;
        }
    }

    private QuickChatDefinitionCache() throws Throwable {
        throw new Error();
    }

    final QuickChatPhraseDefinition loadQuickChatPhrase(int param0, int param1) {
        QuickChatPhraseDefinition var3;
        byte[] var4;
        QuickChatPhraseDefinition var3Lifetime1;
        var3 = (QuickChatPhraseDefinition) (this.field_f.get((long)param0, 106));
        if (var3 != null) {
          return var3;
        }
        if (param1 >= ~param0) {
          var4 = this.field_h.getFile(1, true, 32767 & param0);
        } else {
          var4 = this.field_b.getFile(1, true, param0);
        }
        var3Lifetime1 = new QuickChatPhraseDefinition();
        if (var4 != null) {
          var3Lifetime1.decode(new PacketBuffer(var4), 125);
        }
        if (param0 >= 32768) {
          var3Lifetime1.markLinkedPhrasesAsExtended(-73);
        }
        this.field_f.put(var3Lifetime1, 1, (long)param0);
        return var3Lifetime1;
    }

    final static void setMembershipLogoSprite(Sprite param0, int param1) {
        try {
          SoundCache.field_e = param0;
          int var2_int = -12 / ((-36 - param1) / 50);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ta.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_c = "Player";
        field_d = "Cancel";
        field_a = "EASY";
        field_g = "Music: ";
    }
}
