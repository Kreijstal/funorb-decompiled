/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MouseWheelInput {
    static RgbSprite field_g;
    static MultiStateSpriteButton field_a;
    static String[] field_f;
    static String[] field_b;
    static IntrusiveDeque field_e;
    static String field_c;
    static int field_d;

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        field_f = null;
        field_c = null;
        field_b = null;
        field_a = null;
        if (param0 < -93) {
          field_e = null;
          return;
        }
        MouseWheelInput.clearStaticReferences((byte) -115);
        field_e = null;
    }

    abstract void attach(byte param0, java.awt.Component param1);

    final static boolean isInstructionOptionEnabled(int param0, byte param1) {
        int var2 = ProgressMessageDialog.field_Fb[param0];
        if (var2 == 18) {
          return 0 < RaidActionResult.field_e ? true : false;
        }
        if (var2 == 19) {
          return RaidActionResult.field_e < -1 + DungeonTooltip.field_a.length ? true : false;
        }
        if (var2 == 26) {
          return RaidActionResult.field_e == 6 ? true : false;
        }
        if (25 == var2) {
          return RaidActionResult.field_e == 6 ? true : false;
        }
        if (var2 == 24) {
          return RaidActionResult.field_e == 6 ? true : false;
        }
        if (27 == var2) {
          if (6 != RaidActionResult.field_e) {
            return false;
          }
          if (ByteArrayPoolSupport.field_e) {
            return true;
          }
          return false;
        }
        if (param1 == -124) {
          return true;
        }
        field_g = (RgbSprite) null;
        return true;
    }

    abstract void detach(boolean param0, java.awt.Component param1);

    abstract int pollRotation(int param0);

    static {
        field_f = new String[]{null, "Also, there are different strategies that can be employed in combat. All <%raiders> can either <%advance>, <%charge>, or attempt to <%flee>.<br><br><%advance> orders your raider to enter a room normally.<br><br><%col_charge>Charging</col> is a more aggressive attack: one point of the raider's <%defence> is transferred to <%attack>."};
        field_b = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
        field_c = "Please Wait";
    }
}
