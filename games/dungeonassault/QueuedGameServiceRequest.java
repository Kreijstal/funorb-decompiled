/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QueuedGameServiceRequest extends IntrusiveNode {
    static double field_j;
    int field_k;
    int field_m;
    static boolean field_l;
    static VolumeAdjustedMusicTrack field_o;
    static String field_n;
    static String field_i;

    final static void decreaseMusicVolumeStep(boolean param0) {
        int var1 = 0;
        if (DelegatingCanvas.field_d <= 32) {
          SocketConnector.setMusicVolume(0, false);
        } else {
          var1 = DelegatingCanvas.field_d % 32;
          if (0 == var1) {
            var1 = 32;
          }
          SocketConnector.setMusicVolume(-var1 + DelegatingCanvas.field_d, false);
        }
        if (param0) {
          return;
        }
        field_i = (String) null;
    }

    private QueuedGameServiceRequest() throws Throwable {
        throw new Error();
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_o = null;
        field_i = null;
        field_n = null;
        if (param0 != 1) {
          QueuedGameServiceRequest.clearDeclaredStaticReferences(-38);
        }
    }

    static {
        field_l = false;
        field_j = Math.atan2(1.0, 0.0);
        field_n = "Dryads are tree nymphs, specifically of oak trees; these creatures of trees and wood can move swiftly and unnoticed through dungeons.";
        field_i = "Select a raider to cast a Glamour upon";
    }
}
