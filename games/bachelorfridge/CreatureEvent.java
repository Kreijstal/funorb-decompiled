/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class CreatureEvent extends BattleUpdate {
    CreatureRef creature;
    int moveId;
    static IntrusiveDeque field_m;

    public static void releaseStatics(int param0) {
        if (param0 != -225) {
          CreatureEvent.releaseStatics(-121);
          field_m = null;
          return;
        }
        field_m = null;
    }

    void writeEventData(byte param0, PacketBuffer param1) {
        try {
          if (param0 > -12) {
            LobbyGameRosterEntry var4 = (LobbyGameRosterEntry) null;
            CreatureEvent.openLobbyGameContextMenu((String) null, false, -42, (LobbyGameRosterEntry) null);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ii.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void write(PacketBuffer param0, int param1) {
        try {
          param0.writeShort(this.moveId, -121);
          FlirtAnimation.writePackedCreatureReference(this.creature, param1 + 132, param0);
          if (param1 != -9) {
            this.moveId = -23;
          }
          this.writeEventData((byte) -54, param0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ii.O(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void increaseSoundEffectsVolume(byte param0) {
        if (param0 != 62) {
          return;
        }
        if (AnimatedSpriteParticle.field_u >= 224) {
          MembershipBenefitsAssets.setSoundEffectsVolume(true, 256);
          return;
        }
        int var1 = AnimatedSpriteParticle.field_u % 32;
        MembershipBenefitsAssets.setSoundEffectsVolume(true, -var1 + 32 + AnimatedSpriteParticle.field_u);
    }

    final static boolean pollIncomingBytes(int param0, int param1) {
        try {
          int var2_int = 0;
          IOException var2 = null;
          Throwable decompiledCaughtException = null;
          if (param0 <= BrickPatternOperator.field_m.position) {
            return true;
          }
          if (GameSocketState.field_b == null) {
            return false;
          }
          try {
            var2_int = GameSocketState.field_b.availableBytes(-42);
            if (var2_int <= param1) {
              if (var2_int < 0) {
                GameStartedAndIgnoreListState.closeAccountTransport((byte) -106);
                return false;
              }
              if (30000L >= TileOperator.getConnectionElapsedMillis(param1 ^ -9109)) {
                return false;
              }
              GameStartedAndIgnoreListState.closeAccountTransport((byte) -106);
              return false;
            }
            if (-BrickPatternOperator.field_m.position + param0 < var2_int) {
              var2_int = -BrickPatternOperator.field_m.position + param0;
            }
            GameSocketState.field_b.readFully(BrickPatternOperator.field_m.position, (byte) 75, BrickPatternOperator.field_m.payload, var2_int);
            DebouncedFieldValidator.field_c = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
            BrickPatternOperator.field_m.position = BrickPatternOperator.field_m.position + var2_int;
            if (param0 > BrickPatternOperator.field_m.position) {
              return false;
            }
            BrickPatternOperator.field_m.position = 0;
            return true;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            GameStartedAndIgnoreListState.closeAccountTransport((byte) -79);
            return false;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    CreatureEvent(int param0, int param1, PacketBuffer param2) {
        this(param0, param1, CreatureReferenceAndRemovalState.readPackedCreatureReference(param2, (byte) 80));
    }

    final static void attachKeyboardListeners(int param0, java.awt.Component param1) {
        try {
          param1.setFocusTraversalKeysEnabled(false);
          param1.addKeyListener(TextLayout.field_e);
          param1.addFocusListener(TextLayout.field_e);
          int var2_int = -78 / ((13 - param0) / 48);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ii.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    CreatureEvent(int param0, PacketBuffer param1) {
        this(param0, param1.readUnsignedShort((byte) 100), CreatureReferenceAndRemovalState.readPackedCreatureReference(param1, (byte) 21));
    }

    final static void openLobbyGameContextMenu(String param0, boolean param1, int param2, LobbyGameRosterEntry param3) {
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        PlayerContextMenu var9 = null;
        String var10 = null;
        PlayerContextMenu var11 = null;
        String var12 = null;
        PlayerContextMenu var13 = null;
        String var14 = null;
        PlayerContextMenu var15 = null;
        try {
          SleepEvent.openPlayerContextMenu(param3.getLobbyGameId((byte) -92), (int[]) null, 0L, (String) null, (String) null, -1, -99, LobbyJoinActionState.field_n, param3);
          if (param3.field_Zb && (2 == param3.field_Lb ||
            !(BananarangSpecial.field_r < 2))) {
            var9 = NetworkGameClient.field_u;
            var10 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, ClamsEvent.field_s);
            var9.field_a.addTextAction(var10, true, 10);
          }
          NetworkGameClient.field_u.addLobbyInvitationActions(true);
          if (param1) {
            if (BoardTileType.field_i != NetworkGameClient.field_u.field_k) {
              var13 = NetworkGameClient.field_u;
              var14 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, BevelOperator.field_k);
              var13.field_a.addTextAction(var14, true, 15);
            } else {
              var11 = NetworkGameClient.field_u;
              var12 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, TwoAxisScrollPane.field_wb);
              var11.field_a.addTextAction(var12, true, 16);
            }
          }
          var15 = NetworkGameClient.field_u;
          if (param2 != -3) {
            field_m = (IntrusiveDeque) null;
          }
          var5 = PointerXState.field_a;
          var6 = QuickChatCategoryDefinition.field_r;
          var15.field_a.layoutActionMenu(0, false, var5, 0, var6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("ii.U(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    CreatureEvent(int param0, int param1, CreatureRef param2) {
        super(param0);
        try {
          this.moveId = param1;
          this.creature = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ii.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_m = new IntrusiveDeque();
    }
}
