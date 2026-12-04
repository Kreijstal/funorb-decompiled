/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SetBoardTileTimers extends BoardChange {
    private IntPoint[] field_m;
    static String field_n;

    final void applyForAnimation(BoardChangeAnimation param0, int param1) {
        try {
          param0.addChild(27799, new BoardTileChangeSequence(param0.field_o, this.field_m));
          if (param1 >= -2) {
            java.applet.Applet var4 = (java.applet.Applet) null;
            SetBoardTileTimers.applyAppletSessionOverrides((java.net.URL) null, (byte) 29, (java.applet.Applet) null);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ow.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static java.net.URL applyAppletSessionOverrides(java.net.URL param0, byte param1, java.applet.Applet param2) {
        Object var3 = null;
        Object var4 = null;
        java.applet.Applet var5 = null;
        java.net.URL stackIn_9_0 = null;
        Object stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = null;
          var4 = null;
          if (null != ScavengerEvent.field_q &&
            !ScavengerEvent.field_q.equals(param2.getParameter("settings"))) {
            var3 = ScavengerEvent.field_q;
            var4 = var3;
            var4 = var3;
          }
          if (null != IndentedTextBuilder.field_d &&
            !IndentedTextBuilder.field_d.equals(param2.getParameter("session"))) {
            var4 = IndentedTextBuilder.field_d;
          }
          if (param1 >= -74) {
            var5 = (java.applet.Applet) null;
            SetBoardTileTimers.applyAppletSessionOverrides((java.net.URL) null, (byte) 84, (java.applet.Applet) null);
          }
          stackIn_9_0 = NoEffectSpecialEvent.rewriteAppletUrlContext(param0, 25969, -1, (String) (var3), (String) (var4));
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("ow.G(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final void writePayload(PacketBuffer param0, byte param1) {
        int var5 = 0;
        IntPoint[] var3 = null;
        int var4 = 0;
        IntPoint var6 = null;
        int var7 = 0;
        IntPoint[] var8 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var7 = BachelorFridge.field_y;
        try {
          param0.writeByte(this.field_m.length, 0);
          var4 = 87 / ((param1 - 37) / 38);
          var8 = this.field_m;
          var3 = var8;
          for (var5 = 0; var5 < var8.length; var5++) {
            var6 = var8[var5];
            param0.writeByte(var6.field_c, 0);
            param0.writeByte(var6.field_a, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_7_0 = var3_ref;
          stackIn_7_1 = new StringBuilder().append("ow.E(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    SetBoardTileTimers(IntPoint[] param0, int param1) {
        int var3_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          this.field_m = new IntPoint[param1];
          this.field_j = 9;
          for (var3_int = 0; var3_int < param1; var3_int++) {
            this.field_m[var3_int] = param0[var3_int];
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ow.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final void applyToBattle(boolean param0, BattleState param1) {
        int var4 = 0;
        IntPoint[] var3 = null;
        IntPoint var5 = null;
        BattleCreature var6 = null;
        int var7 = 0;
        IntPoint[] var8 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var7 = BachelorFridge.field_y;
        try {
          var8 = this.field_m;
          var3 = var8;
          for (var4 = 0; var8.length > var4; var4++) {
            var5 = var8[var4];
            var6 = param1.tiles[var5.field_c][var5.field_a].occupant;
            if (var6 != null &&
              var6.applyDamageOrHealing(-75, 40)) {
            }
            param1.tiles[var5.field_c][var5.field_a].field_j = 2;
          }
          if (param0) {
            this.field_m = (IntPoint[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("ow.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_n = null;
        if (param0 != -1) {
          SetBoardTileTimers.releaseStatics(123);
        }
    }

    SetBoardTileTimers(PacketBuffer param0) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.field_j = 9;
          var2_int = param0.readUnsignedByte(16711935);
          this.field_m = new IntPoint[var2_int];
          for (var3 = 0; var2_int > var3; var3++) {
            this.field_m[var3] = new IntPoint(param0.readUnsignedByte(16711935), param0.readUnsignedByte(16711935));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ow.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_n = "Back";
    }
}
