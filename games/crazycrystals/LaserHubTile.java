/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LaserHubTile extends CloneableTileOverlay implements Cloneable {
    static SpatialSoundEffect field_q;
    static char field_p;

    final TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        RuntimeException var3 = null;
        TileInspectionEntry stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 23525) {
            field_p = 'ﾡ';
          }
          stackIn_3_0 = PacketBuffer.getOrCreateTileHelpPanel(NetworkGameClient.field_m, param1, new LaserHubTile(new FloorTile(-1)), (byte) -83, ConfirmedEmailAvailabilityValidator.field_m);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("c.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    LaserHubTile(PuzzleTile param0) {
        super(param0);
    }

    final void drawTileForeground(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        int var7;
        var7 = -38 % ((param0 - 74) / 41);
        if (param1 == 24 &&
          param2 == 24) {
          ByteStorage.field_b.draw(param4, param5 - param2);
        } else {
          ByteStorage.field_b.drawScaled(param4, param5 - param2, param1 * 2, param2 * 3);
        }
    }

    final int getTileSupportFlags(boolean param0, boolean param1) {
        if (!param0) {
          field_q = (SpatialSoundEffect) null;
          return 0;
        }
        return 0;
    }

    final static void queuePuzzleLaunch(int param0, GameChatMessage param1) {
        int var2_int = 0;
        GameChatMessage var3 = null;
        int var4 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = CrazyCrystals.field_B;
        try {
          if (null == param1.field_h) {
            return;
          }
          if (~param1.field_d != param0 ||
            param1.field_l != 0) {
            for (var2_int = 0; var2_int < ClientSessionPacketSupport.field_d; var2_int++) {
              var3 = ModalDialogHost.field_D[var2_int];
              if (var3.field_f == 2 &&
                param1.field_d == var3.field_d &&
                param1.field_l == var3.field_l) {
                return;
              }
            }
          }
          if (null != param1.field_k) {
          }
          ChatHistoryAndTallySupport.appendBoundedChatHistory(param1, (byte) 36);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_19_0 = var2;
          stackIn_19_1 = new StringBuilder().append("c.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static DefaultTextWidgetRenderer getDefaultTextWidgetRenderer(boolean param0) {
        if (param0) {
          LaserHubTile.clearStaticReferences(83);
        }
        if (AccountCreationResultPanel.field_lb == null) {
          AccountCreationResultPanel.field_lb = new DefaultTextWidgetRenderer(BombClearingBonus.field_i, 20, 0, 0, 0, 11579568, -1, 0, 0, BombClearingBonus.field_i.field_o, -1, 2147483647, true);
        }
        return AccountCreationResultPanel.field_lb;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          return;
        }
        field_q = null;
    }

    static {
    }
}
