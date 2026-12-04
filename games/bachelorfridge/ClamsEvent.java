/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClamsEvent extends SpecialEvent {
    int field_t;
    int field_q;
    static int field_v;
    int[][] field_r;
    static String field_s;
    static UiComponent field_u;

    ClamsEvent(PacketBuffer param0) {
        super(param0);
        int var4 = 0;
        int var2_int = 0;
        int var3 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.moveId = param0.readUnsignedShort((byte) 82);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (0 <= var2_int) {
              this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
              continue;
            }
            break;
          }
          this.field_q = param0.readUnsignedByte(16711935);
          this.field_t = param0.readUnsignedByte(16711935);
          var3 = param0.readUnsignedByte(16711935);
          this.field_r = new int[var3][2];
          for (var4 = 0; var4 < var3; var4++) {
            this.field_r[var4] = new int[]{param0.readUnsignedByte(16711935), param0.readUnsignedByte(16711935)};
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("bea.<init>(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        ClamsAnimation stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            ClamsEvent.releaseStatics(false);
          }
          stackIn_3_0 = new ClamsAnimation(param1, this);
          return (AnimationNode) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("bea.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void writeEventData(byte param0, PacketBuffer param1) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = BachelorFridge.field_y;
        try {
          super.writeEventData((byte) -126, param1);
          param1.writeByte(this.field_q, 0);
          param1.writeByte(this.field_t, 0);
          param1.writeByte(this.field_r.length, 0);
          if (param0 >= -12) {
            field_v = 101;
          }
          for (var3_int = 0; var3_int < this.field_r.length; var3_int++) {
            param1.writeByte(this.field_r[var3_int][0], 0);
            param1.writeByte(this.field_r[var3_int][1], 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("bea.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static EventEffect decodeClearPendingPetAttackEffect(int param0, PacketBuffer param1) {
        RuntimeException var2 = null;
        ClearPendingPetAttackEffect stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -1547040176) {
            field_v = -45;
          }
          stackIn_3_0 = new ClearPendingPetAttackEffect();
          return (EventEffect) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("bea.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final int[][] createClamsAreaPattern(boolean param0) {
        int[][] var5 = new int[17][17];
        int[][] var4 = var5;
        int[][] var3 = var4;
        int[][] var2 = var3;
        var5[6][7] = 1;
        var5[5][8] = 1;
        var5[6][8] = 1;
        var5[7][7] = 1;
        var5[6][9] = 1;
        var5[7][6] = 1;
        var5[8][5] = 1;
        var5[7][8] = 1;
        var5[7][9] = 1;
        var5[7][10] = 1;
        var5[8][7] = 1;
        var5[8][6] = 1;
        var5[8][10] = 1;
        var5[8][11] = 1;
        var5[8][9] = 1;
        var5[9][6] = 1;
        var5[9][7] = 1;
        var5[8][8] = 1;
        var5[10][7] = 1;
        var5[9][8] = 1;
        var5[9][10] = 1;
        var5[9][9] = 1;
        var5[10][8] = 1;
        if (param0) {
          field_u = (UiComponent) null;
          var5[10][9] = 1;
          var5[11][8] = 1;
          return var2;
        }
        var5[10][9] = 1;
        var5[11][8] = 1;
        return var2;
    }

    final static void drawFridgeBackdropAndControls(int param0) {
        int var6 = 0;
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var9 = BachelorFridge.field_y;
        try {
          if (param0 <= 83) {
            return;
          }
          ColorGradientOperator.field_p.drawOpaque(0, 0);
          DirectByteStorage.field_j.drawOpaque(137, 0);
          FridgeDoorArtworkAndPackedState.field_a.drawOpaque(127, 0);
          ReportRulesAndMenuArtworkState.field_p.draw(154, 17);
          var1_int = 249;
          var2 = 10;
          var3 = -var1_int + 640 >> 1;
          var4 = 300;
          FullscreenStatusDialog.field_S.draw(-8 + var3, -9 + var4);
          var5 = (int)(ShieldSpecial.field_r * (float)var1_int / 100.0f);
          for (var6 = 0; var5 > var6; var6++) {
            var7 = 74 + var6 * 177 / (-1 + var1_int);
            var8 = var6 * 155 / (-1 + var1_int) + 59;
            SoftwareRasterizer.drawVerticalLine(var3 + var6, var4, var2, var7 << 16 | var8 << 8);
          }
          if (PizzaPartyAnimation.field_v != null) {
            TileCaptureFlash.field_g.drawCentred(PizzaPartyAnimation.field_v, 320, var4 - 20, 3826700, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "bea.D(" + param0 + ')');
        }
    }

    final static void resetChatInputMode(int param0) {
        BoardChange.field_g.setLength(0);
        ChatComposerState.field_d = 0;
        if (param0 > -100) {
          ClamsEvent.drawFridgeBackdropAndControls(110);
        }
    }

    ClamsEvent(int param0, CreatureRef param1) {
        super(param0, param1);
        try {
          this.field_r = new int[12][2];
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bea.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          this.applySpecialEventUpdates(param0, (byte) -2);
          param0.setTerrainAtTileCoordinates(this.field_r, (byte) 25, this.field_r.length, 37, this.field_q, this.field_t);
          int var3_int = -52 / ((param1 - 12) / 35);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bea.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void registerExtendedMoveDefinition(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, String param11, String param12) {
        try {
          WhirlpoolDigest.field_e[VerticalGradientOperator.field_m] = (MoveDefinition) ((Object) new SpecialMoveDefinition(param5, param9, param10, param11, param12, param4, param2, param8, param7, param0, param3, param1));
          int var13_int = -79 % ((0 - param6) / 43);
          VerticalGradientOperator.field_m = VerticalGradientOperator.field_m + 1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bea.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + (param11 != null ? "{...}" : "null") + ',' + (param12 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(boolean param0) {
        field_s = null;
        if (!param0) {
          field_s = (String) null;
          field_u = null;
          return;
        }
        field_u = null;
    }

    static {
        field_v = 4;
        field_s = "Spectate <%0>'s game";
    }
}
