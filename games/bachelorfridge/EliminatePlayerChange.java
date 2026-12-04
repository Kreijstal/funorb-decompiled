/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EliminatePlayerChange extends BoardChange {
    private int field_m;
    static String field_n;
    static String field_o;
    static int field_p;

    EliminatePlayerChange(int param0) {
        this.field_m = param0;
        this.field_j = 7;
    }

    final void applyForAnimation(BoardChangeAnimation param0, int param1) {
        int var5 = 0;
        PlayerRoster var4 = null;
        int var6 = 0;
        BattleState var7 = null;
        BattleScreen var8 = null;
        BattleScreen var9 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var6 = BachelorFridge.field_y;
        try {
          var8 = param0.field_o;
          var9 = var8;
          var8.field_T[this.field_m] = 0;
          if (param1 > -2) {
            var7 = (BattleState) null;
            this.applyToBattle(true, (BattleState) null);
          }
          var4 = param0.field_o.field_h.rosters[this.field_m];
          for (var5 = 0; var4.field_b.length > var5; var5++) {
            if (var4.field_b[var5] != null) {
              param0.addChild(27799, new TimedCreaturePoseAnimation(param0.field_o.getCreatureActor(var4.field_b[var5], -23990), 5));
            }
          }
          this.applyToBattle(false, var9.field_h);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("ej.B(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawCenteredBattleLabel(int param0, int param1, String param2, boolean param3, int param4, int param5) {
        try {
          param0 = param0 - (AlphaWidgetContainer.field_C.stringWidth(param2) >> 1);
          QueuedByteAndShortPacket.drawStyledInterfaceCaption(param0, param4, param1, 0, param3, param2);
          int var6_int = -111 / ((4 - param5) / 59);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ej.F(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    EliminatePlayerChange(PacketBuffer param0) {
        try {
          this.field_j = 7;
          this.field_m = param0.readUnsignedByte(16711935);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ej.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void applyToBattle(boolean param0, BattleState param1) {
        int var4 = 0;
        PlayerRoster var3 = null;
        int var5 = 0;
        BattleState var6 = null;
        PlayerRoster var7 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var5 = BachelorFridge.field_y;
        try {
          param1.rosters[this.field_m].field_c = true;
          var7 = param1.rosters[this.field_m];
          var3 = var7;
          if (param0) {
            var6 = (BattleState) null;
            this.applyToBattle(true, (BattleState) null);
          }
          for (var4 = 0; var3.field_b.length > var4; var4++) {
            if (null != var7.field_b[var4]) {
              var7.field_b[var4].removeDefeatedCreatureFromTile(-121);
              var7.field_b[var4].field_A = false;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("ej.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void writePayload(PacketBuffer param0, byte param1) {
        try {
          int var3_int = -73 % ((param1 - 37) / 38);
          param0.writeByte(this.field_m, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ej.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static String formatArchiveGroupProgress(ResourceArchive param0, String param1, byte param2, String param3, String param4) {
        RuntimeException var5 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -12) {
            EliminatePlayerChange.releaseStatics(-110);
          }
          if (!param0.ensureIndexLoaded(0)) {
            stackIn_5_0 = (String) (param1);
            return stackIn_5_0;
          }
          stackIn_7_0 = param4 + " - " + param0.getGroupLoadPercentByName(0, param3) + "%";
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("ej.A(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param4 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static void clearMeshFacePriorityScratch(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = BachelorFridge.field_y;
        try {
          if (param0 != -11163) {
            EliminatePlayerChange.releaseStatics(49);
          }
          var5 = MeshFacePriorityScratch.field_a;
          var1 = var5;
          var2 = 0;
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref), "ej.G(" + param0 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_o = null;
        if (param0 != 0) {
          field_n = (String) null;
          field_n = null;
          return;
        }
        field_n = null;
    }

    static {
        field_n = "Won";
        field_o = "Unfortunately your configuration doesn't support fullscreen mode.";
    }
}
