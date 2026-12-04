/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RisingBeamAnimation extends TileEffect {
    static Sprite[] field_f;
    private int field_g;

    RisingBeamAnimation(BattleScreen param0, int param1, int param2) {
        super(param0, param1, param2);
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        int var4 = this.field_g * (int)((double)param0 / 30.0);
        if (param1 == 0) {
          HuffmanCodec.field_a.drawScaled((-this.field_g + 30 << 1) + param2, var4, 128 - (30 - this.field_g << 1), 64);
          return;
        }
        field_f = (Sprite[]) null;
        HuffmanCodec.field_a.drawScaled((-this.field_g + 30 << 1) + param2, var4, 128 - (30 - this.field_g << 1), 64);
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          this.drawTileEffectOverlay(-90, true, -97);
        }
    }

    final static String requestAddIgnoredPlayer(String param0, byte param1, int param2) {
        RuntimeException var3 = null;
        int var4 = 0;
        BitPacketBuffer var5 = null;
        CharSequence var6 = null;
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_9_0 = null;
        String stackIn_12_0 = null;
        String stackIn_15_0 = null;
        String stackIn_18_0 = null;
        Object stackIn_22_0 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = (CharSequence) ((Object) param0);
          if (!HazmatSpecial.isValidDisplayName(0, var6)) {
            stackIn_3_0 = CreatureProfileDialog.field_f;
            return stackIn_3_0;
          }
          if (FridgeControlsTutorialLesson.matchesLocalPlayerName((byte) 52, param0)) {
            stackIn_6_0 = WrappedAngleInterpolator.field_a;
            return stackIn_6_0;
          }
          if (2 != PasswordEmailWarningState.field_c) {
            stackIn_9_0 = DreamsEvent.field_q;
            return stackIn_9_0;
          }
          if (DisableAnimation.isPlayerIgnored((byte) 5, param0)) {
            stackIn_12_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, ByteStorage.field_d);
            return stackIn_12_0;
          }
          if (100 <= ArenaIntroductionTutorialLesson.field_l) {
            stackIn_15_0 = HoveringStatusVisual.field_i;
            return stackIn_15_0;
          }
          if (BirthDateValidator.isPlayerOnFriendList(3, param0)) {
            stackIn_18_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, MembershipBenefitsCaptionState.field_b);
            return stackIn_18_0;
          }
          if (param1 != -80) {
            RisingBeamAnimation.releaseStatics((byte) 108);
          }
          var5 = StandardContentDialog.field_fb;
          var5.writeCipheredByte(param2, (byte) 107);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(2, 0);
          var5.writeString((byte) -50, param0);
          var5.writeLengthByte((byte) 105, var5.position - var4);
          stackIn_22_0 = null;
          return (String) (stackIn_22_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_25_0 = var3;
          stackIn_25_1 = new StringBuilder().append("ip.D(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void releaseStatics(byte param0) {
        field_f = null;
        if (param0 != -36) {
          field_f = (Sprite[]) null;
        }
    }

    final boolean advanceTileEffect(int param0) {
        if (0 == this.field_g) {
          MartyrAnimation.playIndexedSoundEffect(69, (byte) -91);
        }
        int fieldTemp$0 = this.field_g + 1;
        this.field_g = this.field_g + 1;
        if (30 <= fieldTemp$0) {
          return true;
        }
        if (param0 > 21) {
          return false;
        }
        this.drawTileEffectUnderlay(-86, -98, -122);
        return false;
    }

    final static void selectMusicForClientState(byte param0, int param1) {
        int var2;
        int var3;
        var3 = BachelorFridge.field_y;
        if (param0 != 22) {
          RisingBeamAnimation.selectMusicForClientState((byte) 109, 122);
        }
        var2 = param1;
        if (var2 == 0) {
          EmailUpdateMessages.playClientMusicTrack(26219, HazmatSpecial.field_p);
          return;
        }
        if (var2 == 12) {
          EmailUpdateMessages.playClientMusicTrack(26219, PizzaPartyAnimation.field_z);
          return;
        }
        if (-3 == var2) {
          EmailUpdateMessages.playClientMusicTrack(26219, TileSpriteRevealEffect.field_i);
          return;
        }
        if (var2 != -2) {
          return;
        }
        EmailUpdateMessages.playClientMusicTrack(26219, IncomingAnimation.field_z);
        AirstrikeEvent.stopActiveMenuSounds(-80);
    }

    static {
    }
}
