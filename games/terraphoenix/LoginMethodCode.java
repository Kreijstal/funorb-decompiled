/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginMethodCode {
    static int field_d;
    int field_c;
    static String field_e;
    static StartupMesh[] field_b;
    static String field_a;

    final static void showAccountCreationForm(byte param0) {
        if (param0 < 121) {
          return;
        }
        if (LoginCredentials.field_b == null) {
          RichTextLayout.field_s = new DisplayNameSelectionPanel();
          HighscoreAndMembershipAssets.field_f.replaceContent(RichTextLayout.field_s, -24);
          return;
        }
        LoginCredentials.field_b.closeDialog((byte) -126);
        RichTextLayout.field_s = new DisplayNameSelectionPanel();
        HighscoreAndMembershipAssets.field_f.replaceContent(RichTextLayout.field_s, -24);
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_b = null;
        if (param0 > -47) {
          return;
        }
        field_e = null;
    }

    final static boolean pollLengthPrefixedGamePacket(byte param0) {
        if (param0 >= -8) {
          LoginMethodCode.clearStaticReferences((byte) 60);
        }
        if (IncomingPacketState.field_d == -1) {
          if (!FrameTimer.tryReadGameConnectionBytes(-127, 1)) {
            return false;
          }
          IncomingPacketState.field_d = LevelEditor.field_j.readUnsignedByte(-16384);
          LevelEditor.field_j.position = 0;
        }
        if (IncomingPacketState.field_d != -2) {
          return FrameTimer.tryReadGameConnectionBytes(-122, IncomingPacketState.field_d);
        }
        if (!FrameTimer.tryReadGameConnectionBytes(-104, 2)) {
          return false;
        }
        IncomingPacketState.field_d = LevelEditor.field_j.readUnsignedShort(-25578);
        LevelEditor.field_j.position = 0;
        return FrameTimer.tryReadGameConnectionBytes(-122, IncomingPacketState.field_d);
    }

    LoginMethodCode(int param0) {
        this.field_c = param0;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static boolean isAccountCreationOptionEnabled(int param0) {
        if (param0 > -116) {
          field_a = (String) null;
          return PcmPlayerPump.field_c;
        }
        return PcmPlayerPump.field_c;
    }

    static {
        field_e = "    Ground level";
        field_a = "Right click to return to move mode";
    }
}
