/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatMessageBuffer {
    static ChatMessage[] field_a;
    static String field_c;
    static RgbSprite field_d;
    static int[] field_e;
    static String field_b;

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_e = null;
        field_c = null;
        if (param0 > 84) {
          field_b = null;
          field_d = null;
          return;
        }
        ChatMessageBuffer.initializeAccountMenuOnce(1);
        field_b = null;
        field_d = null;
    }

    final static void initializeAccountMenuOnce(int param0) {
        if (param0 != 22) {
          return;
        }
        if (VolumeAdjustedMusicTrack.field_d) {
          return;
        }
        VolumeAdjustedMusicTrack.field_d = ModalDialog.field_S;
        if (VolumeAdjustedMusicTrack.field_d) {
          InteractiveWidget.closeStartupAccountDialogs(94);
          SocialContactNode.initializeAccountMenuScreens(1);
        }
    }

    static {
        field_c = "Giant whirling blades concealed in the floor and walls of this room will slice less nimble raiders into chunks.<br><br>Trapped raiders permanently lose 3 <%defence>. (If <%defence> reduced to 0, the raider dies)";
        field_e = new int[]{5, 6, 22, 23, 9};
        field_b = "Loading animations";
    }
}
