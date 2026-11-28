/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyDisplayNames {
    static long field_a;
    static String[] field_b;

    final static int countSetBits(boolean param0, int param1) {
        param1 = (1431655765 & param1) + ((param1 & -1431655766) >>> 1);
        param1 = (858993459 & param1) + (param1 >>> 2 & -214748365);
        param1 = param1 + (param1 >>> 4) & 252645135;
        param1 = param1 + (param1 >>> 8);
        param1 = param1 + (param1 >>> 16);
        if (!param0) {
          return 255 & param1;
        }
        return 13;
    }

    public static void resetStaticState(int param0) {
        field_b = null;
        if (param0 != 255) {
          field_a = -56L;
        }
    }

    static {
        field_b = new String[]{null, "F1", "F2", "F3", "F4", "F5", "F6", "F7", "F8", "F9", "F10", "F11", "F12", "Esc", null, null, "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", "-", "=", "`", null, null, null, "Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P", "[", "]", null, null, null, null, "A", "S", "D", "F", "G", "H", "J", "K", "L", ";", "'", "#", null, null, null, null, "Z", "X", "C", "V", "B", "N", "M", "<", ">", "/", "\\", null, null, null, null, null, "Tab", "Shift", "Ctrl", "Space", "Enter", "Backspace", "Alt", "Keypad +", "Keypad -", "Keypad *", "Keypad /", "Keypad 5", null, null, null, null, "Left Arrow", "Right Arrow", "Up Arrow", "Down Arrow", "Insert", "Delete", "Home", "End", "Page Up", "Page Down", null, null, null, null, null, null};
    }
}
