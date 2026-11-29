/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingLeaderboardAcknowledgement extends IntrusiveNode {
    static PacketBuffer field_h;
    static boolean field_g;
    int field_m;
    static volatile boolean field_j;
    static RgbSprite[] field_n;
    static PcmStreamMixer field_k;
    static String field_i;
    int field_l;

    final static void openLoginDialogWithGuestOption(byte param0, boolean param1) {
        AccountScreenAndDateResources.openLoginDialogWithoutPrefill(param1, (byte) -2, false);
        if (param0 != 59) {
          field_g = true;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_n = null;
        field_i = null;
        field_k = null;
        field_h = null;
        if (param0 != 256) {
          field_i = (String) null;
        }
    }

    private PendingLeaderboardAcknowledgement() throws Throwable {
        throw new Error();
    }

    final static void setPendingAccountDialogAction(int param0, int param1) {
        FullscreenNoticeType.field_a = param0;
        if (param1 != 31888) {
          PendingLeaderboardAcknowledgement.openLoginDialogWithGuestOption((byte) -106, false);
        }
    }

    final static void addAudioPlaybackStream(RawPcmStream param0, byte param1) {
        try {
          if (param1 > -59) {
            PendingLeaderboardAcknowledgement.clearStaticReferences(-108);
          }
          TooltipStyle.field_s.addLast(new SoundPlaybackNode(param0, param0), 27362);
          AccountCreationResultPanel.field_tb.addChildStream(param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "gh.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_j = true;
        field_g = false;
        field_i = "Close";
        field_h = new PacketBuffer(256);
    }
}
