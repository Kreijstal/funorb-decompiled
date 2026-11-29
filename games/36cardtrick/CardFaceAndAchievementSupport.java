/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CardFaceAndAchievementSupport {
    static int field_a;
    static String field_b;

    final static void setCardBackAppearance(int param0, int param1) {
        ResizableModalDialog.field_O.field_l[PendingScoreSubmissions.field_a] = (short)(param1 >> 1);
        ResizableModalDialog.field_O.field_l[ModalDialog.field_F] = (short)(param1 >> 1);
        byte dupTemp$0 = ScoreRowDecoder.bitwiseAnd(param1, 1) != 0 ? AccountRequestState.field_a : SpriteTextureProvider.field_d;
        ResizableModalDialog.field_O.field_O[PendingScoreSubmissions.field_a] = dupTemp$0;
        ResizableModalDialog.field_O.field_O[ModalDialog.field_F] = dupTemp$0;
        if (param0 > 82) {
          return;
        }
        field_a = 85;
    }

    final static boolean shouldDrawStartupLoadingScreen(boolean param0) {
        if (!param0) {
          return true;
        }
        if (DequeWidgetContainer.field_A < 20) {
          return true;
        }
        if (!PlayerNameAndInterfaceText.isMainUiReady((byte) 64)) {
          return true;
        }
        if (IntrusiveNode.field_b <= 0) {
          return false;
        }
        if (!NetworkGameClient.returnRequestedBoolean(true)) {
          return true;
        }
        return false;
    }

    public static void resetStaticState(boolean param0) {
        field_b = null;
        if (!param0) {
          field_a = -14;
        }
    }

    final static boolean queueAchievementUnlock(int param0, int param1, int param2) {
        BufferedRandomAccessFile.field_c = BufferedRandomAccessFile.field_c + 1;
        SampledMusicTrack.field_p = SampledMusicTrack.field_p - ProgressMessageDialog.field_ob;
        ByteArrayStore.field_b = ByteArrayStore.field_b + ProgressMessageDialog.field_ob;
        int var3 = param1 << param2;
        if ((var3 & CheckboxRenderer.field_m) != 0) {
          return false;
        }
        HuffmanDecoder.field_d = HuffmanDecoder.field_d | var3;
        LinkButtonRenderer.field_e = LinkButtonRenderer.field_e | var3;
        CheckboxRenderer.field_m = CheckboxRenderer.field_m | var3;
        if (ImageProducerRasterBuffer.field_n) {
          return true;
        }
        if (!LeaderboardDataRequest.isGuestSessionMode(0)) {
          HighscoreRequest.queueAndSendAchievementUnlock(BufferedRandomAccessFile.field_a, (byte) 119, 4, param0, FullscreenStatusDialog.field_W, param2, EmailLoginCredentials.field_h, ScoreRowDecoder.field_a);
          return true;
        }
        AchievementQueueAndOverlayResources.field_h.addLast(new AchievementSubmission(param2, param0, BufferedRandomAccessFile.field_a, EmailLoginCredentials.field_h, FullscreenStatusDialog.field_W, ScoreRowDecoder.field_a), 27362);
        return true;
    }

    static {
        field_a = 9;
        field_b = "Age:";
    }
}
