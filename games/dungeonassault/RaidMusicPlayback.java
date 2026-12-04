/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaidMusicPlayback {
    static PacketBuffer field_d;
    static int field_a;
    static String field_b;
    static String field_c;

    final static void transitionMusicWithVolume(int param0, VolumeAdjustedMusicTrack param1, boolean param2, boolean param3) {
        if (param1 == null) {
          MusicTrack var5 = (MusicTrack) null;
          IndexedSpriteState.transitionToMusicTrack(86, param2, (MusicTrack) null, param0, 0);
          return;
        }
        if (!param3) {
          return;
        }
        try {
          IndexedSpriteState.transitionToMusicTrack(86, param2, param1.field_b, param0, param1.field_f);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "t.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void requestLoginScreen(boolean param0, int param1) {
        if (param1 == 0) {
          SkinnedButtonRenderer.openLoginDialogForMode(param0, param1 + 2591221, false);
          return;
        }
        RaidMusicPlayback.requestLoginScreen(true, 23);
        SkinnedButtonRenderer.openLoginDialogForMode(param0, param1 + 2591221, false);
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 == -11353) {
          field_c = null;
          field_b = null;
          return;
        }
        VolumeAdjustedMusicTrack var2 = (VolumeAdjustedMusicTrack) null;
        RaidMusicPlayback.transitionMusicWithVolume(56, (VolumeAdjustedMusicTrack) null, false, true);
        field_c = null;
        field_b = null;
    }

    static {
        field_b = "Dragons and Raids";
        field_c = "Heal this <%0>, restoring their abilities to normal, at a cost of <%1> Treasure.";
    }
}
