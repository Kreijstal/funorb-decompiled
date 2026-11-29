/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingAchievementDataRequest extends IntrusiveNode {
    static String field_g;
    static int field_h;

    public static void clearStaticReferences(int param0) {
        int var1 = -106 % ((46 - param0) / 43);
        field_g = null;
    }

    final static void initializeSpecularTable(int param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        var4 = Main.field_T;
        try {
          TriangleRasterizer.useRasterClip();
          CardFaceAndAchievementSupport.field_a = 11;
          LoginAndSoundState.field_l = new int[param0];
          for (var1_int = 0; var1_int < 256; var1_int++) {
            var2 = 15.0;
            LoginAndSoundState.field_l[var1_int] = (int)(Math.pow((double)((float)var1_int / 256.0f), var2) * 255.0);
          }
          var5 = 256;
          var1_intLifetime1 = var5;
          while (var5 < LoginAndSoundState.field_l.length) {
            LoginAndSoundState.field_l[var5] = 255;
            var5++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1), "pf.E(" + param0 + ')');
        }
    }

    final static RgbSprite[] createDecodedRgbSprites(int param0) {
        int var2 = 0;
        int var4 = 0;
        byte[] var5 = null;
        int[] var6 = null;
        int var7 = 0;
        int var8 = Main.field_T;
        RgbSprite[] var1 = new RgbSprite[SpriteTextureProvider.field_c];
        int var3 = -56 / ((param0 - 69) / 40);
        for (var2 = 0; var2 < SpriteTextureProvider.field_c; var2++) {
          var4 = NetworkArchiveRequest.field_q[var2] * MenuTransitionAndSpriteState.field_a[var2];
          var5 = EmailFormatValidator.field_k[var2];
          var6 = new int[var4];
          for (var7 = 0; var7 < var4; var7++) {
            var6[var7] = ImageProducerRasterBuffer.field_i[ScoreRowDecoder.bitwiseAnd((int) var5[var7], 255)];
          }
          var1[var2] = new RgbSprite(ConfirmedEmailAvailabilityValidator.field_l, FrameTimer.field_a, DialogLayoutAndSpriteOffsets.field_c[var2], FullscreenNoticeType.field_b[var2], NetworkArchiveRequest.field_q[var2], MenuTransitionAndSpriteState.field_a[var2], var6);
        }
        PendingAchievementAcknowledgement.clearDecodedSpriteData(77);
        return var1;
    }

    private PendingAchievementDataRequest() throws Throwable {
        throw new Error();
    }

    final static String formatArchiveLoadingProgress(ResourceArchive param0, String param1, String param2, boolean param3) {
        RuntimeException var4 = null;
        String stackIn_4_0 = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param3) {
            PendingAchievementDataRequest.createDecodedRgbSprites(3);
          }
          if (param0.ensureIndexLoaded(4)) {
            stackIn_6_0 = param2 + " - " + param0.getArchiveLoadPercent(2) + "%";
            return stackIn_6_0;
          }
          stackIn_4_0 = (String) (param1);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("pf.D(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void beginLoginFromGameMenu(byte param0) {
        if (!NineSliceFrame.field_d) {
          throw new IllegalStateException();
        }
        GuestPlayConfirmationForm.field_K = true;
        PendingLeaderboardAcknowledgement.openLoginDialogWithGuestOption((byte) 59, true);
        SecondaryLinkDeque.field_e = 0;
        if (param0 <= 126) {
          field_g = (String) null;
        }
    }

    final static AccountServiceResult createAccountSuggestionsResult(int param0, String[] param1) {
        AccountServiceResult var2 = null;
        RuntimeException var2_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new AccountServiceResult(false);
          var2.suggestions = param1;
          if (param0 > -95) {
            field_h = -16;
          }
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("pf.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_g = "Your email address is used to identify this account";
    }
}
