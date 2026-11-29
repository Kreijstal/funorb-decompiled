/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameLoginRequestState {
    static IntrusiveDeque field_d;
    static String field_b;
    static LoginCredentials field_c;
    static String field_a;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_a = null;
        if (param0 == 21230) {
          field_c = null;
          field_b = null;
          return;
        }
        field_d = (IntrusiveDeque) null;
        field_c = null;
        field_b = null;
    }

    final static void resumeLevelAfterPrompt(int param0) {
        QuickChatPhraseRepository.startSelectedLevel((byte) -39);
        TrigonometricLookupTables.field_g = false;
        if (param0 != -25319) {
          GameLoginRequestState.resumeLevelAfterPrompt(-108);
        }
    }

    static {
        field_b = "Waiting for patches";
        field_d = new IntrusiveDeque();
        field_c = null;
        field_a = "to keep fullscreen or";
    }
}
