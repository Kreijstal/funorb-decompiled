/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardRequestAndNoticeState extends IntrusiveNode {
    int[] field_g;
    int field_i;
    static int field_h;
    static Sprite field_j;
    static IntrusiveDeque field_f;

    final static void drawBenefitsButtonFrame(int param0, int param1, byte param2, boolean param3) {
        int var4;
        int var5;
        BacteriumHorizontalSlideAnimation.field_o.draw(param0, param1);
        var4 = -98 % ((param2 + 3) / 53);
        if (!param3) {
          return;
        }
        var5 = 2 * (InvincibleEvent.field_s % BacteriumHorizontalSlideAnimation.field_o.field_q);
        if (BacteriumHorizontalSlideAnimation.field_o.field_q <= var5) {
          var5 = BacteriumHorizontalSlideAnimation.field_o.field_q - var5 + BacteriumHorizontalSlideAnimation.field_o.field_q;
        }
        if (10 > var5) {
          var5 = 10;
        } else {
          if (-40 + BacteriumHorizontalSlideAnimation.field_o.field_q < var5) {
            var5 = BacteriumHorizontalSlideAnimation.field_o.field_q - 40;
          }
        }
        MeshObject.drawClippedSpriteShadow(param1, 80, var5, 0, param0, 0, BacteriumHorizontalSlideAnimation.field_o, -3702, 30);
    }

    public static void clearLeaderboardQueueAndAssets(int param0) {
        field_f = null;
        if (param0 != 0) {
          LeaderboardRequestAndNoticeState.drawBenefitsButtonFrameWithIntGuard(-107, 55, -71, true);
          field_j = null;
          return;
        }
        field_j = null;
    }

    final static void showStatusMessageDialog(String param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        try {
          RaiseSpecial.field_q.field_Z = param0;
          TileSpriteRevealEffect.field_j = true;
          var2_int = ProgressDialog.field_U.field_b;
          var3 = ProgressDialog.field_U.field_f;
          var4 = RaiseSpecial.field_q.field_jb.measureWrappedHeight(param0, 272, RaiseSpecial.field_q.field_B);
          var5 = 7 + (-110 + var3 / param1 - var4 / 2);
          StartupStatusTranslations.field_n.setBounds(var3 - 120 - var5 * 2, 31407, 320, (-320 + var2_int) / 2, var5);
          StartupStatusTranslations.field_n.field_eb = FridgePlayerProfile.createRoundedPanelBorderSprites(11579568, 3, StartupStatusTranslations.field_n.field_p, 8421504, 2105376, (byte) 17);
          RaiseSpecial.field_q.setBounds(-24 + (StartupStatusTranslations.field_n.field_p - 20), 31407, -24 + (-24 + StartupStatusTranslations.field_n.field_sb), 24, 16);
          BacteriumHorizontalStepAnimation.field_l.setBounds(24, param1 ^ 31405, 80, 120, -24 + (-20 + StartupStatusTranslations.field_n.field_p));
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rg.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private LeaderboardRequestAndNoticeState() throws Throwable {
        throw new Error();
    }

    final static void resendQueuedResultAndChatRequests(int param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        int var4 = 0;
        CircleSectorRasterizer var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var4 = BachelorFridge.field_y;
        try {
          var5 = (CircleSectorRasterizer) (IntrusiveDeque.field_d.beginForward((byte) 90));
          while (var5 != null) {
            RageAnimation.writeQueuedResultSubmission(param1, var5, (byte) 102);
            var5 = (CircleSectorRasterizer) (IntrusiveDeque.field_d.nextForward(0));
          }
          var2 = LobbyChatEntry.field_l.beginForward((byte) 90);
          var3 = 17 / ((-41 - param0) / 59);
          while (var2 != null) {
            DirectionalCreatureParticleTrail.writeChatEntryRequest(4, param1);
            var2 = LobbyChatEntry.field_l.nextForward(0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "rg.C(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_j = new Sprite(270, 70);
        field_f = new IntrusiveDeque();
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void drawBenefitsButtonFrameWithIntGuard(int param0, int param1, int param2, boolean param3) {
        int var4;
        int var5;
        BacteriumHorizontalSlideAnimation.field_o.draw(param0, param1);
        var4 = -98 % ((param2 + 3) / 53);
        if (!param3) {
          return;
        }
        var5 = 2 * (InvincibleEvent.field_s % BacteriumHorizontalSlideAnimation.field_o.field_q);
        if (BacteriumHorizontalSlideAnimation.field_o.field_q <= var5) {
          var5 = BacteriumHorizontalSlideAnimation.field_o.field_q - var5 + BacteriumHorizontalSlideAnimation.field_o.field_q;
        }
        if (10 > var5) {
          var5 = 10;
        } else {
          if (-40 + BacteriumHorizontalSlideAnimation.field_o.field_q < var5) {
            var5 = BacteriumHorizontalSlideAnimation.field_o.field_q - 40;
          }
        }
        MeshObject.drawClippedSpriteShadow(param1, 80, var5, 0, param0, 0, BacteriumHorizontalSlideAnimation.field_o, -3702, 30);
    }
}
