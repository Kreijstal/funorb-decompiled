/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FlirtEvent extends SpecialEvent {
    static String field_r;
    static volatile int field_q;
    CreatureRef field_s;
    static UiComponent field_t;

    final void writeEventData(byte param0, PacketBuffer param1) {
        try {
          super.writeEventData((byte) -67, param1);
          if (param0 > -12) {
            field_q = -39;
          }
          FlirtAnimation.writePackedCreatureReference(this.field_s, 112, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oga.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void clearLobbyState(int param0) {
        RuntimeException var1 = null;
        int var2 = 0;
        LobbyPlayerEntry var3 = null;
        RuntimeException decompiledCaughtException = null;
        var2 = BachelorFridge.field_y;
        try {
          EffectBatch.field_n = null;
          SnowAnimation.field_w = null;
          ChargeAttackEvent.field_y = false;
          if (null != SpectatorListState.field_l) {
            SpectatorListState.field_l.clear(116);
            SpectatorListState.field_l = null;
          }
          LoginCredentials.field_c = null;
          if (null != NumericDateInputWidget.field_M) {
            NumericDateInputWidget.field_M.clear(112);
            NumericDateInputWidget.field_M = null;
          }
          FridgeScreen.field_g = null;
          if (null != LobbyListAndActionState.field_g) {
            LobbyListAndActionState.field_g.clear(79);
            LobbyListAndActionState.field_g = null;
          }
          CachedRasterTextureProvider.field_i = null;
          if (null != LoginCredentials.field_c) {
            var3 = (LobbyPlayerEntry) (LoginCredentials.field_c.beginIteration((byte) -73));
            while (var3 != null) {
              var3.unlinkSecondary(0);
              var3 = (LobbyPlayerEntry) (LoginCredentials.field_c.next(-25177));
            }
            LoginCredentials.field_c = null;
          }
          if (param0 >= 7) {
            return;
          }
          field_t = (UiComponent) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "oga.B(" + param0 + ')');
        }
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          this.applySpecialEventUpdates(param0, (byte) -2);
          int var3_int = -73 % ((param1 - 12) / 35);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oga.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    FlirtEvent(int param0, CreatureRef param1, CreatureRef param2) {
        super(param0, param1);
        try {
          this.field_s = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oga.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 >= -96) {
          FlirtEvent.clearLobbyState(-82);
          field_r = null;
          field_t = null;
          return;
        }
        field_r = null;
        field_t = null;
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        AnimationNode stackIn_2_0 = null;
        FlirtAnimation stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 5) {
            stackIn_4_0 = new FlirtAnimation(param1, this);
            return (AnimationNode) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (AnimationNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("oga.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    FlirtEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        try {
          this.moveId = param0.readUnsignedShort((byte) 122);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (var2_int < 0) {
              break;
            }
            this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
          }
          this.field_s = CreatureReferenceAndRemovalState.readPackedCreatureReference(param0, (byte) 78);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oga.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_q = 0;
        field_r = "Names cannot start or end with space or underscore";
    }
}
