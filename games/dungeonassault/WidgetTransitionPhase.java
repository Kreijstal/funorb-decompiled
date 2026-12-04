/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetTransitionPhase {
    static RenownRankingEntry[] field_d;
    static String field_b;
    static long field_c;
    static IndexedSprite field_f;
    static String field_e;
    static String field_g;
    static String field_a;

    final static PcmStreamMixer getGlobalAudioMixer(byte param0) {
        if (param0 <= 119) {
          field_a = (String) null;
          return IntrusiveNodeHashTable.field_j;
        }
        return IntrusiveNodeHashTable.field_j;
    }

    final static Boolean takeAccountEmailValidationResult(byte param0) {
        Boolean var1 = AchievementScreenEffects.field_e;
        AchievementScreenEffects.field_e = null;
        if (param0 != 92) {
          WidgetTransitionPhase.getGlobalAudioMixer((byte) 42);
          return var1;
        }
        return var1;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_f = null;
        if (param0 < 19) {
          return;
        }
        field_d = null;
        field_b = null;
        field_g = null;
        field_e = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = "Saurus Slink";
        field_e = "<col=FF0000>Lethal</col>, if raider fails a defence roll.";
        field_a = "Player";
        field_g = "You have 1 unread message!";
    }
}
