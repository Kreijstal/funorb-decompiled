/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SuperSpeedAllEvent extends SpecialEvent {
    static int field_q;
    static int field_r;

    final static String getDisplayNameFormatError(CharSequence param0, boolean param1, byte param2) {
        int var7 = 0;
        String stackIn_4_0 = null;
        String stackIn_9_0 = null;
        String stackIn_14_0 = null;
        String stackIn_19_0 = null;
        String stackIn_29_0 = null;
        String stackIn_34_0 = null;
        RuntimeException stackIn_37_0 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String var5 = null;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = BachelorFridge.field_y;
        try {
          if (param0 == null) {
            stackIn_4_0 = StartupTextFontState.field_a;
            return stackIn_4_0;
          }
          var3_int = param0.length();
          var4 = 57 / ((71 - param2) / 51);
          if (var3_int >= 1 &&
            12 >= var3_int) {
            var5 = HomingMissileSpecial.normalizePlayerName(0, param0);
            if (var5 != null &&
              1 <= var5.length()) {
              if (!MassPoisonSpecial.isDisplayNameSeparator(true, var5.charAt(0)) &&
                !MassPoisonSpecial.isDisplayNameSeparator(true, var5.charAt(var5.length() - 1))) {
                var6 = 0;
                for (var7 = 0; param0.length() > var7; var7++) {
                  var8 = param0.charAt(var7);
                  if (!MassPoisonSpecial.isDisplayNameSeparator(true, (char) var8)) {
                    var6 = 0;
                  } else {
                    var6++;
                  }
                  if (var6 >= 2 &&
                    !param1) {
                    stackIn_29_0 = NamedPalettedFontLoader.field_a;
                    return stackIn_29_0;
                  }
                }
                if (var6 <= 0) {
                  return null;
                }
                stackIn_34_0 = FlirtEvent.field_r;
                return stackIn_34_0;
              }
              stackIn_19_0 = FlirtEvent.field_r;
              return stackIn_19_0;
            }
            stackIn_14_0 = StartupTextFontState.field_a;
            return stackIn_14_0;
          }
          stackIn_9_0 = StartupTextFontState.field_a;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_37_0 = var3;
          stackIn_37_1 = new StringBuilder().append("lk.D(");
          if (param0 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_37_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    SuperSpeedAllEvent(int param0, CreatureRef param1) {
        super(param0, param1);
    }

    SuperSpeedAllEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.moveId = param0.readUnsignedShort((byte) 85);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (var2_int < 0) {
              return;
            }
            this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("lk.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        CharSequence var4 = null;
        SuperSpeedAllAnimation stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            var4 = (CharSequence) null;
            SuperSpeedAllEvent.getDisplayNameFormatError((CharSequence) null, true, (byte) 120);
          }
          stackIn_3_0 = new SuperSpeedAllAnimation(param1, this);
          return (AnimationNode) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("lk.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static LobbyGameRosterEntry findLobbyGameById(int param0, int param1) {
        if (param0 == -12411) {
          return null != FridgeScreen.field_g ? (LobbyGameRosterEntry) (FridgeScreen.field_g.findFirstByKey((long)param1, (byte) -87)) : null;
        }
        CharSequence var3 = (CharSequence) null;
        SuperSpeedAllEvent.getDisplayNameFormatError((CharSequence) null, true, (byte) 50);
        return null != FridgeScreen.field_g ? (LobbyGameRosterEntry) (FridgeScreen.field_g.findFirstByKey((long)param1, (byte) -87)) : null;
    }

    final static boolean handleContactPromptKey(int param0) {
        if (param0 != 2) {
          return false;
        }
        if (null == RefreshingSpecial.field_p) {
          return false;
        }
        if (!RefreshingSpecial.field_p.handleContactNameKey(true)) {
          return false;
        }
        return true;
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          int var3_int = 49 / ((12 - param1) / 35);
          this.applySpecialEventUpdates(param0, (byte) -2);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lk.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
    }
}
