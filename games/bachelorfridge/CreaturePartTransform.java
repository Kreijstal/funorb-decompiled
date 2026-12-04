/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreaturePartTransform {
    static String field_g;
    static int field_c;
    static boolean field_i;
    int field_l;
    int field_e;
    int field_h;
    int field_j;
    static String field_k;
    int field_d;
    static CreatureType[] field_a;
    static UiComponent field_f;
    static String field_b;

    final static void updateLobbyFrameWithDefaultColors(boolean param0, int param1, int param2, int param3, boolean param4, int param5, boolean param6, boolean param7, int param8, boolean param9, int param10, int param11) {
        if (param10 >= 107) {
          ChatInputPrompt.updateLobbyInterfaceFrame(16777215, param7, param11, param3, param0, param5, param1, param4, param8, 16777215, param6, param2, false, param9);
          return;
        }
        field_b = (String) null;
        ChatInputPrompt.updateLobbyInterfaceFrame(16777215, param7, param11, param3, param0, param5, param1, param4, param8, 16777215, param6, param2, false, param9);
    }

    CreaturePartTransform(int param0, int param1) {
        this.field_h = param0;
        this.field_l = param1;
    }

    public static void releaseStatics(int param0) {
        field_a = null;
        field_f = null;
        field_k = null;
        field_g = null;
        field_b = null;
        if (param0 != 17733) {
          CreaturePartTransform.updateLobbyFrameWithDefaultColors(false, -37, 15, -89, true, 19, true, true, 68, false, -72, 72);
        }
    }

    static {
        field_c = 0;
        field_k = "Players: ";
        field_a = new CreatureType[50];
        field_g = "Unable to connect to the data server. Please check any firewall you are using.";
        field_b = "Players: <%0>/<%1>";
    }
}
