/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SocialListConnectionState {
    static String field_a;
    static int field_e;
    static int field_b;
    static int field_d;
    static String[] field_c;

    final static void drawUncappedVerticalFrameTrim(int param0, int param1, int param2, int param3) {
        DecodedSpriteMetrics.drawVerticalFrameTrim(param2, param1, param3, 0, 2, 0);
        int var4 = 14 / ((-45 - param0) / 48);
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 59 % ((58 - param0) / 55);
        field_a = null;
        field_c = null;
    }

    final static void snapshotPointerInput(int param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = DungeonGridDimensions.field_f;
        synchronized (var1) {
          ChatMessage.field_g = DisplayNameValidationSupport.field_a;
          RaiderDetailsTooltip.field_m = RaiderDetailsTooltip.field_m + 1;
          RaiderSelectionWidget.field_S = ProgressDialog.field_tb;
          SpriteAnimation.field_h = IntrusiveDequeCursor.field_d;
          RoomConstructionOptionWidget.field_U = IsometricDungeonViewport.field_g;
          IsometricDungeonViewport.field_g = false;
          ClientTooltipState.field_d = PackedBitSet.field_g;
          SoundCache.field_c = AchievementSubmission.field_k;
          AchievementIconEntry.field_k = NetworkArchiveRequest.field_C;
          PackedBitSet.field_g = param0;
        }
    }

    final static MultiStateSpriteButton createRaidActionSpriteButton(int param0, byte param1, RgbSprite param2, int param3) {
        RgbSprite var4 = null;
        RuntimeException var4_ref = null;
        RgbSprite var5 = null;
        RgbSprite var6 = null;
        RgbSprite var7 = null;
        MultiStateSpriteButton stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          NormalMappedRenderTargetStack.saveRenderTarget();
          var4 = param2;
          var5 = new RgbSprite(param2.field_y, param2.field_v);
          var5.bindAsRenderTarget();
          var4.drawWithIntensity(0, 0, 96);
          var6 = param2.copy();
          var6.bindAsRenderTarget();
          param2.drawAdditive(0, 0, 256);
          param2.drawAdditive(0, 0, 256);
          if (param1 > -108) {
            field_e = -70;
          }
          var7 = CheckboxWidget.createColoredSpriteOutline(32, param2, 8421631, (byte) 117);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          stackIn_3_0 = new MultiStateSpriteButton(var4, var5, var6, var7, param3, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("ke.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean isSpecialMenuOption(int param0, int param1) {
        if (param0 <= 56) {
          return true;
        }
        if (10 == param1) {
          return true;
        }
        if (param1 == 12) {
          return true;
        }
        if (param1 == 19) {
          return true;
        }
        if (param1 == 18) {
          return true;
        }
        if (param1 != 9) {
          return false;
        }
        return true;
    }

    static {
        field_a = "Being a python, the snake in this room is not venomous, but its massive size makes it no less deadly to slow-witted raiders.";
        field_e = 0;
        field_c = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
    }
}
