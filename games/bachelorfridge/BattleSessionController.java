/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BattleSessionController {
    static int[] field_e;
    private boolean field_c;
    private BattleState field_d;
    static int field_f;
    private BattleScreen field_b;
    boolean field_a;

    final void startBattleSession(int param0, int param1) {
        int var5 = 0;
        BattleCreature[] var4;
        int var6;
        BattleCreature[] var7;
        BattleCreature[] var8;
        var6 = BachelorFridge.field_y;
        if (!this.field_a) {
          var7 = this.field_b.field_h.rosters[0].field_b;
          var8 = var7;
          var4 = new BattleCreature[var7.length];
          for (var5 = 0; var8.length > var5; var5++) {
            if (var8[var5] != null) {
              var4[var5] = new BattleCreature(var8[var5], this.field_d, 0, var5);
            }
          }
          this.field_d.initializePlayerRoster(param0 ^ 1, var4, 0);
          this.field_d.bucketCreaturesForTurnOrder((byte) -99);
          this.field_d.buildCreatureTurnOrder(param0 ^ 0);
          RaiseEvent.field_t.position = 0;
          this.field_d.write(RaiseEvent.field_t, (byte) 123);
          RaiseEvent.field_t.position = 0;
          ActiveBattleScreenState.field_c.field_h.read(-2, RaiseEvent.field_t);
          this.syncBattleScreenFromState(15467);
        } else {
          StandardContentDialog.field_fb.writeCipheredByte(68, (byte) 108);
          StandardContentDialog.field_fb.writeByte(param1, 0);
        }
        if (param0 != 0) {
          BattleSessionController.releaseStatics((byte) 97);
        }
    }

    public static void releaseStatics(byte param0) {
        if (param0 != -59) {
          return;
        }
        field_e = null;
    }

    final void sendOnlineBattleCommand(int param0) {
        if (!this.field_a) {
          return;
        }
        StandardContentDialog.field_fb.writeCipheredByte(param0, (byte) 125);
    }

    private final void syncBattleScreenFromState(int param0) {
        int stackIn_9_0 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        if (0 == this.field_d.field_A) {
          this.field_d.field_A = 1;
        } else {
          this.field_d.advanceTurn(0);
        }
        var2 = this.field_d.field_A;
        var3 = this.field_d.field_N ? 1 : 0;
        var4 = this.field_d.field_M;
        var5 = this.field_d.field_Q;
        var6 = DiveBomberEvent.field_q[this.field_d.field_G];
        if (this.field_b.field_h.field_A == 0) {
          stackIn_9_0 = (var2 != 0) ? 1 : 0;
        } else {
          stackIn_9_0 = 0;
        }
        var7 = stackIn_9_0;
        this.field_b.field_h.setTurnPhase(var2, -16292, var3 != 0);
        this.field_b.field_h.field_Q = var5;
        this.field_b.field_h.field_M = var4;
        if (2 == this.field_b.field_h.field_o) {
          this.field_b.showControlVictoryWarning(640, var4, var5);
        }
        if (var7 != 0) {
          this.field_b.initializeBoardAndRosterActors(-112);
        }
        this.field_b.field_M = 0;
        this.field_b.field_m = true;
        this.field_b.field_k = var6;
        if (param0 != 15467) {
          this.markPlayerExitedBattle(-52);
        }
        this.field_b.field_Y = new CreatureOrder[7];
        this.field_b.field_u = var6;
        this.field_b.field_p = var6 - 500;
        if (!this.field_b.field_h.field_N) {
          this.field_b.resetBattleAnimationClock((byte) 50);
        }
        this.field_b.prepareBattleOrders((byte) 96);
        if (AccountRequestState.field_a &&
          this.field_b.field_h.field_e == 0) {
          this.field_b.field_h.endMatch(true, 0);
          this.field_b.showBattleResults(param0 - 15528);
        }
        this.field_b.clearCreatureSelection(10);
    }

    final void markPlayerExitedBattle(int param0) {
        if (!this.field_a) {
          return;
        }
        this.field_b.field_h.field_v = this.field_b.field_h.field_v | 1 << this.field_b.field_n;
        StandardContentDialog.field_fb.writeCipheredByte(60, (byte) 102);
        int var2 = -10 / ((param0 + 61) / 49);
    }

    final void sendBattleExitCommand(byte param0) {
        if (param0 != 27) {
          this.sendBattleExitCommand((byte) 78);
        }
        if (!this.field_a) {
          return;
        }
        StandardContentDialog.field_fb.writeCipheredByte(61, (byte) 127);
    }

    final void reportBattleCompletion(byte param0) {
        int var2;
        BitPacketBuffer var3;
        int var4;
        if (param0 != -16) {
          field_e = (int[]) null;
        }
        if (this.field_a) {
          if (this.field_c) {
            return;
          }
          StandardContentDialog.field_fb.writeCipheredByte(96, (byte) 102);
          this.field_c = true;
          var2 = this.field_b.field_h.computeChecksum((byte) -81);
          if (this.field_b.field_h.field_A > 3 &&
            this.field_b.field_g != var2) {
            var3 = StandardContentDialog.field_fb;
            var3.writeCipheredByte(97, (byte) 97);
            var3.position = var3.position + 2;
            var4 = var3.position;
            var3.writeInt(var2, -1615464796);
            var3.writeInt(this.field_b.field_g, -1615464796);
            this.field_b.field_h.write((PacketBuffer) (var3), (byte) 127);
            var3.writeLengthShort((byte) -88, var3.position - var4);
            ConfirmedEmailAvailabilityValidator.flushOutgoingAccountPackets(0, param0 ^ -100);
            GameStartedAndIgnoreListState.closeAccountTransport((byte) -99);
          }
        } else {
          if (0 == this.field_b.field_M) {
            this.field_b.beginOrderEntryPhase(false);
          }
        }
    }

    final void submitBattleOrders(boolean param0, CreatureOrder[] param1, int param2) {
        int fieldTemp$1 = 0;
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5Lifetime1;
        var6 = BachelorFridge.field_y;
        try {
          if (this.field_a) {
            StandardContentDialog.field_fb.writeCipheredByte(58, (byte) 107);
            fieldTemp$1 = StandardContentDialog.field_fb.position + 1;
            StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 1;
            var4_int = fieldTemp$1;
            StandardContentDialog.field_fb.writeByte(param2, 0);
            for (var5 = 0; 7 > var5; var5++) {
              ByteArrayPoolSupport.writeOptionalCreatureOrder((byte) 124, StandardContentDialog.field_fb, param1[var5]);
            }
            var5Lifetime1 = -var4_int + StandardContentDialog.field_fb.position;
            StandardContentDialog.field_fb.writeLengthByte((byte) 83, var5Lifetime1);
          } else {
            this.field_d.submitPlayerOrders(param1, 0, (byte) -31);
            this.syncBattleScreenFromState(15467);
            RaiseEvent.field_t.position = 0;
            this.field_d.writeTurnUpdates(RaiseEvent.field_t, -1);
            this.field_d.clearOrders((byte) -111);
            var4_int = RaiseEvent.field_t.position;
            RaiseEvent.field_t.position = 0;
            this.field_b.field_h.readTurnUpdates(var4_int, true, RaiseEvent.field_t);
            this.field_b.collectPendingBattleEvents((byte) 31);
            this.field_b.field_cb = false;
          }
          if (param0) {
            this.resetBattleCompletionReport((byte) -74);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("fs.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(')').toString());
        }
    }

    BattleSessionController(BattleScreen param0, boolean param1) {
        BattleState var3 = null;
        try {
          this.field_b = param0;
          this.field_a = param1 ? true : false;
          if (!this.field_a) {
            var3 = this.field_b.field_h;
            this.field_d = new BattleState(var3.field_G, var3.field_E, var3.field_k, var3.field_o, var3.field_m, var3.field_y);
            RaiseEvent.field_t.position = 0;
            this.field_b.field_h.write(RaiseEvent.field_t, (byte) 126);
            RaiseEvent.field_t.position = 0;
            this.field_d.read(-2, RaiseEvent.field_t);
          }
          this.field_c = true;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fs.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static FridgeGridCell[][] createDefaultFridgeTiles(int param0) {
        int var2 = 0;
        int var3 = 0;
        FridgeGridCell[][] var1;
        int var4;
        int var5;
        FridgeGridCell[][] var6;
        var5 = BachelorFridge.field_y;
        var6 = new FridgeGridCell[6][10];
        var1 = var6;
        if (param0 != 1) {
          BattleSessionController.createDefaultFridgeTiles(11);
        }
        for (var2 = 0; 6 > var2; var2++) {
          for (var3 = 0; var3 < 10; var3++) {
            var4 = 0;
            if (RasterClipAndTileIconState.field_n[var3][var2] != 1) {
              if (2 == RasterClipAndTileIconState.field_n[var3][var2]) {
                var4 = (byte)(var4 | 2);
                var4 = (byte)(var4 | 8);
                var4 = (byte)(var4 | 4);
                var6[var2][var3] = new FridgeGridCell((byte) var4, 2);
              } else {
                if (RasterClipAndTileIconState.field_n[var3][var2] != 3) {
                  var4 = 4;
                  var6[var2][var3] = new FridgeGridCell((byte) var4, 0);
                } else {
                  var4 = (byte)(var4 | 2);
                  var4 = (byte)(var4 | 8);
                  var4 = (byte)(var4 | 1);
                  var4 = (byte)(var4 | 4);
                  var6[var2][var3] = new FridgeGridCell((byte) var4, 3);
                }
              }
            } else {
              var4 = (byte)(var4 | 2);
              var4 = (byte)(var4 | 8);
              var4 = (byte)(var4 | 1);
              var4 = (byte)(var4 | 4);
              var6[var2][var3] = new FridgeGridCell((byte) var4, 1);
            }
          }
        }
        return var1;
    }

    final void resetBattleCompletionReport(byte param0) {
        this.field_c = false;
        int var2 = -64 / ((39 - param0) / 35);
    }

    static {
        field_f = 360;
    }
}
