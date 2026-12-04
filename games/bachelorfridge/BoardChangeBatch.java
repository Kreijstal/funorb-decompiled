/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BoardChangeBatch extends BattleUpdate {
    static AudioOutput field_l;
    IntrusiveDeque field_k;

    final void enqueueBoardChange(BoardChange param0, byte param1) {
        try {
          this.field_k.addLast(param0, true);
          if (param1 <= 37) {
            BoardChange var4 = (BoardChange) null;
            this.enqueueBoardChange((BoardChange) null, (byte) -11);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lc.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void apply(BattleState param0, boolean param1) {
        RuntimeException var3 = null;
        int var4 = 0;
        BoardChange var5 = null;
        BoardChange var6 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = BachelorFridge.field_y;
        try {
          var6 = (BoardChange) (this.field_k.beginForward((byte) 90));
          while (var6 != null) {
            var6.applyToBattle(param1, param0);
            var6 = (BoardChange) (this.field_k.nextForward(0));
          }
          if (!param1) {
            return;
          }
          var5 = (BoardChange) null;
          this.enqueueBoardChange((BoardChange) null, (byte) 97);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("lc.K(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        BoardChangeAnimation stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            this.field_k = (IntrusiveDeque) null;
          }
          stackIn_3_0 = new BoardChangeAnimation(param1, this);
          return (AnimationNode) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("lc.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void write(PacketBuffer param0, int param1) {
        int var4 = 0;
        BoardChange var5 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = BachelorFridge.field_y;
        try {
          param0.writeByte(this.field_k.countWithOffset(0), 0);
          if (param1 != -9) {
            this.field_k = (IntrusiveDeque) null;
          }
          var5 = (BoardChange) (this.field_k.beginForward((byte) 90));
          while (var5 != null) {
            var5.write(param0, (byte) -63);
            var5 = (BoardChange) (this.field_k.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("lc.O(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void releaseStatics(boolean param0) {
        field_l = null;
        if (param0) {
          field_l = (AudioOutput) null;
        }
    }

    BoardChangeBatch(PacketBuffer param0) {
        super(6);
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        try {
          this.field_k = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (var2_int < 0) {
              return;
            }
            var3 = param0.readUnsignedByte(16711935);
            if (var3 == 1) {
              this.field_k.addLast(new MarkBattleTileChange(param0), true);
              continue;
            }
            if (var3 == 0) {
              this.field_k.addLast(new EliminateBattleTeamChange(param0), true);
              continue;
            }
            if (var3 == 2) {
              this.field_k.addLast(new RestoreOriginalTileChange(param0), true);
              continue;
            }
            if (3 == var3) {
              this.field_k.addLast(new DetonateTimedTileChange(param0), true);
              continue;
            }
            if (var3 == 4) {
              this.field_k.addLast(new AdvanceTimedTileStage(param0), true);
              continue;
            }
            if (var3 == 5) {
              this.field_k.addLast(new ResetTileSweepTimer(param0), true);
              continue;
            }
            if (var3 == 6) {
              this.field_k.addLast(new RestoreBaseTileFlags(param0), true);
              continue;
            }
            if (var3 == 7) {
              this.field_k.addLast(new EliminatePlayerChange(param0), true);
              continue;
            }
            if (var3 == 8) {
              this.field_k.addLast(new EdgeCreatureDefeatChange(param0), true);
              continue;
            }
            if (var3 != 9) {
              throw new IllegalStateException();
            }
            this.field_k.addLast(new SetBoardTileTimers(param0), true);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("lc.<init>(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    public BoardChangeBatch() {
        super(6);
        this.field_k = new IntrusiveDeque();
    }

    final static void closeQuickChatIfOpen(int param0) {
        if (param0 == -1) {
          if (MoveOrder.field_k) {
            OhNoAnimation.closeQuickChatMenu(param0 - 25);
          }
          return;
        }
        field_l = (AudioOutput) null;
        if (MoveOrder.field_k) {
          OhNoAnimation.closeQuickChatMenu(param0 - 25);
        }
    }

    static {
    }
}
