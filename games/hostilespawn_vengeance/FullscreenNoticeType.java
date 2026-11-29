/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static int field_g;
    static String field_f;
    static int field_c;
    static String field_e;
    static int[] field_b;
    static int field_d;
    static String field_h;
    static String field_a;

    final static void unpackClampedTwoBitSettings(int param0, int param1) {
        GuestPlayConfirmationForm.field_I = (param1 & 63) >> 4;
        if (2 < GuestPlayConfirmationForm.field_I) {
          GuestPlayConfirmationForm.field_I = 2;
          DualLinkNode.field_p = (12 & param1) >> 2;
          MissionBriefingScreen.field_h = param1 & 3;
          if (param0 == -1631279870) {
            if (!(DualLinkNode.field_p <= 2)) {
              DualLinkNode.field_p = 2;
            }
            if (2 >= MissionBriefingScreen.field_h) {
              return;
            }
            MissionBriefingScreen.field_h = 2;
            return;
          }
          FullscreenNoticeType.unpackClampedTwoBitSettings(-111, -22);
          if (!(DualLinkNode.field_p <= 2)) {
            DualLinkNode.field_p = 2;
          }
          if (2 < MissionBriefingScreen.field_h) {
            MissionBriefingScreen.field_h = 2;
            return;
          }
          return;
        }
        DualLinkNode.field_p = (12 & param1) >> 2;
        MissionBriefingScreen.field_h = param1 & 3;
        if (param0 != -1631279870) {
          FullscreenNoticeType.unpackClampedTwoBitSettings(-111, -22);
          if (!(DualLinkNode.field_p <= 2)) {
            DualLinkNode.field_p = 2;
          }
          if (2 >= MissionBriefingScreen.field_h) {
            return;
          }
          MissionBriefingScreen.field_h = 2;
          return;
        }
        if (!(DualLinkNode.field_p <= 2)) {
          DualLinkNode.field_p = 2;
        }
        if (2 >= MissionBriefingScreen.field_h) {
          return;
        }
        MissionBriefingScreen.field_h = 2;
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        if (param0 >= -32) {
          return;
        }
        field_h = null;
        field_e = null;
        field_a = null;
        field_b = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void printClientError(String param0, byte param1) {
        if (param1 == 19) {
          System.out.println("Error: " + GameMenuController.replaceLiteralText(param0, "%0a", "\n", param1 - 139));
          return;
        }
        field_d = 100;
        System.out.println("Error: " + GameMenuController.replaceLiteralText(param0, "%0a", "\n", param1 - 139));
    }

    static {
        field_c = 0;
        field_g = 0;
        field_f = "Game play";
        field_d = 50;
        field_h = "Please wait...";
        field_e = "Continue";
        field_a = "BRIEFING";
    }
}
