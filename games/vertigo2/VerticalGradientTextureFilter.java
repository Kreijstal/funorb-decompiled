/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VerticalGradientTextureFilter extends TextureOperator {
    static String field_E;
    static String field_B;
    static String field_y;
    static String field_A;
    static String field_D;
    static int field_z;
    static UiPanel[] field_C;

    final static CoverageBitmapFont createBitmapFontFromDecodedGlyphs(byte[] param0, boolean param1) {
        CoverageBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        CoverageBitmapFont stackIn_5_0 = null;
        CoverageBitmapFont stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            stackIn_2_0 = null;
            return (CoverageBitmapFont) (stackIn_2_0);
          }
          var2 = new CoverageBitmapFont(param0, LobbyLayoutAndPacketState.field_a, SpriteOffsetsAndLobbyNotice.field_a, SpriteWidthsAndLobbySetup.field_c, CampaignScoreSubmission.field_w, ChatHistoryAndClientUi.field_c, SlopeMagnitudeTextureFilter.field_y);
          if (!param1) {
            stackIn_5_0 = (CoverageBitmapFont) null;
            return stackIn_5_0;
          }
          FixedCapacityNodeCache.clearDecodedSpriteScratch((byte) 123);
          stackIn_7_0 = var2;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_10_0 = var2_ref;
          stackIn_10_1 = new StringBuilder().append("w.H(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int[] var4 = null;
        int[] var3 = null;
        int[] var4Lifetime1;
        int[] var3Lifetime1;
        if (param1 < 91) {
          field_z = 115;
          var4 = this.field_x.getMonochromeRow(param0, (byte) -54);
          var3 = var4;
          if (!this.field_x.field_i) {
            return var4;
          }
          ArrayBlockSupport.fillInts(var4, 0, StripedProgressWidget.field_M, HorizontalGradientTextureFilter.field_y[param0]);
          return var4;
        }
        var4Lifetime1 = this.field_x.getMonochromeRow(param0, (byte) -54);
        var3Lifetime1 = var4Lifetime1;
        if (this.field_x.field_i) {
          ArrayBlockSupport.fillInts(var4Lifetime1, 0, StripedProgressWidget.field_M, HorizontalGradientTextureFilter.field_y[param0]);
          return var4Lifetime1;
        }
        return var4Lifetime1;
    }

    final static BinaryBitmapFont loadCoverageBitmapFontByName(Archive param0, Archive param1, String param2, String param3, int param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        BinaryBitmapFont stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 <= 101) {
            var7 = (String) null;
            VerticalGradientTextureFilter.loadCoverageBitmapFontByName((Archive) null, (Archive) null, (String) null, (String) null, 73);
          }
          var5_int = param1.getGroupIdByName((byte) 118, param3);
          var6 = param1.getFileIdByName(var5_int, param2, 113);
          stackIn_3_0 = SecondaryNodeHashTable.loadCoverageBitmapFontById(var5_int, param1, param0, var6, (byte) 70);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("w.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(')').toString());
        }
    }

    final static int computeCrc32Prefix(int param0, byte[] param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 127 % ((param2 + 57) / 50);
          stackIn_1_0 = PasswordFieldStyle.computeCrc32(param0, 0, param1, 255);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("w.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void initializeCharacterAnimations(Archive param0, Archive param1, Archive param2, byte param3) {
        int var5 = 0;
        int var6 = 0;
        byte[] var7 = null;
        AnimationFrameSet var8 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          ConnectionPhase.field_c = false;
          CachedArchiveSource.setSharedResourceArchives(param2, param1, 121);
          var8 = new AnimationFrameSet(0);
          while (!var8.loadAnimationFrames((byte) 70)) {
          }
          RichTextWidget.setSharedAnimationFrames((byte) 71, var8);
          CanvasInputAndMusicPatchSupport.field_b[2] = new CharacterAnimationSequence(param0, "character", "vertigo_death");
          CanvasInputAndMusicPatchSupport.field_b[3] = new CharacterAnimationSequence(param0, "character", "fall_fan_jump");
          CanvasInputAndMusicPatchSupport.field_b[0] = new CharacterAnimationSequence(param0, "character", "vertigo_idle");
          CanvasInputAndMusicPatchSupport.field_b[4] = new CharacterAnimationSequence(param0, "character", "vertigo_jetpack_idle");
          CanvasInputAndMusicPatchSupport.field_b[5] = new CharacterAnimationSequence(param0, "character", "vertigo_portal_in");
          CanvasInputAndMusicPatchSupport.field_b[1] = new CharacterAnimationSequence(param0, "character", "vertigo_walk");
          CanvasInputAndMusicPatchSupport.field_b[6] = new CharacterAnimationSequence(param0, "character", "vertigo_new_fall");
          CanvasInputAndMusicPatchSupport.field_b[7] = new CharacterAnimationSequence(param0, "character", "vertigo_new_land");
          CanvasInputAndMusicPatchSupport.field_b[8] = new CharacterAnimationSequence(param0, "character", "vertigo_new_mid_jump");
          CanvasInputAndMusicPatchSupport.field_b[9] = new CharacterAnimationSequence(param0, "character", "vertigo_new_peak");
          CanvasInputAndMusicPatchSupport.field_b[10] = new CharacterAnimationSequence(param0, "character", "vertigo_dynamite");
          CanvasInputAndMusicPatchSupport.field_b[26] = new CharacterAnimationSequence(param0, "character", "new_dynamite");
          CanvasInputAndMusicPatchSupport.field_b[11] = new CharacterAnimationSequence(param0, "character", "vertigo_failed_jump");
          CanvasInputAndMusicPatchSupport.field_b[12] = new CharacterAnimationSequence(param0, "character", "vertigo_fan_idle");
          CanvasInputAndMusicPatchSupport.field_b[13] = new CharacterAnimationSequence(param0, "character", "vertigo_portal_out");
          CanvasInputAndMusicPatchSupport.field_b[14] = new CharacterAnimationSequence(param0, "character", "land_fan_jump");
          CanvasInputAndMusicPatchSupport.field_b[15] = new CharacterAnimationSequence(param0, "character", "mid_fan_jump");
          CanvasInputAndMusicPatchSupport.field_b[16] = new CharacterAnimationSequence(param0, "character", "peak_fan_jump");
          CanvasInputAndMusicPatchSupport.field_b[17] = new CharacterAnimationSequence(param0, "character", "new_jetpack_mid_jump");
          CanvasInputAndMusicPatchSupport.field_b[18] = new CharacterAnimationSequence(param0, "character", "new_jetpack_peak_jump");
          CanvasInputAndMusicPatchSupport.field_b[20] = new CharacterAnimationSequence(param0, "character", "electric_death");
          CanvasInputAndMusicPatchSupport.field_b[21] = new CharacterAnimationSequence(param0, "character", "anticipation");
          CanvasInputAndMusicPatchSupport.field_b[22] = new CharacterAnimationSequence(param0, "character", "score_anim");
          CanvasInputAndMusicPatchSupport.field_b[23] = new CharacterAnimationSequence(param0, "character", "game_over");
          CanvasInputAndMusicPatchSupport.field_b[24] = new CharacterAnimationSequence(param0, "character", "placeholder_jump");
          CanvasInputAndMusicPatchSupport.field_b[25] = new CharacterAnimationSequence(param0, "character", "toony_fall");
          CanvasInputAndMusicPatchSupport.field_b[19] = new CharacterAnimationSequence(param0, "character", "idle_sad");
          CanvasInputAndMusicPatchSupport.field_b[27] = new CharacterAnimationSequence(param0, "character", "flames");
          EmailAndPasswordLoginRequest.field_d[2] = new CharacterAnimationSequence(param0, "character", "new_fan_spin");
          EmailAndPasswordLoginRequest.field_d[0] = new CharacterAnimationSequence(param0, "character", "new_fan_start");
          EmailAndPasswordLoginRequest.field_d[1] = new CharacterAnimationSequence(param0, "character", "new_fan_stop");
          EmailAndPasswordLoginRequest.field_d[3] = new CharacterAnimationSequence(param0, "character", "portal_in_vortex");
          EmailAndPasswordLoginRequest.field_d[4] = new CharacterAnimationSequence(param0, "character", "portal_out_vortex");
          EmailAndPasswordLoginRequest.field_d[5] = new CharacterAnimationSequence(param0, "character", "ice_block_break");
          var5 = 0;
          if (param3 <= 25) {
            var7 = (byte[]) null;
            VerticalGradientTextureFilter.computeCrc32Prefix(-39, (byte[]) null, -98);
          }
          while (var5 < 28) {
            AgeValidator.field_o[var5] = CanvasInputAndMusicPatchSupport.field_b[var5].getPlaybackDuration((byte) -123, true);
            var5++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("w.J(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean isAcceptableAccountPassword(String param0, String param1, int param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ByteArrayPoolSupport.containsNonAsciiAlphanumeric(-121, param0)) {
            return false;
          }
          if (DialogMessagePane.hasUniformCharacters(param2 ^ 288, param0)) {
            return false;
          }
          if (LineTexturePrimitive.hasInvalidPasswordLength(param0, (byte) -113)) {
            return false;
          }
          if (param1.length() == param2) {
            return true;
          }
          if (ConnectionPhase.containsTextOrReverse(-22697, param0, param1)) {
            return false;
          }
          if (DelayedIncomingPacket.containsTextOrReverseIgnoringUnderscores((byte) -99, param1, param0)) {
            return false;
          }
          if (!AccountNameAndModeSupport.containsNameOrReverseIgnoringUnderscores(122, param1, param0)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_28_0 = var3;
          stackIn_28_1 = new StringBuilder().append("w.F(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(')').toString());
        }
    }

    public VerticalGradientTextureFilter() {
        super(0, true);
    }

    final static StringBuilder resizeBuilderWithPadding(boolean param0, char param1, int param2, StringBuilder param3) {
        int var5 = 0;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var6 = 0;
        StringBuilder stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          if (!param0) {
            field_B = (String) null;
          }
          var4_int = param3.length();
          param3.setLength(param2);
          for (var5 = var4_int; param2 > var5; var5++) {
            param3.setCharAt(var5, param1);
          }
          stackIn_7_0 = (StringBuilder) (param3);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("w.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_C = null;
        field_B = null;
        field_D = null;
        field_A = null;
        if (param0 != 2) {
          return;
        }
        field_y = null;
        field_E = null;
    }

    static {
        field_E = "Public chat is unavailable while setting up a rated game.";
        field_B = "Lives lost:";
        field_D = "Fullscreen mode was cancelled after a delay of 10 seconds. If you were unable to accept fullscreen mode during this time, there may be a problem with your configuration. You could try restarting your browser and trying again.";
        field_A = "Username: ";
        field_y = "Find opponents";
    }
}
