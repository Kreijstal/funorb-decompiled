/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeFoodInstructionText extends LobbySpectateAndArchiveState {
    static String field_m;
    static String field_n;
    static InputValidationResult field_o;
    static String[] field_p;
    static int field_l;

    public static void releaseStatics(int param0) {
        field_o = null;
        field_m = null;
        field_n = null;
        field_p = null;
        if (param0 != 28075) {
          field_m = (String) null;
        }
    }

    final static int getValidationFlagLength(byte param0) {
        if (param0 > -64) {
          field_p = (String[]) null;
          return 1;
        }
        return 1;
    }

    static {
        field_m = "Certain creatures will eat certain foods, the key to Bachelor Fridge is figuring out what your creatures want to eat.";
        field_n = "Fish";
        field_o = new InputValidationResult();
    }
}
