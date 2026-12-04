/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChangeHealthAndStatusEffect extends EventEffect {
    int field_k;
    static LobbyTabPanel field_j;
    static boolean field_i;

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        String var5 = null;
        BattleCreature var6 = null;
        BattleCreature var7 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          var6 = this.target.resolveCreature(29, param1);
          var7 = var6;
          if (var7.applyDamageOrHealing(param2 + 83, this.field_f)) {
            return;
          }
          if (-1 != this.field_k) {
            var7.applyStatusAndRefreshTile((byte) 117, this.field_k);
          }
          if (BuffVendorAnimation.field_w[param1.tiles[var6.tileX][var6.tileY].terrain].field_b) {
            param1.tiles[var6.tileX][var6.tileY].field_m = false;
            param1.tiles[var6.tileX][var6.tileY].field_j = 5;
          }
          if (param2 != 12) {
            var5 = (String) null;
            ChangeHealthAndStatusEffect.rejectNumericEmailDomainSuffix(1, (String) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("lia.C(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
        }
    }

    ChangeHealthAndStatusEffect(CreatureRef param0, int param1, int param2) {
        try {
          this.target = param0;
          this.field_k = param2;
          this.field_f = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lia.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        if (param0 <= 22) {
          return;
        }
        field_j = null;
    }

    final static WidgetTheme getDefaultAccountWidgetStyle(int param0) {
        if (param0 != 5) {
          field_j = (LobbyTabPanel) null;
        }
        if (null == SpriteState.field_s) {
          SpriteState.field_s = new WidgetTheme();
          SpriteState.field_s.initializeWidgetStyles(InterfaceFontState.field_a, true);
          SpriteState.field_s.field_k = 0;
          SpriteState.field_s.field_f = 2763306;
          SpriteState.field_s.field_n = 14;
          SpriteState.field_s.field_d = 4;
          SpriteState.field_s.field_p = 6;
          SpriteState.field_s.field_e = 7697781;
          SpriteState.field_s.field_m = LoginBrowserState.field_l;
          SpriteState.field_s.field_c = 5;
        }
        return SpriteState.field_s;
    }

    final void write(PacketBuffer param0, byte param1) {
        try {
          FlirtAnimation.writePackedCreatureReference(this.target, 125, param0);
          param0.writeShort(this.field_f, -113);
          param0.writeByte(this.field_k, 0);
          int var3_int = 126 % ((param1 - 34) / 58);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lia.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static EmailValidationError rejectNumericEmailDomainSuffix(int param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        EmailValidationError stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = BachelorFridge.field_y;
        try {
          var2_int = param1.length();
          if (param0 != -58) {
            ChangeHealthAndStatusEffect.getDefaultAccountWidgetStyle(114);
          }
          for (var3 = 0; var3 < var2_int; var3++) {
            var4 = param1.charAt(var3);
            if (48 > var4) {
              return null;
            }
            if (var4 > 57) {
              return null;
            }
          }
          stackIn_12_0 = CreatureViewerTutorialLesson.field_m;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("lia.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    static {
    }
}
