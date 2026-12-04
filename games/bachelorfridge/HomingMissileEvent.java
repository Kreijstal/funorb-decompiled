/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HomingMissileEvent extends SpecialEvent {
    int field_q;
    static Sprite field_s;
    static String field_t;
    int field_r;

    HomingMissileEvent(int param0, CreatureRef param1, int param2, int param3) {
        super(param0, param1);
        try {
          this.field_q = param2;
          this.field_r = param3;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fk.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        AnimationNode stackIn_2_0 = null;
        HomingMissileAnimation stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 5) {
            stackIn_4_0 = new HomingMissileAnimation(param1, this);
            return (AnimationNode) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (AnimationNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("fk.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void resetChatComposer(int param0) {
        ChatComposerState.field_d = 0;
        int var1 = -62 / ((58 - param0) / 51);
        DiscreteSliderWidget.restoreChatInputFocus(0);
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        BattleCreature var3 = null;
        try {
          this.applySpecialEventUpdates(param0, (byte) -2);
          var3 = this.creature.resolveCreature(40, param0);
          var3.removeDefeatedCreatureFromTile(-113);
          int var4 = -119 / ((param1 - 12) / 35);
          var3.field_A = false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fk.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    HomingMissileEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        try {
          this.moveId = param0.readUnsignedShort((byte) 74);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (var2_int < 0) {
              break;
            }
            this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
          }
          this.field_q = param0.readUnsignedByte(16711935);
          this.field_r = param0.readUnsignedByte(16711935);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resendQueuedPayloadRequests(int param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        QuickChatAndRetryState var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = BachelorFridge.field_y;
        try {
          var4 = (QuickChatAndRetryState) (ProceduralTextureGraph.field_r.beginForward((byte) 90));
          while (var4 != null) {
            MenuAndFriendRemovalState.writeQueuedPayloadRequest(param1, var4, (byte) -85);
            var4 = (QuickChatAndRetryState) (ProceduralTextureGraph.field_r.nextForward(0));
          }
          var2 = StartupUiAndReportTextState.field_e.beginForward((byte) 90);
          if (param0 > -12) {
            HomingMissileEvent.restoreSavedRasterClipBounds((byte) -20);
          }
          while (var2 != null) {
            NormalMapOperator.writeInitialGameServiceRequest(param1, 0);
            var2 = StartupUiAndReportTextState.field_e.nextForward(0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "fk.B(" + param0 + ',' + param1 + ')');
        }
    }

    final void writeEventData(byte param0, PacketBuffer param1) {
        if (param0 > -12) {
          return;
        }
        try {
          super.writeEventData((byte) -52, param1);
          param1.writeByte(this.field_q, 0);
          param1.writeByte(this.field_r, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fk.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        int var1 = 105 / ((param0 + 54) / 37);
        field_t = null;
        field_s = null;
    }

    final static void updateChatFilterSetting(int param0, int param1, int param2, int param3) {
        if (param0 <= 76) {
          HomingMissileEvent.restoreSavedRasterClipBounds((byte) 22);
          if (param1 != 0) {
            if (1 == param1 &&
              IncomingGamePacketState.field_c != param3) {
              IncomingGamePacketState.field_c = param3;
              BoardTile.field_e = true;
              LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
              if (param1 == 2) {
                if (param3 != SavedRasterState.field_g) {
                  BoardTile.field_e = true;
                  SavedRasterState.field_g = param3;
                  LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
                }
                return;
              }
              return;
            }
            if (param1 != 2) {
              return;
            }
            if (param3 == SavedRasterState.field_g) {
              return;
            }
            BoardTile.field_e = true;
            SavedRasterState.field_g = param3;
            LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
            return;
          }
          if (param3 != ShuffleSpecial.field_p) {
            ShuffleSpecial.field_p = param3;
            BoardTile.field_e = true;
            LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
          }
          if (1 != param1) {
            if (param1 != 2) {
              return;
            }
            if (param3 != SavedRasterState.field_g) {
              BoardTile.field_e = true;
              SavedRasterState.field_g = param3;
              LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
              return;
            }
            return;
          }
          if (IncomingGamePacketState.field_c != param3) {
            IncomingGamePacketState.field_c = param3;
            BoardTile.field_e = true;
            LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
            if (param1 != 2) {
              return;
            }
            if (param3 == SavedRasterState.field_g) {
              return;
            }
            BoardTile.field_e = true;
            SavedRasterState.field_g = param3;
            LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
            return;
          }
          if (param1 != 2) {
            return;
          }
          if (param3 != SavedRasterState.field_g) {
            BoardTile.field_e = true;
            SavedRasterState.field_g = param3;
            LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
            return;
          }
          return;
        }
        if (param1 == 0) {
          if (param3 == ShuffleSpecial.field_p) {
            if (1 != param1) {
              if (param1 != 2) {
                return;
              }
              if (param3 != SavedRasterState.field_g) {
                BoardTile.field_e = true;
                SavedRasterState.field_g = param3;
                LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
                return;
              }
              return;
            }
            if (IncomingGamePacketState.field_c == param3) {
              if (param1 != 2) {
                return;
              }
              if (param3 != SavedRasterState.field_g) {
                BoardTile.field_e = true;
                SavedRasterState.field_g = param3;
                LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
                return;
              }
              return;
            }
            IncomingGamePacketState.field_c = param3;
            BoardTile.field_e = true;
            LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
            if (param1 != 2) {
              return;
            }
            if (param3 != SavedRasterState.field_g) {
              BoardTile.field_e = true;
              SavedRasterState.field_g = param3;
              LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
              return;
            }
            return;
          }
          ShuffleSpecial.field_p = param3;
          BoardTile.field_e = true;
          LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
        }
        if (1 == param1 &&
          IncomingGamePacketState.field_c != param3) {
          IncomingGamePacketState.field_c = param3;
          BoardTile.field_e = true;
          LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
          if (param1 != 2) {
            return;
          }
          if (param3 != SavedRasterState.field_g) {
            BoardTile.field_e = true;
            SavedRasterState.field_g = param3;
            LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
            return;
          }
          return;
        }
        if (param1 != 2) {
          return;
        }
        if (param3 != SavedRasterState.field_g) {
          BoardTile.field_e = true;
          SavedRasterState.field_g = param3;
          LobbyInterfaceBootstrap.writeChatFilterRequest(4, param2);
          return;
        }
    }

    final static void restoreSavedRasterClipBounds(byte param0) {
        SoftwareRasterizer.field_j = FlyAnimation.field_D;
        SoftwareRasterizer.field_k = ColorRowCache.field_d;
        int var1 = -34 % ((-63 - param0) / 42);
        SoftwareRasterizer.field_h = RichTextLayout.field_r;
        SoftwareRasterizer.field_f = RasterClipAndTileIconState.field_m;
    }

    static {
        field_t = "Close";
    }
}
